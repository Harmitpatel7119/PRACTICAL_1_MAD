package PRACTICAL_1

fun arithmeticOperation(num1: Long, num2: Long, num3: Long, operation: String):Any{
    return when(operation.lowercase()){
        "addition" -> num1 + num2 + num3
        "subtraction" -> num1-num2 - num3
        "multiplication" -> num1*num2*num3
        "division" ->if (num1 !== 0L){
            num2/num1
        }else{
            println("Error: Division by zero");
        }
        else -> "Error: Invalid Operation"
    }
}

fun main(){
    println("Addition: "+arithmeticOperation(111,2222, num3 = -222, operation = "addition"));
    println("Subtraction: "+arithmeticOperation(111,2222, num3 = -222, operation = "subtraction"));
    println("Multiplication: "+arithmeticOperation(111,2222, num3 = -222, operation = "multiplication"));
    println("Division: " +arithmeticOperation(num1 = 111, num2 = 2222, num3 = -222, operation = "division"));
}