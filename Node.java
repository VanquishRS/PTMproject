package test;

import java.util.ArrayList;
import java.util.List;


public class Node {
    private String name;
    private List<Node> edges;
    private Message msg;

    public Node(String name){
        this.name = name;
        edges = new ArrayList<Node>();
        msg = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Node> getEdges() {
        return edges;
    }

    public void setEdges(List<Node> edges) {
        this.edges = edges;
    }

    public Message getMsg() {
        return msg;
    }

    public void setMsg(Message msg) {
        this.msg = msg;
    }


    public void addEdge(Node n){
        edges.add(n);
    }

    public boolean hasCycles(){

        return checkLoops(this, new ArrayList<Node>());
    }

    private boolean checkLoops(Node n, List<Node> visited){
        // if the node is already been visited once:
        if (visited.contains(n))
            return true;
        visited.add(n);

        for (Node other : n.edges){
            if (checkLoops(other, new ArrayList<>(visited)))
                return true;
        }
        return false;
    }
}