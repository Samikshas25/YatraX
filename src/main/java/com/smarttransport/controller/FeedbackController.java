package com.smarttransport.controller;

import com.smarttransport.model.Feedback;
import com.smarttransport.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackService service;

    @GetMapping("/feedback")
    public String feedbackForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        return "feedback";
    }

    @PostMapping("/feedback")
    public String saveFeedback(@ModelAttribute Feedback feedback) {
        service.saveFeedback(feedback);
        return "redirect:/feedback-list";
    }

    @GetMapping("/feedback-list")
    public String feedbackList(Model model) {
        model.addAttribute("feedbacks", service.getAllFeedback());
        return "feedback-list";
    }
}