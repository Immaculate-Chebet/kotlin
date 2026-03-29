//when statement
//the when statement in kotlin in like a switch case in other languages .it checks a value against multiple conditions and evalutes the matching block
fun main(){
    val marks = 7

    when(marks){
        in 1..30 ->println("You failed")
        in 31..50 ->println("You are average")
        in 51..70 ->println("You are above average")
        in 71..100 ->println("You passed")
        else ->println("Invalid score...")

    }
}