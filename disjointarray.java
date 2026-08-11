
public class disjointarray{
    static void disjoin(int a1[],int a2[]){
        boolean ans = false;
        for(int i = 0; i < a1.length; i++){
            for(int j = 0; j < a2.length; j++){
                if(a1[i] == a2[j]){
                    ans = true;
                    break;
                }
            }
        }
        if(ans == true){
             System.out.println("Array is not disjoint");
        }
        else{
            System.out.println("Array is disjoint");
        }
    }
    public static void main(String[] args) {
        int []arr1  =  {1, 2, 3, 4, 5};
        int []arr2 =   {45, 7, 8, 9, 10};
        
        
        disjoin(arr1,arr2);
    }
}