package by.it_academy.jd2.mk_jd2_111_25_7.repository;

//import by.it_academy.jd2.mk_jd2_111_25_7.connection.DataSource;
import by.it_academy.jd2.mk_jd2_111_25_7.core.model.Message;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IMessageRepository;
import com.mchange.v2.c3p0.ComboPooledDataSource;

import javax.sql.DataSource;
import java.beans.PropertyVetoException;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MessageRepository implements IMessageRepository {

    private final DataSource dataSource;

    public MessageRepository(ComboPooledDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean save(Message msg) throws SQLException {
        String sql = "INSERT INTO messenger.messages (sent_at, sender, recipient, text) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            Timestamp tsSentAt = Timestamp.valueOf(msg.getSentAt());
            ps.setTimestamp(1, tsSentAt);
            ps.setString(2, msg.getSender());
            ps.setString(3, msg.getRecipient());
            ps.setString(4, msg.getText());

            return ps.executeUpdate() == 1;
        }
    }

    public List<Message> getForUser(String login) throws SQLException {
        String sql = "SELECT * FROM messenger.messages WHERE recipient = ? ORDER BY sent_at DESC";
        List<Message> messages = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Message msg = new Message.Builder()
                            .setId(rs.getInt("id"))
                            .setSentAt(rs.getObject("sent_at", LocalDateTime.class))
                            .setSender(rs.getString("sender"))
                            .setRecipient(rs.getString("recipient"))
                            .setText(rs.getString("text"))
                            .build();
                    messages.add(msg);
                }
            }
        }

        return messages;
    }

    public int countMessages() throws SQLException {
        String sql = "SELECT COUNT(*) FROM messenger.messages";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);
        }

        return 0;
    }
}