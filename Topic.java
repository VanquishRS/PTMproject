package test;

import java.util.ArrayList;
import java.util.List;

public class Topic {
    public final String name;
    List<Agent> subs;
    List<Agent> pubs;

    Topic(String name){
        this.name=name;
        subs = new ArrayList<Agent>();
        pubs = new ArrayList<Agent>();
    }

    public List<Agent> getSubs(){
        return subs;
    }

    public List<Agent> getPubs(){
        return pubs;
    }

    public void subscribe(Agent a){

        subs.add(a);
    }

    public void unsubscribe(Agent a){
        if (subs.contains(a))
            subs.remove(a);
    }

    public void publish(Message m){
        for (Agent a : subs){
            a.callback(name, m);
        }
    }

    public void addPublisher(Agent a){
        pubs.add(a);
    }

    public void removePublisher(Agent a){
        if (pubs.contains(a))
            pubs.remove(a);
    }


}