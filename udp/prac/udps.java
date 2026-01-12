import java.util.*;
import java.net.*;
import java.io.*;

public class udps{
    public static void main(String args[]) throws Exception{
        Scanner sc = new Scanner(System.in);
        DatagramSocket ds = new DatagramSocket();
        InetAddress c_address = InetAddress.getByName("127.0.0.1");
        while(true){
            String message = sc.nextLine();
            byte[] b = message.getBytes();
            DatagramPacket dp = new DatagramPacket(b,b.length,c_address,4000);
            ds.send(dp);
            if(message.equalsIgnoreCase("exit")){
                ds.close();
                break;
            }
        }
    }
}