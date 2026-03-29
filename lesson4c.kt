fun main(){
    //functions with parameters
    //paremeters are inputs that get passed as arguements when invoking a function
    //for paremeters you must specify their data types
    fun greeting(name:String){
        println("hello $name , hope you ha a good day")
    }
    greeting("james")

    println("=============================")

    fun bmi(weight:Double,height:Double){
        val ans=weight/(height*height)
        println("the bmi of the person is " + ans)
    }
    bmi(69.4,1.732)
}