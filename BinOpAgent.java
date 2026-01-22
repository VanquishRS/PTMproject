package test;

import java.util.function.BinaryOperator;

import test.TopicManagerSingleton.TopicManager;

public class BinOpAgent implements Agent{

    Double valA, valB;
    String agentName, topicA, topicB, output;
    BinaryOperator<Double> operator;
    TopicManager tmg;

    public BinOpAgent(String name, String a,String b, String des, BinaryOperator<Double> op) {
        tmg = TopicManagerSingleton.get();
        tmg.getTopic(a).subscribe(this);
        tmg.getTopic(b).subscribe(this);
        tmg.getTopic(des).addPublisher(this);

        agentName = name;
        topicA = a;
        topicB = b;
        output = des;
        operator = op;
        valA = Double.NaN;
        valB = Double.NaN;
    }


    @Override
    public String getName() {
        return agentName;
    }

    @Override
    public void reset() {
        valA = 0.0;
        valB = 0.0;
    }

    @Override
    public void callback(String topic, Message msg) {
        if (topic.equals(topicA))
            valA = msg.asDouble;
        if (topic.equals(topicB))
            valB = msg.asDouble;

        if (!valB.isNaN() && !valA.isNaN())
            tmg.getTopic(output).publish(new Message("" + operator.apply(valA,valB)));

    }

    @Override
    public void close() {
    }
}
