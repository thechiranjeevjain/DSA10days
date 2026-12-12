package org.chijai.concurrency;

import java.util.concurrent.locks.ReentrantLock;

/** LeetCode 1279 - Traffic Light Controlled Intersection. */
public class TrafficLight {

    private final ReentrantLock intersection = new ReentrantLock(true);
    private int greenRoad = 1;

    public TrafficLight() {
    }

    public void carArrived(
            int carId,
            int roadId,
            int direction,
            Runnable turnGreen,
            Runnable crossCar) throws InterruptedException {

        intersection.lockInterruptibly();
        try {
            if (greenRoad != roadId) {
                turnGreen.run();
                greenRoad = roadId;
            }
            crossCar.run();
        } finally {
            intersection.unlock();
        }
    }
}
