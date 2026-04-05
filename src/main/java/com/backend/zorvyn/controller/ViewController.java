package com.backend.zorvyn.controller;

import com.backend.zorvyn.Dto.ResponseDto;
import com.backend.zorvyn.service.ViewService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class ViewController {

    private final ViewService viewService;

    public ViewController(ViewService viewService) {
        this.viewService = viewService;
    }

    @GetMapping("/summary")
    public ResponseDto getSummary() {
        return viewService.getSummary();
    }
}