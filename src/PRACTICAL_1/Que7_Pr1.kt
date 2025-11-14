package PRACTICAL_1

fun factorial(n: Int):Int{
    return if(n ==0 || n==1){
        1
    }else{
        n*factorial(n-1);
    }
}
tailrec fun factorialTailrec(n:Int,accumulator: Int=1):Int{
    return if (n==0 || n==1){
        accumulator
    }else{
        factorialTailrec(n-1,n*accumulator);
    }
}
fun main(){
    print("Enter the number to find factorial: ");
    val num = readln().toInt();
    println("Factorial of ${num}: ${factorial(num)}")
    println("By TailRec keyword,Factorial of ${num} : ${factorialTailrec(num)}")
}