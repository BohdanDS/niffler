package guru.qa.niffler.data.dao.impl;

import guru.qa.niffler.config.Config;
import guru.qa.niffler.data.Databases;
import guru.qa.niffler.data.dao.SpendDao;
import guru.qa.niffler.data.entity.spend.CategoryEntity;
import guru.qa.niffler.data.entity.spend.SpendEntity;
import guru.qa.niffler.model.CurrencyValues;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class SpendDaoJdbc implements SpendDao {

    private static final Config CFG = Config.getInstance();

    @Override
    public SpendEntity create(SpendEntity spend) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("INSERT INTO spend (username, spend_date, currency, amount, description, category_id)"
                    + "VALUES(?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, spend.getUsername());
                ps.setDate(2, spend.getSpendDate());
                ps.setString(3, spend.getCurrency().name());
                ps.setDouble(4, spend.getAmount());
                ps.setString(5, spend.getDescription());
                ps.setObject(6, spend.getCategory().getId());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        spend.setId(rs.getObject(1, UUID.class));
                        return spend;
                    } else {
                        throw new SQLException("Can't find id in ResultSet");
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<SpendEntity> findSpendById(UUID id) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM spend WHERE id = ?"
                    + "VALUES(?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setObject(1, id);

                ps.execute();

                SpendEntity se = new SpendEntity();
                CategoryEntity ce = new CategoryEntity();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        ce.setId(rs.getObject("category_id", UUID.class));

                        se.setId(rs.getObject("id", UUID.class));
                        se.setUsername(rs.getString("username"));
                        se.setSpendDate(rs.getDate("spend_date"));
                        se.setCurrency(CurrencyValues.valueOf(rs.getString("currency")));
                        se.setAmount(rs.getDouble("amount"));
                        se.setDescription(rs.getString("description"));
                        se.setCategory(ce);
                        return Optional.of(se);
                    } else {
                        throw new SQLException("Can't find id in ResultSet");
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<SpendEntity> findSpendByUser(String username) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM spend WHERE username = ?"
                    + "VALUES(?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, username);
                ps.execute();

                List<SpendEntity> spends = new ArrayList<>();

                SpendEntity se = new SpendEntity();
                CategoryEntity ce = new CategoryEntity();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    while (rs.next()) {
                        ce.setId(rs.getObject("category_id", UUID.class));

                        se.setId(rs.getObject("id", UUID.class));
                        se.setUsername(rs.getString("username"));
                        se.setSpendDate(rs.getDate("spend_date"));
                        se.setCurrency(CurrencyValues.valueOf(rs.getString("currency")));
                        se.setAmount(rs.getDouble("amount"));
                        se.setDescription(rs.getString("description"));
                        se.setCategory(ce);

                        spends.add(se);
                    }

                    return spends;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteSpend(SpendEntity spend) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("DELETE * FROM spend WHERE id = ?"
                    + "VALUES(?)")) {
                ps.setObject(1, spend.getId());
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
