package test;


import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class GenericConfig implements Config {
    int version;
    String name, filePath;
    List<Agent> agentlist;

    public GenericConfig(){
        name = "genericCongig";
        version = 0;
        agentlist = new ArrayList<Agent>();
    }

    public void setConfFile(String path){
        filePath = path;
    }

    @Override
    public void create(){
        try {
            List<String> stream = Files.readAllLines(Paths.get(filePath));
            if (stream.size() % 3 == 0){
                for (int i = 0; i < stream.size() ; i += 3){
                    String agentName = stream.get(i);
                    String param1 = stream.get(i + 1);
                    String param2 = stream.get(i + 2);

                    String[] subs = param1.split(",");
                    String[] pubs = param2.split(",");

                    Class<?> clazz = Class.forName(agentName);
                    if (Agent.class.isAssignableFrom(clazz)){
                        Agent a =(Agent) clazz.getConstructor(String[].class, String[].class).newInstance(subs,pubs);
                        agentlist.add(new ParallelAgent(a));
                    }
                }
            }
        } catch (IOException | ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getVersion() {
        return version;
    }

    @Override
    public void close() {
        if(!agentlist.isEmpty()) {
            for (Agent a : agentlist) {
                a.close();
            }
            agentlist.clear();
        }
    }
}
