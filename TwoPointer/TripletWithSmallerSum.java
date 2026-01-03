// User function Template for Java

class Solution {
    long countTriplets(int n, int target, long arr[]) {
        
        long sum=0;
        long count=0;
        
        Arrays.sort(arr);
        
        int i=0,j=1,k=arr.length-1;
        
        
        
        while(i < arr.length-2){
            
            j=i+1;
            k=arr.length-1;
            
            while(j< k){
                
                sum=arr[i]+arr[j]+arr[k];
                
                
                if(sum < target){
                    count+=(k-j);
                    j++;
                }else{
                    k--;
                }
                
            }
            
            i++;
            
        }
        
        
        return count;
        
    }
}
