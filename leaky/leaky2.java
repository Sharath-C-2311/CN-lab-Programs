import java.util.*;

public class leaky2{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int bucket_cap,b_rate;
        System.out.println("Enter bucket capacity :");
        bucket_cap = sc.nextInt();
        System.out.println("Enter bucket rate :");
        b_rate = sc.nextInt();
        System.out.println("Enter number of packets :");
        int n=sc.nextInt();
        int[] pack = new int[n];
        System.out.println("Enter packet sizes : ");
        for(int i=0;i<n;i++){
            pack[i] = sc.nextInt();
        }
        int current_cap=0;
        int rec=-1,sent=0;
        System.out.println("time\tp_size\tAccepted\tsent\tRemaining\n");
        for(int i=0;i<n;i++){
            if(pack[i]!=0){
                if(current_cap + pack[i] > bucket_cap){
                    rec=-1;
                }
                else{
                    current_cap+=pack[i];
                    rec=1;
                }
            }else{
                rec=0;
            }
            if(pack[i]!=0){
                if(current_cap >= b_rate){
                    sent = b_rate;
                    current_cap-=b_rate;
                }
                else{
                    sent = current_cap;
                    current_cap=0;
                }
            }else{
                sent=0;
            }
            if(rec!=-1){
                System.out.println((i+1)+"\t"+pack[i]+"\t"+pack[i]+"\t\t"+sent+"\t"+current_cap);
            }
            else{
                System.out.println((i+1)+"\t"+pack[i]+"\t"+"Dropped"+"\t\t"+sent+"\t"+current_cap);
            }

        }
    }
}