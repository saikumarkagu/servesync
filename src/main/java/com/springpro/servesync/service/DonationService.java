package com.springpro.servesync.service;

import com.springpro.servesync.model.Donation;

import java.util.List;

public interface DonationService {

    Donation create(Donation donation);

    List<Donation> findByDonorId(Long donorId);

    List<Donation> findAll();

    Donation findById(Long id);

    void deleteById(Long id);
}
