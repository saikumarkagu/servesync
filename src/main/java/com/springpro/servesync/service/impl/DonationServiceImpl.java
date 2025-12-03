package com.springpro.servesync.service.impl;

import com.springpro.servesync.model.Donation;
import com.springpro.servesync.repository.DonationRepository;
import com.springpro.servesync.service.DonationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service   // 👈 This is what makes it a Spring bean
public class DonationServiceImpl implements DonationService {

    private final DonationRepository donationRepository;

    // Spring will inject DonationRepository here
    public DonationServiceImpl(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    @Override
    public Donation create(Donation donation) {
        return donationRepository.save(donation);
    }

    @Override
    public List<Donation> findByDonorId(Long donorId) {
        return donationRepository.findByDonorId(donorId);
    }

    @Override
    public List<Donation> findAll() {
        return donationRepository.findAll();
    }

    @Override
    public Donation findById(Long id) {
        return donationRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        donationRepository.deleteById(id);
    }
}
