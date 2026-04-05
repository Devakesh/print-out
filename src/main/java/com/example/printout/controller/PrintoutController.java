package com.example.printout.controller;

import com.example.printout.entity.UserData;
import com.example.printout.repository.UserDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PrintoutController {

    @Autowired
    private UserDataRepository userDataRepository;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("userData", new UserData());
        return "printout";
    }

    @PostMapping("/submit")
    public String submitData(@RequestParam("data") String data, Model model) {
        // Create and save the user data
        UserData userData = new UserData(data);
        userDataRepository.save(userData);

        // Add attributes for display
        model.addAttribute("inputData", data);
        model.addAttribute("savedData", userData);

        return "result";
    }
}
