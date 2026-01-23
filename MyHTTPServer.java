package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import test.RequestParser.RequestInfo;

public class MyHTTPServer extends Thread implements HTTPServer {

    int portNum;
    boolean isRunning;
    ConcurrentHashMap<String, Servlet> getHandlers;
    ConcurrentHashMap<String, Servlet> postHandlers;
    ConcurrentHashMap<String, Servlet> deleteHandlers;
    ExecutorService threadPool;

    public MyHTTPServer(int port, int maxThreads)
    {
        this.portNum = port;
        isRunning = false;
        getHandlers = new ConcurrentHashMap<>();
        postHandlers = new ConcurrentHashMap<>();
        deleteHandlers = new ConcurrentHashMap<>();
        threadPool = Executors.newFixedThreadPool(maxThreads);
    }

    private Servlet findServlet(String method, String path)
    {
        ConcurrentHashMap<String, Servlet> handlers = null;
        if (method.equals("GET")) {
            handlers = getHandlers;
        }
        if (method.equals("POST")) {
            handlers = postHandlers;
        }
        if (method.equals("DELETE")) {
            handlers = deleteHandlers;
        }
        if (handlers == null) {
            return null;
        }

        String bestMatch = null;
        int maxLen = 0;
        for (String key : handlers.keySet()) {
            if (path.startsWith(key) && key.length() > maxLen) {
                maxLen = key.length();
                bestMatch = key;
            }
        }
        if (bestMatch != null) {
            return handlers.get(bestMatch);
        }

        return null;
    }

    public void addServlet(String method, String path, Servlet handler)
    {
        if (method.equals("GET")) {
            getHandlers.put(path, handler);
        }
        if (method.equals("POST")) {
            postHandlers.put(path, handler);
        }
        if (method.equals("DELETE")) {
            deleteHandlers.put(path, handler);
        }
    }

    public void removeServlet(String method, String path)
    {
        if (method.equals("GET")) {
            getHandlers.remove(path);
        }
        if (method.equals("POST")) {
            postHandlers.remove(path);
        }
        if (method.equals("DELETE")) {
            deleteHandlers.remove(path);
        }
    }

    public void run()
    {
        try {
            ServerSocket server = new ServerSocket(portNum);
            server.setSoTimeout(1000);
            while (!isRunning) {
                try {
                    Socket client = server.accept();
                    threadPool.execute(() -> {
                        try {
                            BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()));
                            RequestInfo req = RequestParser.parseRequest(input);
                            String httpMethod = req.getHttpCommand();
                            String uri = req.getUri();
                            Servlet servlet = findServlet(httpMethod, uri);
                            if (servlet != null) {
                                servlet.handle(req, client.getOutputStream());
                                servlet.close();
                            }
                            input.close();
                            client.close();
                        }
                        catch (IOException e) {
                        }
                    });
                }
                catch (SocketTimeoutException e) {
                }
            }
            server.close();
        }
        catch (Exception e) {
        }
    }

    public void close() {
        isRunning = true;
        threadPool.shutdownNow();
    }
}
