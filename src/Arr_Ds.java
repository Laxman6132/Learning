public class Arr_Ds {
    public int Sum_All(int[] arr){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
    public int Max_Num(int[] arr){
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public int Min_Num(int[] arr){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public int Average_Num(int[] arr){
        int avg = Sum_All(arr)/arr.length;
        return avg;
    }
    public boolean find(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return true;
            }
        }
        return false;
    }
    public int find_Ind(int[] arr,int target){
        int a=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                 a = i;
                 break;
            }
        }
        return a;
    }
    public void reverse(int[] arr){
        int first=0;
        int last=arr.length-1;
        int temp=0;
        for(int i=0;i<arr.length/2;i++){
            temp=arr[last];
            arr[last]=arr[first];
            arr[first]=temp;
            last--;
            first++;
        }
    }
    public int[] copy_arr(int[] arr){
        int[] copy = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            copy[i]=arr[i];
        }
        return copy;
    }
    public int[] count_sign(int[] arr){
        int positive = 0;
        int negative = 0;
        int zero = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zero++;
            } else if (arr[i]>0) {
                positive++;
            } else {
                negative++;
            }
        }
        int[] arr2 ={negative,zero,positive};
        return arr2;
    }
    public int second_max(int[] arr){
        int max=Integer.MIN_VALUE;
        int max2=max;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max2 = max;
                max = arr[i];
                continue;
            }
            if(arr[i]>max2){
                max2 = arr[i];
            }
        }
        return max2;
    }
    public void duplicate(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[j]=0;
                }
            }
        }
    }

}
