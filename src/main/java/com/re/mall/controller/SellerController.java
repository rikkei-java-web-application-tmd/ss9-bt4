package com.re.mall.controller;

import com.re.mall.dto.SellerRegistrationDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/seller")
@SessionAttributes("sellerDto")
public class SellerController {

    @ModelAttribute("sellerDto")
    public SellerRegistrationDto setupDto() {
        return new SellerRegistrationDto();
    }

    @GetMapping("/step1")
    public String showStep1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("sellerDto") SellerRegistrationDto sellerDto) {
        return "redirect:/seller/step2";
    }

    @GetMapping("/step2")
    public String showStep2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("sellerDto") SellerRegistrationDto sellerDto) {
        return "redirect:/seller/step3";
    }

    @GetMapping("/step3")
    public String showStep3(Model model, @ModelAttribute("sellerDto") SellerRegistrationDto sellerDto) {
        model.addAttribute("data", sellerDto);
        return "step3";
    }

    @PostMapping("/step3")
    public String processStep3(@ModelAttribute("sellerDto") SellerRegistrationDto sellerDto, SessionStatus status) {
        status.setComplete();
        return "redirect:/seller/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}