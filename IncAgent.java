package test;

import test.TopicManagerSingleton.TopicManager;

public class IncAgent implements Agent {
    Double valA;
    String agentName, topicA, output;
    TopicManager tmg;

    public IncAgent(String[] subs, String[] pubs){
        tmg = TopicManagerSingleton.get();
        topicA = subs[0];
        output = pubs[0];

        tmg.getTopic(topicA).subscribe(this);
        tmg.getTopic(output).addPublisher(this);
        valA = Double.NaN;
    }

    @Override
    public String getName() {
        return agentName;
    }

    @Override
    public void reset() {
    }

    @Override
    public void callback(String topic, Message msg) {
        if(topic.equals(topicA))
            valA = msg.asDouble;
        if (!valA.isNaN())
            tmg.getTopic(output).publish(new Message("" + (valA+1)));
    }

    @Override
    public void close() {

    }
}
