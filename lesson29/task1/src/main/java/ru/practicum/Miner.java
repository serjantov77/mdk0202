package ru.practicum;

import info.schnatterer.mobynamesgenerator.MobyNamesGenerator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Miner {
    private static final Logger log = LoggerFactory.getLogger(Miner.class);
    private static final int CANDIDATES_COUNT = 345;
    private static final int MINING_CYCLES_COUNT = 54321;

    public static void main(String[] args) {
        long start = System.nanoTime();
        log.info("Starting a new JRE coin mining session!");
        try {
            runSession();
            log.info("Mining session finished in {} ms", (System.nanoTime() - start) / 1_000_000);
        } catch (RuntimeException e) {
            log.error("Mining session failed", e);
            throw e;
        }
    }

    private static void runSession() {
        Blockchain blockchain = new Blockchain();
        log.debug("Created a blockchain");
        List<Candidate> candidates = initCandidateList(blockchain, CANDIDATES_COUNT);
        log.debug("Created {} candidates", candidates.size());
        Map<String, Integer> rewards = new HashMap<>();

        for (int cycle = 0; cycle < MINING_CYCLES_COUNT; cycle++) {
            log.trace("Starting mining cycle {}", cycle);
            for (Candidate candidate : candidates) {
                String name = candidate.getName();
                log.trace("Starting candidate try {}", name);
                Optional<Blockchain.Block> block = blockchain.checkHeader(name, candidate.getHeader());
                if (block.isPresent()) {
                    int reward = block.get().getReward();
                    rewards.merge(name, reward, Integer::sum);
                    log.info("Candidate {} received a reward of {}", name, reward);
                } else {
                    log.trace("Candidate {} did not win", name);
                }
            }
        }

        if (rewards.isEmpty()) {
            log.warn("No rewards were earned in {} cycles", MINING_CYCLES_COUNT);
        }
        rewards.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(winner -> log.info("Winner is {} with reward {}", winner.getKey(), winner.getValue()));
    }

    private static List<Candidate> initCandidateList(Blockchain blockchain, int count) {
        List<Candidate> list = new ArrayList<>();
        for (int idx = 0; idx < count; idx++) {
            list.add(new Candidate(blockchain));
        }
        return list;
    }
}

class Candidate {
    private static final Logger log = LoggerFactory.getLogger(Candidate.class);
    private final String name;

    public Candidate(Blockchain blockchain) {
        name = MobyNamesGenerator.getRandomName();
        log.debug("Created candidate {}", name);
    }

    public int[] getHeader() {
        int[] header = new int[Blockchain.HEADER_LENGTH];
        for (int idx = 0; idx < header.length; idx++) {
            header[idx] = (int) Math.min(Math.round(Math.random() * 10), 9);
        }
        if (log.isTraceEnabled()) {
            log.trace("Generated header for {}: {}", name, Arrays.toString(header));
        }
        return header;
    }

    public String getName() {
        return name;
    }
}
