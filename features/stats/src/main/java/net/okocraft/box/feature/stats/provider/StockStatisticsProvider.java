package net.okocraft.box.feature.stats.provider;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.okocraft.box.feature.stats.database.operator.StatisticsOperators;
import net.okocraft.box.feature.stats.database.operator.StockStatisticsOperator;
import net.okocraft.box.feature.stats.model.StockStatistics;
import net.okocraft.box.storage.implementation.database.database.Database;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

import java.sql.Connection;
import java.time.Duration;
import java.util.UUID;

@NotNullByDefault
public class StockStatisticsProvider {

    private final Cache<UUID, Int2ObjectMap<StockStatistics>> cache = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(1)).build();
    private final Database database;
    private final StockStatisticsOperator operator;
    private final ItemStatisticsProvider itemStatisticsProvider;

    public StockStatisticsProvider(Database database, StatisticsOperators operators, ItemStatisticsProvider itemStatisticsProvider) {
        this.database = database;
        this.operator = operators.stockStatisticsOperator();
        this.itemStatisticsProvider = itemStatisticsProvider;
    }

    @SuppressWarnings("deprecation")
    public Int2ObjectMap<StockStatistics> load(UUID uuid) throws Exception {
        this.cache.invalidate(uuid);

        Int2ObjectMap<StockStatistics> statisticsByItemId = new Int2ObjectOpenHashMap<>();
        try (Connection connection = this.database.getConnection()) {
            this.operator.selectRecordsByUuid(connection, uuid, (itemId, amount, rank) ->
                statisticsByItemId.put(itemId, new StockStatistics(amount, rank, this.calculatePercentage(itemId, amount)))
            );
        }

        Int2ObjectMap<StockStatistics> unmodifiable = Int2ObjectMaps.unmodifiable(statisticsByItemId);
        this.cache.put(uuid, unmodifiable);

        return unmodifiable;
    }

    public @Nullable Int2ObjectMap<StockStatistics> getIfLoaded(UUID uuid) {
        return this.cache.getIfPresent(uuid);
    }

    public Int2ObjectMap<StockStatistics> getOrLoad(UUID uuid) throws Exception {
        Int2ObjectMap<StockStatistics> statisticsByItemId = this.getIfLoaded(uuid);
        if (statisticsByItemId != null) {
            return statisticsByItemId;
        }
        return this.load(uuid);
    }

    public void clearAllCache() {
        this.cache.invalidateAll();
    }

    private float calculatePercentage(int itemId, int amount) {
        long total = this.itemStatisticsProvider.getTotalAmountByItemId(itemId);
        if (total <= 0 || amount <= 0) {
            return 0.0f;
        }
        // The item total is refreshed periodically, so clamp in case it lags behind the stock amount.
        float percentage = Math.min(100.0f, (float) (amount * 100.0 / total));
        return Math.round(percentage * 100.0f) / 100.0f;
    }
}
