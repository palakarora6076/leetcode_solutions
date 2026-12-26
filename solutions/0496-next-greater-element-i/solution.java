class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result=new int[nums1.length];
        HashMap<Integer,Integer> hmap=new HashMap<>();
        for (int i=0;i<nums1.length;i++){
            hmap.put(nums1[i],i);
        }
        Stack<Integer> st=new Stack<>();
        for (int i=nums2.length-1;i>=0;i--){
            while (!st.empty() && nums2[st.peek()]<=nums2[i]){
                st.pop();
            }
            if (hmap.containsKey(nums2[i])){
                if (st.empty()){
                    result[hmap.get(nums2[i])]=-1;
                }else{
                    result[hmap.get(nums2[i])]=nums2[st.peek()];
                }
            }
            st.push(i);
        }
        return result;
    }
}
