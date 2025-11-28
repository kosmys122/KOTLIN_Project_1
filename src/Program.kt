import kotlin.random.Random

fun main() {
    println("=== ROCK PAPER SCISSORS ===")

    var playerScore = 0
    var computerScore = 0

    while (true) {
        println("\nChoose: 1-Rock, 2-Paper, 3-Scissors")
        print("Your choice (1-3): ")

        val playerChoice = readLine()?.toIntOrNull()
        if (playerChoice == null || playerChoice !in 1..3) {
            println("Invalid input! Please enter 1, 2 or 3")
            continue
        }

        val computerChoice = Random.nextInt(1, 4)

        println("You: ${getChoiceName(playerChoice)}")
        println("Computer: ${getChoiceName(computerChoice)}")

        val result = checkWinner(playerChoice, computerChoice)

        when (result) {
            "win" -> {
                println("You win!")
                playerScore++
            }
            "lose" -> {
                println("You lose!")
                computerScore++
            }
            else -> println("Tie!")
        }

        println("Score: You $playerScore - $computerScore Computer")

        print("\nPlay again? (y/n): ")
        val answer = readLine()?.lowercase()
        if (answer != "y" && answer != "yes") {
            break
        }
    }

    println("\nFinal score: $playerScore - $computerScore")
    when {
        playerScore > computerScore -> println("You won the game!")
        computerScore > playerScore -> println("Computer won the game!")
        else -> println("It's a tie!")
    }
}

fun getChoiceName(choice: Int): String {
    return when (choice) {
        1 -> "Rock"
        2 -> "Paper"
        3 -> "Scissors"
        else -> "Unknown"
    }
}

fun checkWinner(player: Int, computer: Int): String {
    return when {
        player == computer -> "tie"
        (player == 1 && computer == 3) ||
                (player == 2 && computer == 1) ||
                (player == 3 && computer == 2) -> "win"
        else -> "lose"
    }
}