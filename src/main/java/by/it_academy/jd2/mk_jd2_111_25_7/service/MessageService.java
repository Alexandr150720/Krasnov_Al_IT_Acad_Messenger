package by.it_academy.jd2.mk_jd2_111_25_7.service;

import by.it_academy.jd2.mk_jd2_111_25_7.core.model.Message;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.MessageRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IMessageRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IMessageService;

import java.beans.PropertyVetoException;
import java.sql.SQLException;
import java.util.List;

public class MessageService implements IMessageService {

    private final IMessageRepository messageRepository;

    public MessageService(IMessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public boolean sendMessage(Message msg) throws SQLException {
        return messageRepository.save(msg);
    }

    public List<Message> getForUser (String login) throws SQLException {
        return messageRepository.getForUser(login);
    }

    public int countMessages() throws SQLException {
        return messageRepository.countMessages();
    }
}
