import java.time.DayOfWeek

fun main() {
    //Standard library functions - Already exists

    var number = Math.sqrt(169.0)
    println(number)

    var num = Math.max(23, 56)
    println(num)

    Day()
    student("John",7)
    student("Mark", 18)

}



    //User-Defined Functions
fun Day(){
    println("Today is Wednesday")

}

fun student(name:String, age: Int){
    println("$name is $age years old")


}