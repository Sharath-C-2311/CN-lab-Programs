
import java.util.*;

public class bell2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n:");
        int n = sc.nextInt();
        int [][] graph = new int[n][n];
        int [] dist = new int[n];

        System.out.print("enter graph ");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                graph[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[0]=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    if(graph[j][k]!=0 && dist[j]!=Integer.MAX_VALUE && dist[j]+graph[j][k] < dist[k]){
                        dist[k] = dist[j]+graph[j][k];
                    }
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(graph[i][j]!=0 && dist[i]!=Integer.MAX_VALUE && dist[i]+graph[i][j] < dist[j]){
                    System.out.println("Negative cycles detected");
                    return;
                }
            }
        }

        for(int i=0;i<n;i++){
            System.out.println((i+1)+" "+dist[i]);
        }
    }
}