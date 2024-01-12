package ee.taltech.veebiarendus.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/admin")
@RestController
@RequiredArgsConstructor
public class AdminController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello!";
    }
}
