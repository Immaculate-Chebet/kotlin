fun main(){
    //for loop
    //it is used to execute a block of code/statement a number of times until a condition is met
    for (number in 1 .. 20){
        println("the count is ; $number")
    }
    println("===============")

    //creae a for loop that is able to print from 50 to 65
    for (num in 50 .. 65){
        println("the count is; $num")
    }

    println("=============")

    for(x in 20 .. 40 step 2){
        println(x)
    }
    println("============")

    for(x in 20..40){
        if(x%2 !=0){
            println(x)
        }
    }
    println("================")

    for(a in 1..5){
        val prod = a * 5
        println("5 * $a = $prod")
    }
}