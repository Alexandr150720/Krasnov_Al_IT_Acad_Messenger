package by.it_academy.jd2.mk_jd2_111_25_7.service;

public class StatisticService {

    private static final StatisticService instance = new StatisticService();

    private StatisticService() {}

    public static StatisticService getInstance() { return instance; }

    public int getActiveUserCount() {
        return ActiveUserListener.getActiveUserCount();
    }

    public int getTotalUserCount() throws Exception {
        return UserService.getInstance().countUsers();
    }

    public int getTotalMessageCount() throws Exception {
        return MessageService.getInstance().countMessages();
    }

}
