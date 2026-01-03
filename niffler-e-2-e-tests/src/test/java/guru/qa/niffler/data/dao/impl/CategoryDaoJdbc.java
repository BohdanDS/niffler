package guru.qa.niffler.data.dao.impl;

import guru.qa.niffler.config.Config;
import guru.qa.niffler.data.Databases;
import guru.qa.niffler.data.dao.CategoryDao;
import guru.qa.niffler.data.entity.spend.CategoryEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CategoryDaoJdbc implements CategoryDao {

    private static final Config CFG = Config.getInstance();


    @Override
    public CategoryEntity create(CategoryEntity category) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("INSERT INTO category (name, username, archived)"
                    + "VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, category.getName());
                ps.setString(2, category.getUsername());
                ps.setBoolean(3, category.isArchived());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        category.setId(rs.getObject(1, UUID.class));
                        return category;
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
    public Optional<CategoryEntity> findCategoryById(UUID id) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM category WHERE id = ?"
                    + "VALUES(?)")) {

                ps.execute();

                CategoryEntity ce = new CategoryEntity();

                try (ResultSet rs = ps.getResultSet()) {
                    if (rs.next()) {
                        ce.setId(rs.getObject("id", UUID.class));
                        ce.setUsername(rs.getString("username"));
                        ce.setName(rs.getString("name"));
                        ce.setArchived(rs.getBoolean("archived"));
                        return Optional.of(ce);
                    } else {
                        return Optional.empty();
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<CategoryEntity> findCategoryByUsernameAndCategoryName(String categoryName, String username) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM category WHERE username = ? AND name = ?"
            )) {
                ps.setObject(1, username);
                ps.setObject(2, categoryName);
                ps.execute();

                try (ResultSet rs = ps.getResultSet()) {
                    if (rs.next()) {
                        CategoryEntity categoryEntity = new CategoryEntity();

                        categoryEntity.setId(rs.getObject("id", UUID.class));
                        categoryEntity.setUsername(rs.getString("username"));
                        categoryEntity.setName(rs.getString("name"));
                        categoryEntity.setArchived(rs.getBoolean("archived"));

                        return Optional.of(categoryEntity);
                    } else {
                        return Optional.empty();
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CategoryEntity> findCategoriesByUsername(String username) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM spend WHERE username = ?"
                    + "VALUES(?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, username);
                ps.execute();

                List<CategoryEntity> categories = new ArrayList<>();

                CategoryEntity ce = new CategoryEntity();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    while (rs.next()) {
                        ce.setId(rs.getObject("category_id", UUID.class));
                        ce.setUsername(rs.getString("username"));
                        ce.setName(rs.getString("name"));
                        ce.setArchived(rs.getBoolean("archived"));
                        categories.add(ce);
                    }

                    return categories;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCategory(CategoryEntity category) {
        try (Connection connection = Databases.connection(CFG.spendJdbcUrl())) {
            try (PreparedStatement preparedStatement = connection.prepareStatement(
                    "DELETE FROM category WHERE id = ?")) {
                preparedStatement.setObject(1, category.getId());
                preparedStatement.execute();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
