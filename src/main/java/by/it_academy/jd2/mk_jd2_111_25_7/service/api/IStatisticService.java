package by.it_academy.jd2.mk_jd2_111_25_7.service.api;

public interface IStatisticService {

    int getActiveUserCount();
    int getTotalUserCount() throws Exception;
    int getTotalMessageCount() throws Exception;
}
