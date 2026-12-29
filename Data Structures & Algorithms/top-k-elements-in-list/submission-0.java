class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a,b) -> b.getValue() - a.getValue());
        System.out.println(list);
        int count=0;
        for(Map.Entry<Integer, Integer> entry : list){
            // System.out.println(entry.getKey() + "_"+ count+"_"+k);
            // Arrays.stream(result).forEach(System.out::println);
            if(count >= k) return result;
            result[count]=entry.getKey();
            count++;
        }
        return result;
    }
}
