package com.ram.library.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.ram.library.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/available-books")
    public JsonNode getAvailableBooks(){
        return reportService.getAvailableBooks();
    }

    @GetMapping("/issued-books")
    public JsonNode getAllIssuedBooks(){
        return reportService.getAllIssuedBooks();
    }

    // Get overdue Books

    @GetMapping("/overDue-books")
    public JsonNode getAllOverDueIssuedBooks(){
        return reportService.getAllOverDueIssuedBooks();
    }
}
