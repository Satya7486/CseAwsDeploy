package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
  public class CseController {
   @GetMapping("/home")
   public String disk() {
	   return "Designed By 23MH1A0506";
   }
   
   @GetMapping("/cse")
   public String cse() {
	   return "Developed by 23MH1A0506";
   }
}