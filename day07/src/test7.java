public class test7 {
    public static void main(String[] args){
        int [] arr = {8,3,4,6};
        //求反转之前的值
        for (int i = 0,j=arr.length-1; i<j; i++,j--) {
           int temp = arr[i];
           arr[i] = arr[j];
           arr[j] = temp;
        }
        //%10之前的值
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>=5 && arr[i]<=9){
                arr[i] = arr[i];
        }else if (arr[i]>=0 && arr[i]<=4){
                arr[i] = arr[i]+10;
            }
        }//求减5之前的值
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i]-5;
        }
        //输出结果
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }


    }
}
