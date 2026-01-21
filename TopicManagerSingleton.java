package test;


import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TopicManagerSingleton {

    public static class TopicManager{
        final static TopicManager instance = new TopicManager();
        Map<String,Topic> topics;

        private TopicManager(){
            topics = new ConcurrentHashMap<String,Topic>();
        }

        public void clear(){
            topics.clear();
        }

        public Collection<Topic> getTopics(){
            return topics.values();
        }

        public Topic getTopic(String s){
            if(!topics.containsKey(s)){
                Topic t = new Topic(s);
                topics.put(s,t);
            }
            return topics.get(s);
        }
    }
    public  static TopicManager get(){
        return TopicManager.instance;
    }
    
}
