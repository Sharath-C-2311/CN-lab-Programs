import java.util.*;

public class red2{
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter max number of packets :");
        int m = sc.nextInt();
        System.out.println("Enter queue size : ");
        int qs = sc.nextInt();
        System.out.println("Enter threshold : ");
        int t = sc.nextInt();
        System.out.println("enter max prob : ");
        double mp = sc.nextDouble();
        System.out.println("Enter min prob : ");
        double mip = sc.nextDouble();
        
        double slope = (mp-mip)/(qs-t);
        int cqs=0; //current queue size
        Random rand = new Random(System.currentTimeMillis());
        for(int i=0;i<m;i++){
            double dp = mip+slope*(cqs-t);

            if(cqs >= t && rand.nextDouble() < dp){
                System.out.println("Packet dropped");
            }
            else{
                System.out.println((i+1)+" th packet accepted");
                cqs++;
            }
        }
    }
}