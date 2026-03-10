package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repo.PayRepo;

@Service
public class PaySer 
{
    @Autowired
    PayRepo r;

    public Payment add(Payment p)
    {
        return r.save(p);
    }

    public List<Payment> getAll()
    {
        return r.findAll();
    }
}