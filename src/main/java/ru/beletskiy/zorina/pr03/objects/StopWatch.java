package ru.beletskiy.zorina.pr03.objects;

import java.time.Clock;

public final class StopWatch {
    private final Clock clock;
    private long startTime;
    private long endTime;

    public StopWatch() {
        this(Clock.systemUTC());
    }

    StopWatch(Clock clock) {
        this.clock = clock;
        start();
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void start() {
        startTime = clock.millis();
        endTime = startTime;
    }

    public void stop() {
        endTime = clock.millis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

    public static void main(String[] args) {
        StopWatch watch = new StopWatch();
        watch.stop();
        System.out.println("Начало: " + watch.getStartTime() + " мс");
        System.out.println("Конец: " + watch.getEndTime() + " мс");
        System.out.println("Прошло: " + watch.getElapsedTime() + " мс");
    }
}
