import java.util.*;

public class FractionalKnapSack
{
    public static void main(String[] args) {
        int weight[] = {10, 17, 30, 25};
        int value[] = {60, 100, 120, 200};
        double W = 50;
        double capacity = 0, profit = 0;
        double ratio[][] = new double[weight.length][2];
        for(int i=0; i<weight.length; i++){
            ratio[i][0] = i;
            ratio[i][1] = (double) value[i] / weight[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        // for(int i=0; i<weight.length; i++){
        //     System.out.print((int)ratio[i][0]+" ");
        //     System.out.print(ratio[i][1]);
        //     System.out.println();
        // }

        for(int i=weight.length-1; i>=0; i--){
            if(W >= capacity){
                capacity += weight[(int)ratio[i][0]];
                W = W-weight[(int)ratio[i][0]];
                profit += value[(int)ratio[i][0]];
            }else{
                profit += ratio[i][1]*W;
                break;
            }
        }
        System.out.println(profit);

    }
}