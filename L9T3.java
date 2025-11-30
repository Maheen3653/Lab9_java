import java.util.*;
public class L9T3 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int size = 10;

        int[] array = new int [size];
        int[] reversed = new int [size];
        
        for(int i = 0; i<size; i++){
            array[i] = sc.nextInt();
        }
            for(int j = 0; j < size; j++){
            
            reversed[j] = array[size - 1 - j];
        }
        for(int j = 0; j < size; j++){
        System.out.print(reversed[j] + " ");
    }
}
}


