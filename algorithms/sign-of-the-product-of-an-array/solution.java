class Solution {
    public int arraySign(int[] nums) {

        // int prod=1;
        // for(int num:nums){
        //     prod*=num;
        // }
        // return signFunct(prod);

        int negCount=0;
        for(int num:nums){
            if(num==0){
                return 0;
            }
            if(num<0){
                negCount++;
            }
        }

        return (negCount%2==0)?1:-1;

    
   
        // int negCount=0;
        // for(int num:nums){
        //     if(num==0){
        //         return 0;
        //     }
        //     if(num<0){
        //         negCount++;
        //     }

            
        // }
        // return (negCount%2==0)?1:-1;

        
    }

    // public static int signFunct(int product){
    //     if(product==0){
    //         return 0;
    //     }

    //     return (product>0)?1:-1;
    // }
}