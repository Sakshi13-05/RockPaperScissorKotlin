package com.example.rockpaperscissior

fun main(){
    var computerChoice=""
    var playerChoice=""

    println("Rock, paper or scissor ? enter your choice!")
    playerChoice=readln()

    val randNumber=(1..3).random()

    when(randNumber){
        1->{
            computerChoice="Rock"
        }
        2->{
            computerChoice="Paper"
        }
        3->{
            computerChoice="Scissors"
        }
    }
    println(computerChoice)

    val winner= when {
        playerChoice==computerChoice->"tie"
        playerChoice=="Rock" && computerChoice=="Scissors"->"Player"
        playerChoice=="Paper" && computerChoice=="Rock"->"Player"
        playerChoice=="Scissors" && computerChoice=="Paper"->"Player"
        else -> "Computer"
    }

    if(winner=="tie"){
        println("It's a tie")
    }else if(winner=="Player"){
        println("Player Won")
    }else{
        println("Computer Won")
    }

}