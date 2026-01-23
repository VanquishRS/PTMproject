package test;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ParallelAgent implements Agent{
    protected Agent insideAgent;

    public ParallelAgent(Agent a){
        insideAgent = a;
    }


    @Override
    public String getName() {
        return insideAgent.getName();
    }

    @Override
    public void reset() {
        insideAgent.reset();
    }

    @Override
    public void callback(String topic, Message msg) {
        insideAgent.callback(topic,msg);
    }

    @Override
    public void close() {
        insideAgent.close();
    }
}
