import java.util.*;

public class crc2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter data :");
        String d = sc.next();
        System.out.println("Enter gen:");
        String gen = sc.next();

        int [] data = new int[d.length()+gen.length()-1];
        int [] div = new int[gen.length()];

        for(int i=0;i<d.length();i++){
            data[i] = Integer.parseInt(d.charAt(i)+"");
        }
        for(int i=0;i<gen.length();i++){
            div[i] = Integer.parseInt(gen.charAt(i)+"");
        }

        for (int i=0;i<gen.length();i++){
            if(data[i]==1){
                for(int j=0;j<gen.length();j++){
                    data[i+j]^=div[j];
                }
            }
        }

        System.out.println("Checksum is:");
        for(int i=0;i<data.length;i++){
            System.out.print(data[i]);
        }
        
        for(int i=0;i<d.length();i++){
            data[i] = Integer.parseInt(d.charAt(i)+"");
        }
        System.out.println("\n2Checksum is:");
        for(int i=0;i<data.length;i++){
            System.out.print(data[i]);
        }

        System.out.println("\nReceiver\nenter data :");
        d = sc.next();
        System.out.println("Enter gen:");
        gen = sc.next();

        int [] dat = new int[d.length()+gen.length()-1];
        int [] di = new int[gen.length()];

        for(int i=0;i<d.length();i++){
            dat[i] = Integer.parseInt(d.charAt(i)+"");
        }
        for(int i=0;i<gen.length();i++){
            di[i] = Integer.parseInt(gen.charAt(i)+"");
        }

        for (int i=0;i<d.length();i++){
            if(dat[i]==1){
                for(int j=0;j<gen.length();j++){
                    dat[i+j]^=di[j];
                }
            }
        }
        System.out.println("receiver : Checksum is:");
        for(int i=0;i<dat.length;i++){
            System.out.print(dat[i]);
        }
    }
}