package com.example.designpattern.ObserverPattern;


import java.util.ArrayList;
import java.util.List;

interface Subject {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers();
}

interface Observer {
    void update();
}

class youtubeChannel implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String videoTitle;

    public void uploadVideo(String videoTitle) {
        setVideoTitle(videoTitle);
        notifyObservers();
    }

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }
}

class Subscriber implements Observer {
    private final String name;

    Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update() {
        System.out.println("Subscriber " + name + " has been notified");
    }
}



public class YoutubeSubscriberExample {

    public static void main(String[] args) {

        youtubeChannel channel = new youtubeChannel();

        Subscriber user1 = new Subscriber("User1");
        Subscriber user2 = new Subscriber("User2");
        Subscriber user3 = new Subscriber("User3");
        Subscriber user4 = new Subscriber("User4");

        channel.subscribe(user1);
        channel.subscribe(user2);
        channel.subscribe(user3);
        channel.subscribe(user4);

        channel.notifyObservers();

        System.out.println("\nAfter removing User3");
        channel.unsubscribe(user3);

        channel.notifyObservers();

        
    }
}
