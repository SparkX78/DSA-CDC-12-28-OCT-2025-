public class DSA_62 {
    public static int min_Distance(int[] stalls, int cows){
        int n = stalls.length;
        int low = 1;
        int high = stalls[n-1] - stalls[0];
        int ans = 0;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(canPlaceCows(stalls, cows, mid)){
                ans = mid;
                low = mid+1;
                
                
            }
            else{
                high = mid -1;
            }
        }
        return ans;
    }
    private static boolean canPlaceCows(int[] stalls, int cows, int k){
        int last_Pos = stalls[0];
        int count = 1 ;
        for(int i = 0; i < stalls.length; i++){
            if(stalls[i] - last_Pos >= k){
                count++;
                last_Pos = stalls[i];

            }
            else{
                if(count == cows){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        int[] stalls = {1, 2, 4, 8, 9};
        int cows = 3;
        System.out.println("THE MINIMUM DISTANCE TO PLACE "+cows +" COWS " + " ARE "+ min_Distance(stalls, cows));
    }
}
