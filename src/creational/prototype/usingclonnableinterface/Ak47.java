package creational.prototype.usingclonnableinterface;

import java.util.ArrayList;
import java.util.List;

public class Ak47 implements Cloneable{

    private int accuracy;
    private String color;
    private List<String> metadata = new ArrayList<>();

    public List<String> getMetadata() {
        return metadata;
    }

    public void setMetadata(List<String> metadata) {
        this.metadata = metadata;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "{" +
                "accuracy=" + accuracy +
                ", color='" + color + '\'' +
                ", metadata=" + metadata +
                '}';
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        // logic for deep copy for non-primitive types
        Ak47 ak47 = new Ak47();
        ak47.setColor(this.getColor());
        ak47.setAccuracy(this.getAccuracy());

        // will loop those original metadata (ak47 obj metadata) and get starting ones when ak47 was created with metadata
        for (String metadata : this.getMetadata()) {
            ak47.getMetadata().add(metadata);
        }

        return ak47;
    }
}
