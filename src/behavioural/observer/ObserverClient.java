package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

interface ISubscriber {
    void update();
}

interface IChannel {
    void subscribe(ISubscriber subscriber);

    void unsubscribe(ISubscriber subscriber);

    void notifySubscribers();
}


class Channel implements IChannel {
    private final List<ISubscriber> subscribers = new ArrayList<ISubscriber>();
    private String channelName;
    private String latestVideo;

    public Channel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
        }
    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        if (subscriber != null)
            subscribers.remove(subscriber);
    }

    // notify all subscribers for latest video
    @Override
    public void notifySubscribers() {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update();
        }
    }

    public void uploadVideo(String title) {
        latestVideo = title;
        System.out.println("Video uploaded: " + latestVideo);
        notifySubscribers();
    }

    public String getLatestVideo() {
        return "Check out our latest video : " + latestVideo;
    }
}


class Subscriber implements ISubscriber {
    private String name;
    private Channel channel;

    public Subscriber(String name, Channel channel) {
        this.name = name;
        this.channel = channel;
    }


    // channel calls this method for each subscriber
    @Override
    public void update() {
        System.out.print("""
                Hey %s ❤️, %s
                """.formatted(name, this.channel.getLatestVideo()));
    }
}

public class ObserverClient {

    public static void invoke() {
        // create channel
        Channel channel = new Channel("MSK2918");

        // create subscribers
        ISubscriber chrisSubscriber = new Subscriber("Chris", channel);
        ISubscriber rahulSubscriber = new Subscriber("Rahul", channel);
        ISubscriber gautamSubscriber = new Subscriber("Gautam", channel);

        // now Chris and Rahul subscribes to MSK2918 channel
        channel.subscribe(chrisSubscriber);
        channel.subscribe(rahulSubscriber);
        channel.subscribe(gautamSubscriber);

        // now upload video on that channel : all subscribers are notified
        channel.uploadVideo("Java - A Programming language");

        // now Rahul unsubscribes to that channel
        channel.unsubscribe(rahulSubscriber);

        // now upload another video : only Chris and gautam are notified
        channel.uploadVideo("Spring boot - A Java Backend framework");

    }
}
