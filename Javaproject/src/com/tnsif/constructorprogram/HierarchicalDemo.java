package com.tnsif.constructorprogram;


class Transport {
    void start() {
        System.out.println("Transport starts");
    }
}

class Bus extends Transport {
    void move() {
        System.out.println("Bus is moving");
    }
}

class Train extends Transport {
    void run() {
        System.out.println("Train is running");
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {

        Bus b = new Bus();
        b.start();
        b.move();

        Train t = new Train();
        t.start();
        t.run();
    }
}



