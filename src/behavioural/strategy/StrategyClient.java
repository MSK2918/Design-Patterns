package behavioural.strategy;

interface WalkableRobot {
    void walk();
}

interface TalkableRobot {
    void talk();
}

class NormalWalk implements  WalkableRobot {

    @Override
    public void walk() {
        System.out.println("Walking normally...");
    }
}


class NoWalk implements  WalkableRobot {

    @Override
    public void walk() {
        System.out.println("Not Walking..");
    }
}


class NormalTalk implements TalkableRobot {

    @Override
    public void talk() {
        System.out.println("Talking normally...");
    }
}


class NoTalk implements TalkableRobot {

    @Override
    public void talk() {
        System.out.println("Not Talking..");
    }
}


abstract class Robot {
    private final TalkableRobot talkableRobot;
    private final WalkableRobot walkableRobot;

    protected Robot(TalkableRobot talkableRobot, WalkableRobot walkableRobot) {
        this.talkableRobot = talkableRobot;
        this.walkableRobot = walkableRobot;
    }

    void walk() {
        walkableRobot.walk();
    }

    void talk() {
        talkableRobot.talk();
    }

    abstract void projection();

}

class CompanionRobot extends Robot {

    public CompanionRobot(TalkableRobot talkableRobot, WalkableRobot walkableRobot) {
        super(talkableRobot, walkableRobot);
    }

    @Override
    void projection() {
        System.out.println("Displaying Companion robot projection...");
    }
}

class WorkerRobot extends Robot {

    public WorkerRobot(TalkableRobot talkableRobot, WalkableRobot walkableRobot) {
        super(talkableRobot, walkableRobot);
    }

    @Override
    void projection() {
        System.out.println("Displaying Worker robot projection...");
    }
}


public class StrategyClient {

    public static void execute() {
        Robot robot1 = new CompanionRobot(new NormalTalk(), new NoWalk());
        robot1.talk();
        robot1.walk();
        robot1.projection();

        System.out.println("-------------------------");

        Robot robot2 = new WorkerRobot(new NoTalk(), new NormalWalk());
        robot2.talk();
        robot2.walk();
        robot2.projection();

    }
}












