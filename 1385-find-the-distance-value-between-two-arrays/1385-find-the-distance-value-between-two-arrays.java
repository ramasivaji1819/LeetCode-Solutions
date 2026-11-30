class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int n =arr1.length;
        int m = arr2.length;
        int re = 0;
        for(int i=0;i<n;i++) {
        	int count  = 0;
        	for(int j = 0;j<m;j++) {
        		int di = arr1[i] - arr2[j];
        		if(Math.abs(di) > d) {
        			count++;
        			if(count == m) {
        				re++;
        			}
        		}
        	}
        	
        }
        return re;
    }
}