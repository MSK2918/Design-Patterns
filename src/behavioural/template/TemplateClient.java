package behavioural.template;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class ModelTrainer {
    abstract void trainModel();

    abstract void evaluateModel();

    public final void trainPipeline(String dataPath) {
        loadData(dataPath);
        preProcessData();
        trainModel();
        evaluateModel();
        saveModel();
    }

    void loadData(String dataPath) {
        System.out.println("Loading model data from " + dataPath);
    }

    void preProcessData() {
        System.out.println("Preprocessing model data...");
    }

    void saveModel() {
        System.out.println("Saving model to disk as default format");
    }

}


class NeuralNetworkTrainer extends ModelTrainer {
    @Override
    void trainModel() {
        System.out.println("Training neural network model..");
    }

    @Override
    void evaluateModel() {
        System.out.println("Evaluating neural network model..");
    }

    @Override
    void saveModel() {
        System.out.println("Serializing network weights to .h5 file...");
    }
}

class DecisionTreeTrainer extends ModelTrainer {

    @Override
    void trainModel() {
        System.out.println("Training decision tree model..");
    }

    @Override
    void evaluateModel() {
        System.out.println("Evaluating decision tree model..");
    }

}

public class TemplateClient {

    public static void train() {
        System.out.println("...Neural network training...");
        ModelTrainer neuralNetworkTrainer = new NeuralNetworkTrainer();
        neuralNetworkTrainer.trainPipeline("data/images/");

        System.out.println();

        System.out.println("...Decision tree training...");
        ModelTrainer decisionTrainer = new DecisionTreeTrainer();
        decisionTrainer.trainPipeline("data/iris.csv");
    }
}
