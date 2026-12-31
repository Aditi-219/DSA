public class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res=new ArrayList<>();
        int cnt1=0;
        int cnt2=0;
        int num1=0;
        int num2=0;
        for(int num:nums){
            if(cnt1==0 && num2!=num){
                num1=num;
                cnt1=1;
            }
            else if(num==num1) cnt1++;
            else if(cnt2==0) {
                num2=num;
                cnt2=1;
            }
            else if(num==num2) cnt2++;
            else{
                cnt1--;
                cnt2--;
            }
            System.out.println(num1);
            System.out.println(cnt1);
            System.out.println(num2);
            System.out.println(cnt2);
            System.out.println("-------------");
        }
        cnt1=0;
        cnt2=0;
        for(int num:nums)if(num==num1) cnt1++;
        for(int num:nums)if(num==num2) cnt2++;
        if(cnt1>nums.length/3) res.add(num1);
        if(cnt2>nums.length/3 && num1!=num2) res.add(num2);
        return res;
    }
}