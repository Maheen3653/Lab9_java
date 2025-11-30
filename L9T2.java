import java.util.*;
public class L9T2 {
    public static void main(String [] args){
        int[] array = {1,2,3,4,5,6,7,8,9,10};
        modify(array);
    
        System.out.print  ("Modified values:");
        for(int i=0; i<array.length; i++){
        System.out.print(array[i] + " ");

    }
}
    public static void modify(int[] array){
        for(int i = 0; i < array.length; i++){
           array[i] = array [i] * 3;
        }
        
    }
    
}
