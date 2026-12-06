package net.okocraft.box.feature.stats.database.operator;

import net.okocraft.box.storage.implementation.database.operator.UUIDConverters;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

/**
 * Calculates per-stock statistics on demand.
 * <p>
 * The rank is computed with a correlated {@code COUNT} that uses the {@code (item_id, amount)} index of the stock table,
 * so only the stock of the requested holder is evaluated instead of recalculating the whole table periodically.
 */
public class StockStatisticsOperator {

    private final String legacyTableName;
    private final String selectRecordsByUuid;

    public StockStatisticsOperator(String tablePrefix, String stockTableName, String stockHolderTableName) {
        this.legacyTableName = tablePrefix + "stock_statistics";
        this.selectRecordsByUuid = """
            SELECT
                s.item_id AS item_id,
                s.amount AS amount,
                (SELECT COUNT(*) FROM %1$s t WHERE t.item_id = s.item_id AND t.amount > s.amount) + 1 AS rank
            FROM %1$s s
            INNER JOIN %2$s h ON s.stock_id = h.id
            WHERE h.uuid = ?
            """.formatted(stockTableName, stockHolderTableName);
    }

    /**
     * Drops the table that was used by the previous implementation, which pre-calculated statistics periodically.
     *
     * @param connection the {@link Connection}
     * @throws SQLException if a database error occurs
     */
    public void dropLegacyTable(@NotNull Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS " + this.legacyTableName);
        }
    }

    public void selectRecordsByUuid(@NotNull Connection connection, @NotNull UUID uuid, @NotNull RecordConsumer consumer) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(this.selectRecordsByUuid)) {
            statement.setBytes(1, UUIDConverters.toBytes(uuid));
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    consumer.accept(resultSet.getInt("item_id"), resultSet.getInt("amount"), resultSet.getInt("rank"));
                }
            }
        }
    }

    @FunctionalInterface
    public interface RecordConsumer {
        void accept(int itemId, int amount, int rank);
    }
}
