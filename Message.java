package test;
import java.util.Arrays;
import java.util.Date;

public class Message {
    public final byte[] data;
    public final String asText;
    public final double asDouble;
    public final Date date;

    public Message(String msg){

        date = new Date();
        asText = msg;
        data = msg.getBytes();
        double d;
        try {
            d = Double.parseDouble(msg);
        } catch (Exception e) {
            d = Double.NaN;
        }
        asDouble = d;
    }

    public Message (double d){
        this(""+d);
    }

    public Message(byte[] data){
        this(new String(data));
    }
}


