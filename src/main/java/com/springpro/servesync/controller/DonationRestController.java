package com.springpro.servesync.controller;

import com.springpro.servesync.model.Donation;
import com.springpro.servesync.service.DonationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
public class DonationRestController {

    private final DonationService donationService;

    // 👇 Constructor injection – Spring will inject DonationServiceImpl here
    public DonationRestController(DonationService donationService) {
        this.donationService = donationService;
    }

    @PostMapping
    public Donation create(@RequestBody Donation donation) {
        return donationService.create(donation);
    }

    @GetMapping
    public List<Donation> getAll() {
        return donationService.findAll();
    }
}
