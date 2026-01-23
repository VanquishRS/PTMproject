package test;

import java.io.IOException;

public interface Config {
    void create() throws IOException;
    String getName();
    int getVersion();
    void close();
}
