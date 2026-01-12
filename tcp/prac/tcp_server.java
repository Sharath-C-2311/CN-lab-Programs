import java.net.*;
import java.io.*;



public class tcp_server{
    public static void main(String args[]) throws Exception{
        ServerSocket sersock = new ServerSocket(4000);
        System.out.println("Server started");
        Socket sock = sersock.accept();
        System.out.println("connected to server ");
        InputStream ios = sock.getInputStream();
        BufferedReader readcon = new BufferedReader(new InputStreamReader(ios));
        String fname = readcon.readLine();

        OutputStream ost = sock.getOutputStream();
        PrintWriter pw = new PrintWriter(ost,true);

        try{
            BufferedReader bf = new BufferedReader(new FileReader(fname));
            String str;
            while((str = bf.readLine())!=null){
                pw.println(str);
            }
            bf.close();
        }
        catch(FileNotFoundException e){
            pw.println("File not found");
        }
        finally{
            pw.close();
            readcon.close();
            sock.close();
            sersock.close();
            
        }
    }
}