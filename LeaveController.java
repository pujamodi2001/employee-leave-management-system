package com.resume.leavems.controller;
import org.springframework.web.bind.annotation.*; @RestController @RequestMapping("/api/leaves")
public class LeaveController{@GetMapping public String leaves(){return "Leave APIs";}}