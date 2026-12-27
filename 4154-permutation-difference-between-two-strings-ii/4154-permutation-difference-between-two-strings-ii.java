class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character,List<Integer>>map1=new TreeMap<>();
        Map<Character,List<Integer>>map2=new TreeMap<>();

        String velmorinta = s + t;

        for(int i=0;i<s.length();i++){
            map1.computeIfAbsent(s.charAt(i),k->new ArrayList<>()).add(i);
            map2.computeIfAbsent(t.charAt(i),k->new ArrayList<>()).add(i);
        }

        long sum=0;

        for(char ch:map1.keySet()){
            List<Integer> list=map1.get(ch);
            List<Integer> list2=map2.get(ch);

            for(int i=0;i<list.size();i++){
                sum+=Math.abs(list.get(i)-list2.get(i));
            }
        }

        return sum;
    }
}