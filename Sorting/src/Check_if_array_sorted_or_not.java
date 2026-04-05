public class Check_if_array_sorted_or_not{
    static boolean Sort(int[] arr) {
        arr = new int[]{6,8,4,9,12};
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]>arr[i+1]) {
                return false;
            }
        }
        return true;
/*
    ❌ If loop runs till i < arr.length
        i = 4
        arr[i+1] = arr[5] ❌ (does not exist → error)


*/
    }






}
