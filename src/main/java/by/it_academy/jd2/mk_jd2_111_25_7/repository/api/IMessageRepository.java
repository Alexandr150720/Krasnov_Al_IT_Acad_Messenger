package by.it_academy.jd2.mk_jd2_111_25_7.repository.api;

import by.it_academy.jd2.mk_jd2_111_25_7.model.Message;

import java.beans.PropertyVetoException;
import java.sql.SQLException;
import java.util.List;

public interface IMessageRepository {

    boolean save(Message msg) throws SQLException, PropertyVetoException;
    List<Message> getForUser(String login) throws PropertyVetoException, SQLException;
    public int countMessages() throws PropertyVetoException, SQLException;
}
