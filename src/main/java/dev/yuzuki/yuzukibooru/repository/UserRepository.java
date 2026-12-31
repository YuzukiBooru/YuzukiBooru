package dev.yuzuki.yuzukibooru.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Repository
public class UserRepository {
    private static final String COLUMNS =
            "id, handle, display_name, password_hash, icon, permissions, created_at, updated_at";

    private final RowMapper<UserRow> MAPPER = UserRepository::mapRow;

    private final JdbcClient jdbc;

    public UserRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<UserRow> findById(long id) {
        return jdbc.sql("SELECT " + COLUMNS + " FROM users WHERE id = :id")
                .param("id", id)
                .query(MAPPER)
                .optional();
    }

    public Optional<UserRow> findByHandle(String handle) {
        return jdbc.sql("SELECT " + COLUMNS + " FROM users WHERE lower(handle) = lower(:handle)")
                .param("handle", handle)
                .query(MAPPER)
                .optional();
    }

    public UserRow insert(String handle, String displayName, String passwordHash, String icon) {
        return jdbc.sql("""
            INSERT INTO users  (handle, display_name, password_hash, icon)
            VALUES (:handle, :displayName, :passwordHash, :icon)
            RETURNING %s
            """.formatted(COLUMNS))
            .param("handle", handle.toLowerCase(Locale.ROOT))
            .param("displayName", displayName)
            .param("passwordHash", passwordHash)
            .param("icon", icon)
            .query(MAPPER)
            .single();

    }

    public static UserRow mapRow(ResultSet rs, int rowNum) throws SQLException {
        Array permsArray = rs.getArray("permissions");
        List<String> permissions = permsArray == null
            ? List.of()
            : Arrays.asList((String[]) permsArray.getArray());

        return new UserRow(
                rs.getLong("id"),
                rs.getString("handle"),
                rs.getString("display_name"),
                rs.getString("password_hash"),
                rs.getString("icon"),
                permissions,
                rs.getObject("created_at", OffsetDateTime.class).toInstant(),
                rs.getObject("updated_at", OffsetDateTime.class).toInstant()
        );

    }
}
