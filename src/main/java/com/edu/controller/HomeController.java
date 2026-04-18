package com.edu.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

public class HomeController {
    @GetMapping("/home")
//    public String homePage(@CookieValue("guest_name") String guestName, Model model) {
    public String homePage(@CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName, Model model) {
//        if (guestName == null) {
//            model.addAttribute("msg", "Chào khách lạ!");
//        } else {
//            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
//        }
        model.addAttribute("msg", "Chào mừng " + guestName + "!");
        return "home-page";
    }
}
