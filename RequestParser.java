package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RequestParser {

    public static RequestInfo parseRequest(BufferedReader reader) throws IOException {

        String line1 = reader.readLine();
        if(line1 == null){
            throw new IOException("Empty request!!");
        }

        String[] sections = line1.split(" ");
        String cmd = sections[0];
        String uri = sections[1];

        ArrayList<String> pathSegments = new ArrayList<>();
        for (String seg : uri.split("/")) {
            if (!seg.equals("")) {
                if (seg.contains("?")) {
                    pathSegments.add(seg.split("\\?")[0]);
                }
                else {
                    pathSegments.add(seg);
                }
            }
        }

        String[] segments = new String[pathSegments.size()];
        segments = pathSegments.toArray(segments);

        Map<String, String> params = new HashMap<>();
        if (uri.contains("?")) {
            String[] uriSplit = uri.split("\\?");
            String[] paramPairs = uriSplit[1].split("&");
            for (String pair : paramPairs) {
                String[] kv = pair.split("=");
                params.put(kv[0], kv[1]);
            }
        }

        line1 = "";

        Map<String, String> headerMap = new HashMap<>();
        int bodySize = 0;

        while (!(line1 = reader.readLine()).equals("")) {
            String[] hdr = line1.split(": ");
            if (hdr.length == 2) {
                headerMap.put(hdr[0], hdr[1]);
                if (hdr[0].equalsIgnoreCase("Content-Length")) {
                    bodySize = Integer.parseInt(hdr[1]);
                }
            }
        }

        StringBuilder bodyContent = new StringBuilder();
        if (bodySize > 0) {
            while (!(line1 = reader.readLine()).equals("")) {
                if (line1.contains("filename=")) {
                    params.put("filename", line1.split("filename=")[1]);
                }
            }

            while (!(line1 = reader.readLine()).equals("")) {
                bodyContent.append(line1 + "\n");
            }

            while (reader.ready()) {
                line1 = reader.readLine();
            }
        }

        return new RequestInfo(cmd, uri, segments, params, bodyContent.toString().getBytes());
    }

	
	// RequestInfo given internal class
    public static class RequestInfo {
        private final String httpCommand;
        private final String uri;
        private final String[] uriSegments;
        private final Map<String, String> parameters;
        private final byte[] content;

        public RequestInfo(String httpCommand, String uri, String[] uriSegments, Map<String, String> parameters, byte[] content) {
            this.httpCommand = httpCommand;
            this.uri = uri;
            this.uriSegments = uriSegments;
            this.parameters = parameters;
            this.content = content;
        }

        public String getHttpCommand() {
            return httpCommand;
        }

        public String getUri() {
            return uri;
        }

        public String[] getUriSegments() {
            return uriSegments;
        }

        public Map<String, String> getParameters() {
            return parameters;
        }

        public byte[] getContent() {
            return content;
        }
    }
}
