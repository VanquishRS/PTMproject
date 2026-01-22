package test;

import java.util.ArrayList;
import java.util.HashMap;

import test.TopicManagerSingleton.TopicManager;

public class Graph extends ArrayList<Node>{
    private HashMap<String,Node> nodeMap;

    private Node getNode(String n){
        if(!nodeMap.containsKey(n)){
            Node tmp = new Node(n);
            nodeMap.put(n , tmp);
        }
        return nodeMap.get(n);
    }

    public boolean hasCycles() {
        for (Node n : this){
            if(n.hasCycles())
                return true;
        }
        return false;
    }
    public void createFromTopics(){
        clear();
        nodeMap = new HashMap<String,Node>();

        TopicManager tmg = TopicManagerSingleton.get();
        for (Topic t : tmg.getTopics()){
            Node tNode = getNode("T" + t.name);
            for (Agent a : t.getSubs()){
                Node aNode = getNode("A" + a.getName());
                tNode.addEdge(aNode);
            }
            for (Agent p : t.getPubs()){
                Node pNode = getNode("A" + p.getName());
                pNode.addEdge(tNode);
            }
        }
        addAll(nodeMap.values());
    }
}
