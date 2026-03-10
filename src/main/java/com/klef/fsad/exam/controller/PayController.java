package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.service.PaySer;

@RestController
@RequestMapping("/pay")
public class PayController 
{
    @Autowired
    PaySer s;

    // POST - Add Payment
    @PostMapping("/add")
    public Payment add(@RequestBody Payment p)
    {
        return s.add(p);
    }

    // GET - View Payments
    @GetMapping("/all")
    public List<Payment> get()
    {
        return s.getAll();
    }
}