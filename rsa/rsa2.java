import java.util.*;
import java.io.*;
import java.math.*;
import java.nio.charset.*;


public class rsa2{
    int N,e,d;
    public static void main(String args[]){
        int p,q,phi,n;
        Scanner sc = new Scanner(System.in);
        p = sc.nextInt();
        q = sc.nextInt();
        n=p*q;
        N=n;
        phi=(p-1)*(q-1);
        e = coprime(phi);
        d = gcd2(phi,e);
        System.out.println(e+"   "+d);
        String m = sc.next();
        System.out.println("string :"+m);
        System.out.println("bytes :"+bytesToString(m.getBytes()));
        byte[] en = encrypt(m.getBytes());
        byte[] de = decrypt(en);
        System.out.println("rec : "+bytesToString(de));
        System.out.println("string : "+new String(de,StandardCharsets.UTF_8));

    }
    public static int gcd(int a,int b){
        while(b!=0){
            int t = a%b;
            a=b;
            b=t;
        }
        return a;
    }
    public static int coprime(int phi){
        int a=2;
        while(a<phi){
            if(gcd(a,phi)==1){
                return a;
            }
            a++;
        }
        return -1;
    }
    public static int gcd2(int a,int b){
        int t1=0,t2=1,t=0;
        while(b!=0){
            int temp = a%b;
            int q = (int)(a/b);
            a=b;
            b=temp;
            t=t1-q*t2;
            t1=t2;
            t2=t;
        }
        return t1;
    }
    // public static void main(String[] args) throws IOException {
    //     RSA rsa = new RSA();
    //     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    //     System.out.println("Enter the plain text: ");
    //     String testString = br.readLine();
    //     System.out.println("Encrypting string: " + testString);
    //     System.out.println("String in bytes: " + bytesToString(testString.getBytes()));
    //     byte[] encrypted = rsa.encrypt(testString.getBytes());
    //     byte[] decrypted = rsa.decrypt(encrypted);
    //     System.out.println("Decrypting Bytes: " + bytesToString(decrypted));
    //     System.out.println("Decrypted string: " + new String(decrypted, StandardCharsets.UTF_8));
    // }
    public static String bytesToString(byte[] encrypted) {
        StringBuilder result = new StringBuilder();
        for (byte b : encrypted) {
            result.append(Byte.toString(b));
        }
        return result.toString();
    }

    public static byte[] encrypt(byte[] message) {
        return (new BigInteger(message)).modPow(e, N).toByteArray();
    }

    public static byte[] decrypt(byte[] message) {
        return (new BigInteger(message)).modPow(d, N).toByteArray();
    }
}