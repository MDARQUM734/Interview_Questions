class Solution {
    public int nextGreaterElement(int n) {
        String s = String.valueOf(n);
        char arr[] = s.toCharArray();
        int i = arr.length-2;
        while(i >= 0 && arr[i] >= arr[i+1]){
            i--;
        }
        if(i < 0) return -1;
        int j = arr.length-1;
        while(arr[j] <= arr[i]){
            j--;
        }
        char ch = arr[i];
        arr[i] = arr[j];
        arr[j] = ch;

        int left = i+1;
        int right = arr.length-1;
        while(left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        long ans = Long.parseLong(new String(arr));
        if(ans > Integer.MAX_VALUE) return -1;
        return (int)ans;
    }
}