import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.LongSupplier;

public class RateLimiterDemo {
    public static void main(String[] args) throws Exception {
        AtomicLong time = new AtomicLong();
        RateLimiter limiter = new TokenBucketRateLimiter(3, 1, time::get);
        for (int i = 1; i <= 4; i++) System.out.println("asha #" + i + " " + limiter.allow("asha"));
        System.out.println("ravi #1 " + limiter.allow("ravi"));
        time.addAndGet(1_000_000_000L);
        System.out.println("1s later, asha " + limiter.allow("asha") + ", then " + limiter.allow("asha"));

        RateLimiter burst = new TokenBucketRateLimiter(100, 1, () -> 0L);
        AtomicInteger ok = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(16);
        for (int i = 0; i < 1000; i++) pool.execute(() -> { if (burst.allow("x")) ok.incrementAndGet(); });
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("1000 calls, 100 tokens, allowed " + ok.get());
    }
}

interface RateLimiter { boolean allow(String user); }

class TokenBucketRateLimiter implements RateLimiter {
    private final int capacity;
    private final double perSecond;
    private final LongSupplier nanoClock;                       // passed in, so tests can move time
    private final Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();

    TokenBucketRateLimiter(int capacity, double perSecond, LongSupplier nanoClock) {
        this.capacity = capacity;
        this.perSecond = perSecond;
        this.nanoClock = nanoClock;
    }

    public boolean allow(String user) {
        return buckets
            .computeIfAbsent(user, u -> new TokenBucket(capacity, perSecond, nanoClock))
            .tryTake();
    }
}

class TokenBucket {
    private final int capacity;
    private final double perSecond;
    private final LongSupplier nanoClock;
    private double tokens;
    private long lastRefill;

    TokenBucket(int capacity, double perSecond, LongSupplier nanoClock) {
        this.capacity = capacity;
        this.perSecond = perSecond;
        this.nanoClock = nanoClock;
        this.tokens = capacity;                                 // start full
        this.lastRefill = nanoClock.getAsLong();
    }

    synchronized boolean tryTake() {
        long now = nanoClock.getAsLong();
        double seconds = (now - lastRefill) / 1e9;
        tokens = Math.min(capacity, tokens + seconds * perSecond);
        lastRefill = now;
        if (tokens < 1) return false;
        tokens--;
        return true;
    }
}
