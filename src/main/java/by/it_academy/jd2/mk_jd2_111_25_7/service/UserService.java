package by.it_academy.jd2.mk_jd2_111_25_7.service;

import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.UserRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IUserRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IUserService;

import java.beans.PropertyVetoException;
import java.sql.SQLException;

public class UserService implements IUserService {

    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean register(User user) throws SQLException, PropertyVetoException {
        if(userRepository.findByLogin(user.getLogin()) != null) return false;

        return userRepository.register(user);
    }

    public User authenticate(String login, String password) throws SQLException, PropertyVetoException {
        User user = userRepository.findByLogin(login);
        if (user != null && user.getPassword().equals(password)) return user;
        return null;
    }

    public int countUsers() throws SQLException, PropertyVetoException {
        return userRepository.countUsers();
    }
}
