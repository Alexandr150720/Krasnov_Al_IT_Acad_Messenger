package by.it_academy.jd2.mk_jd2_111_25_7.connection;

import com.mchange.v2.c3p0.ComboPooledDataSource;

import java.beans.PropertyVetoException;

public class DataSource {

    private static ComboPooledDataSource dataSource = null;

    private DataSource() {}

    public static javax.sql.DataSource getInstance() throws PropertyVetoException {
        if (dataSource == null){
            synchronized (DataSource.class) {
                if (dataSource == null) {
                    ComboPooledDataSource cpds = new ComboPooledDataSource();
                    cpds.setDriverClass("org.postgresql.Driver");
                    cpds.setJdbcUrl("jdbc:postgresql://localhost:5432/messenger");
                    cpds.setUser("postgres");
                    cpds.setPassword("postgres");
                    dataSource = cpds;
                }
            }
        }
        return dataSource;
    }
}
