package com.xeno.xenobackend.service;

import com.xeno.xenobackend.model.Customer;
import com.xeno.xenobackend.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SegmentService {

    private final CustomerRepository customerRepository;

    public SegmentService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> evaluateRules(List<String> rules) {
        List<Customer> all = customerRepository.findAll();

        return all.stream().filter(c -> matchesRules(c, rules)).collect(Collectors.toList());
    }

    private boolean matchesRules(Customer c, List<String> rules) {
        for (String rule : rules) {
            rule = rule.toLowerCase().trim();

            if (rule.startsWith("spend>")) {
                double threshold = Double.parseDouble(rule.replace("spend>", ""));
                if (!(c.getTotalSpend() != null && c.getTotalSpend() > threshold)) return false;
            }

            if (rule.startsWith("visits<")) {
                int threshold = Integer.parseInt(rule.replace("visits<", ""));
                if (!(c.getVisits() != null && c.getVisits() < threshold)) return false;
            }

            if (rule.startsWith("inactive>")) {
                int days = Integer.parseInt(rule.replace("inactive>", ""));
                if (c.getLastOrderAt() == null) return true; // never ordered = inactive
                long diff = ChronoUnit.DAYS.between(c.getLastOrderAt(), Instant.now());
                if (!(diff > days)) return false;
            }
        }
        return true;
    }
}
