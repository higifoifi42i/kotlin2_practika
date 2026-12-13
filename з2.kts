enum class CardType { MASTERCARD, MAESTRO, VISA, MIR, VK_PAY }

fun main() {
    println(calculateCommission(CardType.VISA, 0.0, 10_000.0))   // 75.0
    println(calculateCommission(CardType.VISA, 0.0, 1_000.0))    // 35.0 (минимум)
    println(calculateCommission(CardType.VK_PAY, 0.0, 5_000.0))  // 0.0
    println(calculateCommission(CardType.MASTERCARD, 0.0, 500.0))// 23.0 (0.6% + 20)
    println(calculateCommission(CardType.MASTERCARD, 0.0, 1_000.0)) // 0.0 (в рамках акции)
}

fun calculateCommission(
    cardType: CardType = CardType.VK_PAY,
    previousMonthAmount: Double = 0.0,
    amount: Double
): Double {
    return when (cardType) {
        CardType.VK_PAY -> 0.0

        CardType.VISA, CardType.MIR -> {
            val raw = amount * 0.0075
            if (raw < 35.0) 35.0 else raw
        }

        CardType.MASTERCARD, CardType.MAESTRO -> {
            val monthTotal = previousMonthAmount + amount
            val inPromo = amount in 300.0..75_000.0 && monthTotal <= 75_000.0
            if (inPromo) 0.0 else amount * 0.006 + 20.0
        }
    }
}