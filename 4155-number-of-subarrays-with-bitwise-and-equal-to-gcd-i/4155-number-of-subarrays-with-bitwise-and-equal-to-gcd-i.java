class Solution {
    public long countSubarrays(int[] nums) {
        long ans=0;
        List<long[]> prev = new ArrayList<>();
        for(int num:nums){
            List<long[]> curr = new ArrayList<>();
            curr.add(new long[]{num,num,1});
            for(long[] p : prev){
                long and = p[0]&num;
                long gcd = gcd(p[1],num);

                if(!curr.isEmpty() && curr.get(curr.size() -1)[0] == and && curr.get(curr.size()-1)[1]==gcd){
                    curr.get(curr.size()-1)[2]+=p[2];
                }
                else curr.add(new long[]{and,gcd,p[2]});
            }
            for(long[] p:curr){
                if(p[0]==p[1]) ans+=p[2];
            }
            prev=curr;
        }
        return ans;
    }

    private long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}