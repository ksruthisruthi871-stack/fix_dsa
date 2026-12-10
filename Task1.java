public class Task1 {
     public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int ps[] =new int[arr.length];
        ps[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            ps[i]=ps[i-1]+arr[i];
        }
        
        for(int i=0;i<arr.length;i++){
            System.out.println(ps[i]);
        }
    }    
}