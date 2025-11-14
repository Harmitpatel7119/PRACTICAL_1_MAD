package PRACTICAL_1

fun main(){
    print("Enter the Number: ");
    val num = readln().toInt();
    if((num %2 )==0){
        println("$num is even");
    }else{
        println("$num is odd");
    }
}