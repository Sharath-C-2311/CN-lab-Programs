
import java.io.*;
import java.net.*;

public class p2{
    public static void main(String args[]) throws Exception{
        ServerSocket sersoc = new ServerSocket(4000);
        Socket sock = sersoc.accept();
        InputStream ips = sock.getInputStream();
        BufferedReader bf = new BufferedReader(new InputStreamReader(ips));
        String str = bf.readLine();

        OutputStream ost = sock.getOutputStream();
        PrintWriter pw  = new PrintWriter(ost,true);

        try{
            BufferedReader br = new BufferedReader(new FileReader(str));
            String s;
            while((s=br.readLine())!=null){
                pw.println(s);
            }
            br.close();
        }
        catch(FileNotFoundException e){
            System.out.println(e);
        }
        finally{
            bf.close();
            pw.close();
            sock.close();
            sersoc.close();
        }
    }
}