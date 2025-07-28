package by.it_academy.jd2.mk_jd2_111_25_7.service;

import by.it_academy.jd2.mk_jd2_111_25_7.model.Message;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.MessageRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IMessageRepository;

import java.beans.PropertyVetoException;
import java.sql.SQLException;
import java.util.List;

public class MessageService {

    private static final MessageService instance = new MessageService();
    private final IMessageRepository messageRepository = new MessageRepository();

    private MessageService() {}

    public static MessageService getInstance() {
        return instance;
    }

    public boolean sendMessage(Message msg) throws PropertyVetoException, SQLException {
        return messageRepository.save(msg);
    }

    public List<Message> getForUser (String login) throws PropertyVetoException, SQLException {
        return messageRepository.getForUser(login);
    }

    public int countMessages() throws PropertyVetoException, SQLException {
        return messageRepository.countMessages();
    }
}
