public class Day8 {
    public static void main(String[] args) {
        int[] nums={2,4,6,2,7};
        System.out.println(nums.length);
        System.out.println(nums[0]);
        // Binary search
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==7){
                System.out.println("found");
                break;
            }
            else if(nums[mid]<7){
                low=mid+1;
            }
            else high=mid-1;
        }
        // two pointers
        int t1=0;
        int t2=nums.length-1;
        while(t1<=t2){
            System.out.println(nums[t1]+ ":" +nums[t2]);
            t1++;
            t2--;
        }
        int[] a={10,20, 30};
        int[] b={25, 35, 55};

        
    }
    
}
