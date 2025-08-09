import java.util.*;
import java.util.stream.Collectors;

public class Main2 {
    public static void main(String[] args) {
//        int[] nums = new int[]{1,2,3,4};
//        List<Integer> list = Arrays.stream(nums).boxed().toList();
//        Set<Integer> mySet = new HashSet<>(list);
//        System.out.println(mySet.size());
        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,1},3));
        System.out.println(containsNearbyDuplicate(new int[]{1,0,1,1},1));
        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,1,2,3},2));
        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,4,5,6,7,8,9,9},3));
        System.out.println(containsNearbyDuplicate(new int[]{1,2,2,3},3));




    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>(k);
        int left=0;
        for (int right = 1; right < nums.length; right++) {
            if (!set.add(nums[right])) {
                return true;
            }
            set.add(nums[left]);
            if (set.size() > k) {
                set.remove(nums[left]);
                left++;
            }
        }
        return false;
    }
}
