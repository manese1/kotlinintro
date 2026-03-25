fun main() {
    //Standard Library Functions/In-Built Functions
    var result = Math.min(34, 89)
    println(result)

    add()
    student("Mary", 56)
}

//User-Defined Functions
fun add() {
    println(45 + 20)
}
fun student(name:String, age:Int) {
    println("My name is $name. I am $age years old")
}