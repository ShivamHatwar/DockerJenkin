package com.example.search.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SearchEndpoint {

   @GetMapping("/search")
    public String search() {


       return "Search results for keyword";
   }
}
