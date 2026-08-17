class binary{

    public boolean BinaryS(int[] array,int target,int n){

        int low =1,high=n;
       
        while (low<=high){
            int mid=(low+high)/2;
            if(target==array[mid]){
                return true;
            }else if(target<array[mid]){
                high=mid-1;                
            }else{
                low=mid+1;
            }
        } 

        return  false;
    }


    public static void main(String [] args){
        binary bin = new binary();
        int[] array={2,3,8,9,7,10};
        int aim=7,sizes =array.length;
        
        System.out.println(bin.BinaryS(array,aim,sizes));

    }




}