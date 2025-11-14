package PRACTICAL_1

fun main(){
    val intValue:Int = 22;
    println("Integer Value : $intValue");
    val floatValuefromInt:Float=intValue.toFloat();
    println("Double Value(From Int): $floatValuefromInt");
    val stringValue:String="10";
    val Intvalue1fromString:Int=stringValue.toInt();
    println("Integer Value1 (From String): $Intvalue1fromString");
    val Intvalue2fromString:Int=stringValue.toInt();
    println("Integer Value2 (From String): $Intvalue2fromString");
    val DoubleValuefromString:Double="11.12".toDouble();
    println("Double Value (From String): $DoubleValuefromString");
}