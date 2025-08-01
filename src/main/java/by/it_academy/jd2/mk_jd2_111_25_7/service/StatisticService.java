package by.it_academy.jd2.mk_jd2_111_25_7.service;

import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IMessageService;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IStatisticService;
import by.it_academy.jd2.mk_jd2_111_25_7.service.api.IUserService;

public class StatisticService implements IStatisticService {

    private final IUserService userService;
    private final IMessageService messageService;

    public StatisticService(IUserService userService, IMessageService messageService) {
        this.userService = userService;
        this.messageService = messageService;
    }

    public int getActiveUserCount() {
        return ActiveUserListener.getActiveUserCount();
    }

    public int getTotalUserCount() throws Exception {
        return userService.countUsers();
    }

    public int getTotalMessageCount() throws Exception {
        return messageService.countMessages();
    }

}
