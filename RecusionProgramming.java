public class RecusionProgramming{

//Fibonacci numbers using recusion
public static  int fibonacci(int n, int a, int b){

    if(n > 0){
        
        System.out.println(a + " ");
        fibonacci(n-1, b, a + b);
    }
    return n;
}

public static void main(String args []){

    fibonacci(6,0,1);
}

}
