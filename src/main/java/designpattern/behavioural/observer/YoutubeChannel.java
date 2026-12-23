package designpattern.behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements Subject{
    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer: observers){
            observer.update(message);
        }
    }

    public void uploadVideo(String title){
        notifyObservers("New video uploaded: " + title);
    }

//    Observer observer1 = new Subscriber("aniket");
//    Observer observer2 = new Subscriber("amit");
//    Observer observer3 = new Subscriber("rahul");
//
//    YoutubeChannel youtubeChannel = new YoutubeChannel();
//        youtubeChannel.subscribe(observer1);
//        youtubeChannel.subscribe(observer3);
//        youtubeChannel.subscribe(observer2);
//
//        youtubeChannel.uploadVideo("Video 1");
}
