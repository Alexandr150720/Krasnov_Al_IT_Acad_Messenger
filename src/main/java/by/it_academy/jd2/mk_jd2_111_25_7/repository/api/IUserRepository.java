package by.it_academy.jd2.mk_jd2_111_25_7.repository.api;

import by.it_academy.jd2.mk_jd2_111_25_7.core.model.User;

import java.beans.PropertyVetoException;
import java.sql.SQLException;

public interface IUserRepository {

    boolean register(User user) throws PropertyVetoException, SQLException;
    User findByLogin(String login) throws SQLException, PropertyVetoException;
    int countUsers() throws SQLException, PropertyVetoException;
}
