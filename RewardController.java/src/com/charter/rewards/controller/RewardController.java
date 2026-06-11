package com.charter.rewards.controller;

import java.util.List;
import java.util.stream.Collectors;

/*import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;*/

import com.charter.rewards.dto.RewardResponse;
import com.charter.rewards.model.Transaction;
import com.charter.rewards.repository.TransactionRepository;
import com.charter.rewards.service.RewardService;

@RestController
public class RewardController {

    private final RewardService rewardService;
    private final TransactionRepository repository;

    public RewardController(
            RewardService rewardService,
            TransactionRepository repository) {

        this.rewardService = rewardService;
        this.repository = repository;
    }

    @GetMapping("/api/rewards/{customerId}")
    public RewardResponse getRewards(
            @PathVariable Long customerId) {

        List<Transaction> transactions =
                repository.getTransactions()
                          .stream()
                          .filter(t -> t.getCustomerId()
                                        .equals(customerId))
                          .collect(Collectors.toList());

        return rewardService.calculateRewards(
                customerId,
                transactions);
    }
}