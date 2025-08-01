package by.it_academy.jd2.mk_jd2_111_25_7.service.api;

import by.it_academy.jd2.mk_jd2_111_25_7.core.model.Message;

import java.beans.PropertyVetoException;
import java.sql.SQLException;
import java.util.List;

public interface IMessageService {

    boolean sendMessage(Message msg) throws SQLException;
    List<Message> getForUser (String login) throws SQLException;
    int countMessages() throws SQLException;
}
