import java.net.*;
import java.util.*;
import java.io.*;

public class cl{
    public static void main(String args[]) throws Exception{
        Socket sock = new Socket("127.0.0.1",4000);
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String str = bf.readLine();

        OutputStream ost = sock.getOutputStream();
        PrintWriter pw = new PrintWriter(ost,true);
        pw.println(str);

        InputStream iso = sock.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(iso));
        String s;
        while((s=br.readLine())!=null){
            System.out.println(s);
        }
    }
}