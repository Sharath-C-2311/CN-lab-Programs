import java.io.*;
import java.net.*;

public class tcp_client{
    public static void main(String args[]) throws Exception{
        Socket sock = new Socket("127.0.0.1",4000);
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String str1 = bf.readLine();
        OutputStream ost = sock.getOutputStream();
        PrintWriter pw = new PrintWriter(ost,true);
        pw.println(str1);
        
        InputStream ios = sock.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(ios));
        String str;
        while((str = br.readLine())!=null){
            System.out.println(str);
        }
        br.close();
        pw.close();
        sock.close();
        bf.close();
    }
}