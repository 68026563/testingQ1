public class bmi {
    public static void main(String[] args) {
       int weight = 10000;
       int high = 300;

       int bmi = ( weight/(high)^2) ;
    

       if (bmi < 18.5) {
        System.out.println("underweight");
       }
       else if (bmi >=18.5 ) {
        System.out.println("normal");
       }
       else if (bmi >=23.0) {
        System.out.println("overweight");
       }
       else {
        System.out.println("obese");
       }

       

    }
}
   
