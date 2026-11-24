import java.util.Arrays;

public class RemoveElement {

    public static int removeElement(int[] nums, int val) {
        int insertPos=0;

        for(int i=0;i<nums.length;i++){
         if(nums[i]!=val){
          nums[insertPos]=nums[i];
          insertPos++;
         }
        }
        return insertPos;
    }

    public static void main(String[] args) {
        int[] a = {3, 2, 2, 3};
        int k1 = removeElement(a, 3);
        System.out.println(k1 + " " + Arrays.toString(a)); // 2, първите 2 са [2, 2]

        int[] b = {0, 1, 2, 2, 3, 0, 4, 2};
        int k2 = removeElement(b, 2);
        System.out.println(k2 + " " + Arrays.toString(b)); // 5, първите 5 са 0, 1, 3, 0, 4 в някакъв ред

        int[] c = {1};
        int k3 = removeElement(c, 1);
        System.out.println(k3); // 0
    }
}