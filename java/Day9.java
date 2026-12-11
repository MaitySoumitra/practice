public class Day9 {
    public static void main(String[] args) {
        String name="cat";
        String herName="chat";

        System.out.println(name.isEmpty());
        System.out.println(name.charAt(1));
        System.out.println(name.length());
        for(int i=0;i<name.length();i++){
            System.out.println(name.charAt(i));
        }
        int i=0;
        int j=0;
        while(i<name.length()&& j<herName.length()){
            if(name.charAt(i)==herName.charAt(j)){
                System.out.println("Match: "+name.charAt(i));
                i++;
            }
            j++;
        }
        int[] arr={2,3,5,4,7,9};
        int max=arr[0];
        for(int n=0; n<arr.length; n++){
            if(arr[n]>max){
                max=arr[n];
            }
        }
        System.out.println("Max two values: "+max);

        int a=0;
        int b=0;
        boolean replacementUsed=false;
        while(a<name.length() && b<herName.length()){
            if(name.charAt(a)==herName.charAt(b)){
                a++;
                b++;
            }else{
                if(!replacementUsed){
                    replacementUsed=true;
                    a++;
                    b++;
                }
                else{
                    b++;
                }
            }
          
        }
          System.out.println(a==name.length());
    }
    
}
