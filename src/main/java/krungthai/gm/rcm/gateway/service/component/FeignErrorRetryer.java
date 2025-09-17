package krungthai.gm.rcm.gateway.service.component;

import feign.RetryableException;
import feign.Retryer;

public class FeignErrorRetryer implements Retryer {
    private final int maxAttempts;
    private final long backoff;
    int attempt;

    public FeignErrorRetryer() {
        this(5000, 0);
    }

    public FeignErrorRetryer(long backoff, int maxAttempts) {
        this.backoff = backoff;
        this.maxAttempts = maxAttempts;
        this.attempt = 1;
    }

    public void continueOrPropagate(RetryableException e) {
        if (attempt++ >= maxAttempts) {
            throw e;
        }

        try {
            Thread.sleep(backoff);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public Retryer clone() {
        return new FeignErrorRetryer(backoff, maxAttempts);
    }
}
