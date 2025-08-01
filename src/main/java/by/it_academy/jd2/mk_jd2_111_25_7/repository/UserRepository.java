package by.it_academy.jd2.mk_jd2_111_25_7.repository;

//import by.it_academy.jd2.mk_jd2_111_25_7.connection.DataSource;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.UserRole;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IUserRepository;
import com.mchange.v2.c3p0.ComboPooledDataSource;

import javax.sql.DataSource;
import java.beans.PropertyVetoException;
import java.sql.*;
import java.time.LocalDateTime;

public class UserRepository implements IUserRepository {

    private final DataSource dataSource;

    public UserRepository(ComboPooledDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean register(User user) throws SQLException {
        String sql = "INSERT INTO messenger.users (login, password, full_name, birth_date, reg_date, role) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getLogin());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFullName());
            Timestamp tsBirth_date = Timestamp.valueOf(user.getBirthDate());
            ps.setTimestamp(4, tsBirth_date);
            Timestamp tsReg_date = Timestamp.valueOf(user.getRegInDate());
            ps.setTimestamp(5, tsReg_date);
            ps.setString(6, user.getRole().getUserRole());

            return ps.executeUpdate() == 1;
        }
    }

    public User findByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM messenger.users WHERE login = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    return new User.Builder()
                            .setLogin(rs.getString("login"))
                            .setPassword(rs.getString("password"))
                            .setFullName(rs.getString("full_name"))
                            .setBirthDate(rs.getObject("birth_date", LocalDateTime.class))
                            .setRegInDate(rs.getObject("reg_date", LocalDateTime.class))
                            .setRole(UserRole.valueOf(rs.getString("role").toUpperCase()))
                            .build();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return null;
    }

    public int countUsers() throws SQLException {
        String sql = "SELECT COUNT(*) FROM messenger.users";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);
        }

        return 0;
    }
}