fun main() {
    var firstname = "Mary"
    var lastname = "Njoki"
    var school = "eMobilis"

    println(firstname[0])
    println(firstname.uppercase())
    println(lastname.lowercase())
    println(firstname + lastname) //String Concatenation
    println(firstname + " " + lastname)
    //String Interpolation
    println("My fullname is $firstname $lastname. I study at $school.")
}