package com.example.firstusingmaven.ratelimit;

import java.time.Instant;

/**
 * STEP 1: One token bucket (no clients, no web - just the idea).
 *
 * The bucket has:
 * - a max number of tokens (capacity)
 * - tokens refill at a fixed rate per second (refillPerSecond)
 *
 * When we "try to consume" we: refill based on time passed, then take 1 token if we have any.
 */
public class TokenBucket {

    // How many tokens the bucket can hold at most (e.g. 10)
    private final double capacity;

    // How many tokens we add per second (e.g. 2)
    private final double refillPerSecond;

    // Current number of tokens in the bucket (changes over time)
    private double tokens;

    // When we last updated "tokens" - so we know how much time passed
    private Instant lastRefillTime;

    /**
     * Create a new bucket: full of tokens, last refill time = now.
     */
    public TokenBucket(double capacity, double refillPerSecond) {
        this.capacity = capacity;
        this.refillPerSecond = refillPerSecond;
        this.tokens = capacity;           // start full
        this.lastRefillTime = Instant.now();
    }

    /**
     * Try to use 1 token (e.g. for one request).
     *
     * @return true if we had a token and used it (request allowed), false if no token (request denied)
     */
    public synchronized boolean tryConsume() {
        Instant now = Instant.now();

        // How many seconds passed since we last updated?
        long elapsedMillis = now.toEpochMilli() - lastRefillTime.toEpochMilli();
        double elapsedSeconds = elapsedMillis / 1000.0;

        // Add tokens for that time (but don't go above capacity)
        double refill = elapsedSeconds * refillPerSecond;
        tokens = tokens + refill;
        if (tokens > capacity) {
            tokens = capacity;
        }

        // Update "last refill time" to now for next time
        lastRefillTime = now;

        // Do we have at least 1 token to use?
        if (tokens >= 1) {
            tokens = tokens - 1;
            return true;   // allowed
        } else {
            return false;  // denied (don't change tokens - we already refilled above)
        }
    }

    // --- Just for testing: run this class and see allow/deny for 15 "requests" ---
    public static void main(String[] args) throws InterruptedException {
        TokenBucket bucket = new TokenBucket(10, 2.0);  // 10 max, 2 per second refill

        System.out.println("First 12 requests (no waiting):");
        for (int i = 1; i <= 12; i++) {
            boolean allowed = bucket.tryConsume();
            System.out.println("  Request " + i + ": " + (allowed ? "allowed" : "DENIED"));
        }

        System.out.println("\nWait 3 second, then 3 more requests:");
        Thread.sleep(3000);
        for (int i = 13; i <= 19; i++) {
            boolean allowed = bucket.tryConsume();
            System.out.println("  Request " + i + ": " + (allowed ? "allowed" : "DENIED"));
        }
    }
}
