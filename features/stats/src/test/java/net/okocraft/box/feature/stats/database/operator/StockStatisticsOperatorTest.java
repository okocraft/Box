package net.okocraft.box.feature.stats.database.operator;

import net.okocraft.box.storage.implementation.database.operator.UUIDConverters;
import org.junit.jupiter.api.Test;

import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class StockStatisticsOperatorTest {

    @Test
    void ranksUseTheWholeItemPartition() throws Exception {
        UUID target = UUID.randomUUID();
        try (var connection = DriverManager.getConnection("jdbc:sqlite::memory:");
             var statement = connection.createStatement()) {
            statement.execute("CREATE TABLE stock (stock_id INT, item_id INT, amount INT)");
            statement.execute("CREATE INDEX stock_item_id_amount ON stock (item_id, amount)");
            statement.execute("CREATE TABLE holders (id INT, uuid BLOB)");
            statement.execute("CREATE TABLE stock_statistics (stock_id INT)");
            statement.execute("INSERT INTO stock VALUES (1,1,10),(2,1,90),(1,2,70),(3,2,70),(4,3,100),(5,2,80)");

            try (var insert = connection.prepareStatement("INSERT INTO holders VALUES (?, ?)")) {
                insert.setInt(1, 1);
                insert.setBytes(2, UUIDConverters.toBytes(target));
                insert.executeUpdate();
                insert.setInt(1, 2);
                insert.setBytes(2, UUIDConverters.toBytes(UUID.randomUUID()));
                insert.executeUpdate();
            }

            var operator = new StockStatisticsOperator("", "stock", "holders");
            operator.dropLegacyTable(connection);

            List<int[]> records = new ArrayList<>();
            operator.selectRecordsByUuid(connection, target, (itemId, amount, rank) -> records.add(new int[]{itemId, amount, rank}));
            records.sort((a, b) -> Integer.compare(a[0], b[0]));

            assertEquals(2, records.size());
            assertEquals(List.of(1, 10, 2), List.of(records.get(0)[0], records.get(0)[1], records.get(0)[2]));
            assertEquals(List.of(2, 70, 2), List.of(records.get(1)[0], records.get(1)[1], records.get(1)[2])); // tie with stock 3, behind stock 5

            try (var rows = statement.executeQuery("SELECT name FROM sqlite_master WHERE name = 'stock_statistics'")) {
                assertFalse(rows.next());
            }
        }
    }
}
