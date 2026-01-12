import java.io.*;
import java.net.*;
import java.util.*;

public class udpc{
    public static void main(String args[]) throws Exception{
        DatagramSocket ds = new DatagramSocket(4000);
        System.out.println("received : ");
        while(true){
            byte[] buf = new byte[65555];
            DatagramPacket dp = new DatagramPacket(buf,buf.length);
            ds.receive(dp);
            String message = new String(buf).trim();
            System.out.println(message);
            if(message.equalsIgnoreCase("exit")){
                ds.close();
                break;
            }
        }
    }
}