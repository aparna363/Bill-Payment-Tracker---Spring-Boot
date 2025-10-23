package com.example.demo.controller;

import com.example.demo.model.Bill;
import com.example.demo.repository.BillRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BillWebController {

    private final BillRepository billRepository;

    public BillWebController(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("bills", billRepository.findAll());
        model.addAttribute("bill", new Bill());
        return "index";
    }

    @PostMapping("/save")
    public String saveBill(@ModelAttribute Bill bill) {
        billRepository.save(bill);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteBill(@PathVariable Long id) {
        billRepository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/toggle/{id}")
    public String togglePaid(@PathVariable Long id) {
        Bill bill = billRepository.findById(id).orElse(null);
        if (bill != null) {
            bill.setPaid(!bill.isPaid());
            billRepository.save(bill);
        }
        return "redirect:/";
    }
}
