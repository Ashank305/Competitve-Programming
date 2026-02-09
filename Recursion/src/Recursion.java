public class Recursion {
    public static void main(String args[]){
//        print1(4);
        print1ToN(4,1);

    }


    // Printing 1, n times
    static void print1(int n){
        if(n == 0){
            return;
        }
        System.out.println(1);
        print1(n - 1); // recursive call
//        System.out.println(1);   will work similar to print statement if placed here
    }

//    static void print1ToN(int n){
//        if(n == 0){
//            return;
//        }
//        print1ToN(n - 1); // recursive call
//        System.out.println(n);
//    }

    static void print1ToN(int n, int i){
        if(i > n){
            return;
        }
        System.out.println(i);
        print1ToN(n,++i); // recursive call

    }
    


    /* Recursion - function calling itself until base condition is met
    void func(){
        // base condition
        if(condition){
            return;
        }
        func(); // recursive call
    }
     */
}
