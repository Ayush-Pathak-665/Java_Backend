public class Conditional {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        if(x>y || x<20){
            System.out.println(x);
        }
        else if(x>y && y<20){
            System.out.println(y);
        }


        //Ternary operator 
        int result = (x%2==0)?x:y;
        System.out.println(result);


        int day = 5;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("ENter correct input");
                break;
        }
    }
}
