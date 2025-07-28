package by.it_academy.jd2.mk_jd2_111_25_7.service;

import by.it_academy.jd2.mk_jd2_111_25_7.model.User;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.UserRepository;
import by.it_academy.jd2.mk_jd2_111_25_7.repository.api.IUserRepository;

import java.beans.PropertyVetoException;
import java.sql.SQLException;

public class UserService {

    private static final UserService instance = new UserService();
    private final IUserRepository userRepository = new UserRepository();

    private UserService() {}

    public static UserService getInstance() {
        return instance;
    }

    public boolean register(User user) throws PropertyVetoException, SQLException {
        if(userRepository.findByLogin(user.getLogin()) != null) return false;

        return userRepository.register(user);
    }

    public User authenticate(String login, String password) throws PropertyVetoException, SQLException {
        User user = userRepository.findByLogin(login);
        if (user != null && user.getPassword().equals(password)) return user;
        return null;
    }

    public int countUsers() throws PropertyVetoException, SQLException {
        return userRepository.countUsers();
    }
}
