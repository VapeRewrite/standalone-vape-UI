package gg.vape.event;

import java.util.concurrent.atomic.AtomicInteger;

public class EventListeners {
    private final AtomicInteger listenerCount = new AtomicInteger(0);

    public void incrementListenerCount() {
        this.listenerCount.incrementAndGet();
    }

    public boolean hasListeners() {
        return this.listenerCount.get() > 0;
    }

    public void decrementListenerCount() {
        this.listenerCount.decrementAndGet();
    }
}
