class binary{

    public boolean BinaryS(int target){

        int[] array={2,6,8,9,7,10};
        boolean rev=true,isHere=false;int size=0,n=0;
        while (rev){
            if(array.length%2==0){
                size=array.length/2;
            }else{
                size=array.length/2;
                
            }
            while (n<size){
                    if(target==array[n]){
                        rev=false;
                        isHere=true;
                    }
               
                    n++;
                if(n>=size){
                n=size;
                size=array.length;
            }
            }
            





        }

        return  isHere;
    }


    public static void main(String [] args){
        binary bin = new binary();
        System.out.println(bin.BinaryS(7));

    }




}