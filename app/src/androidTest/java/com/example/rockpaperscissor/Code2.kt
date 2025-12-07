package com.example.rockpaperscissor

fun main(){
    var count=1
    var point1=0
    var point2=0
    do {


        println("Menu card: 1.Rock 2.Paper 3.Scissor")

        println("Player 1 enter your choice")
        var play1 = readln().toInt()
        if(play1>=4 ){
            println("Invalid choice by Player 1!!")
            point1--
            break
        }

        println("Player 2 enter your choice")
        var play2 = readln().toInt()
        if(play2>=4){
            println("Invalid choice by Player 2!!!")
            point1--
            break
        }


        if (play1 == play2 && play1<4 ||play2<4) {
            println("game tie")
        } else if (play1 == 1) {
            if (play2 == 2) {
                println("Player 2 won")
                point2++
            } else if (play2 == 3) {
                println("Player 1 Won")
                point1++
            }
        } else if (play1 == 2) {
            if (play2 == 1) {
                println("Player 1 Won")
                point1++
            } else if (play2 == 3) {
                println("Player 2 won")
                point2++
            }
        } else if (play1 == 3) {
            if (play2 == 1) {
                println("Player 2 Won")
                point2++
            } else if (play2 == 2) {
                println("Player 1 won")
                point1++
            }
        }else{

        }

        count++
    }while (count<=5)

    if(point1>point2){
        println("Congralutaion Player 1!!!")
    }else if (point1<point2){
        println("Congralutaion Player 2!!!")
    }else if(point1==point2){
        println("is a tie")
    }




}