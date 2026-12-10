public class SuffixSum {
    public static void main(String[] args) {
        int [] arr={2,4,6,8,10};
        int n=arr.length;
        int [] ss=new int[n];
        ss[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            ss[i]=arr[i]+ss[i+1];
        }
        for(int i=n-1;i>=0;i--){
            System.out.println(ss[i]+" ");
        }
    }
}