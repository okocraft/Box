package net.okocraft.box.feature.stats.task;

import net.okocraft.box.api.util.BoxLogger;
import net.okocraft.box.feature.stats.provider.ItemStatisticsProvider;
import org.jetbrains.annotations.NotNullByDefault;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Refreshes the item statistics periodically.
 * <p>
 * Stock statistics (rank and percentage) are calculated on demand by
 * {@link net.okocraft.box.feature.stats.provider.StockStatisticsProvider}, so they are not updated here.
 */
@NotNullByDefault
public class StatisticsUpdateTask implements Runnable {

    private final ItemStatisticsProvider itemStatisticsProvider;
    private final AtomicBoolean stopped = new AtomicBoolean(false);

    public StatisticsUpdateTask(ItemStatisticsProvider itemStatisticsProvider) {
        this.itemStatisticsProvider = itemStatisticsProvider;
    }

    @Override
    public void run() {
        Instant start = Instant.now();

        try {
            this.itemStatisticsProvider.refresh();
        } catch (Exception e) {
            BoxLogger.logger().error("Failed to refresh item statistics", e);
        }

        long took = start.until(Instant.now()).toMillis();
        if (3000 < took) {
            BoxLogger.logger().warn("Item statistics update took {}ms", took);
        }
    }

    public boolean isRunning() {
        return !this.stopped.get();
    }

    public void stop() {
        this.stopped.set(true);
    }
}
