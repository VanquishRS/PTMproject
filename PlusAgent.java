package test;

import test.TopicManagerSingleton.TopicManager;

import java.util.function.BinaryOperator;

public class PlusAgent implements Agent{

    Double valA, valB;
    String agentName, topicA, topicB, output;
    TopicManager tmg;
    BinaryOperator<Double> op;

    public PlusAgent(String[] subs, String[] pubs){
        tmg = TopicManagerSingleton.get();
        topicA = subs[0];
        topicB = subs[1];
        output = pubs[0];
        op = (x,y) -> x+y;
        agentName = "PlusAgent";

        tmg.getTopic(topicA).subscribe(this);
        tmg.getTopic(topicB).subscribe(this);
        tmg.getTopic(output).addPublisher(this);
        valA = 0.0;
        valB = 0.0;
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
        if(topic.equals(topicA))
            valA = msg.asDouble;
        if (topic.equals(topicB))
            valB = msg.asDouble;
        if (!valB.isNaN() && !valA.isNaN())
            tmg.getTopic(output).publish(new Message("" + op.apply(valA, valB)));
    }

    @Override
    public void close() {
    }
}
