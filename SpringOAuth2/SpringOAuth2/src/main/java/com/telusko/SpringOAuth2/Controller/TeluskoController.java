package com.telusko.SpringOAuth2.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeluskoController {

    @GetMapping("/info")
    public String info() {
        return "This is Telusko's Spring OAuth2 example.";
    }
}
