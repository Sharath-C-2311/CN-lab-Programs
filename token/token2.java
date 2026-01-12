import java.util.*;

public class token2{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int bucket_cap,t_rate,t_rem=0;
        System.out.println("Enter bucket capacity :");
        bucket_cap = sc.nextInt();
        System.out.println("Enter token generation rate :");
        t_rate = sc.nextInt();
        System.out.println("Enter number of cycles :");
        int n=sc.nextInt();
        int[] pack = new int[n];
        System.out.println("Enter packet sizes : ");
        int sent=0;
        System.out.println("time\ttoken_req\ttoken_sent\ttoken_rem");
        for(int i=0;i<n;i++){
            int t_req = t_rate;

            if(t_req+t_rem > bucket_cap){
                sent = bucket_cap-t_rem;
                t_rem = bucket_cap;
            }
            else{
                sent = t_req;
                t_rem += t_req;
            }
            System.out.println((i+1)+"\t"+t_req+"\t"+sent+"\t"+t_rem);
        }
    }
}