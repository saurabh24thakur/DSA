package leetcode_problems.array;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] arr={1,8,6,2,5,4,8,3,7};
        System.out.println(mostwater(arr));

    }

    public static int mostwater(int[] arr){
        int j=arr.length-1;
        int i=0;
        int area=0;
        while(i<=j){
            int h=Math.min(arr[i], arr[j]);
            int w=i-j;
            area=Math.max(area,h*w);
            if(arr[i]<arr[j]){
                i++;
            }else{
                j++;
            }


        }

        return area;
    }



}
