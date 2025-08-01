package by.it_academy.jd2.mk_jd2_111_25_7.service.api;

import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;

import java.beans.PropertyVetoException;
import java.sql.SQLException;

public interface IUserService {

    boolean register(User user) throws SQLException, PropertyVetoException;
    User authenticate(String login, String password) throws SQLException, PropertyVetoException;
    int countUsers() throws SQLException, PropertyVetoException;
}
