class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        Arrays.sort(arr);
        ArrayList<Integer>ans=new ArrayList<>();
        ans.add(arr[0]);
        ans.add(arr[arr.length-1]);
        return ans;
    }
}
