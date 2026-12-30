class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> s = new HashSet<>();
        List<String> set = new ArrayList<>();
        for(String i : arr){
            if(s.contains(i)){
                set.remove(i);
            }else{
                s.add(i);
                set.add(i);
            }
        }
        if(k>set.size()){
            return "";
        }
        return set.get(k-1);
    }
}