package controller;


import service.UserService;
import java.util.List;

import domain.Booking;

public class DashboardController {
    private UserService userService;

    public DashboardController(UserService userService) {
        this.userService = userService;
    }

    public List<Booking> listUserBookings(String userId) {
        return userService.listUserBookings(userId);
    }
}
