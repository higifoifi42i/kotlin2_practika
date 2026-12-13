fun main() {
    // примеры проверки
    val samples = listOf(0, 30, 60, 61, 120, 300, 660, 1260, 1500,
        3_600, 7_200, 86_400, 172_800, 259_200, 300_000)
    for (s in samples) println("$s сек -> ${agoToText(s)}")
}

fun agoToText(seconds: Int): String {
    val phrase = when {
        seconds in 0..60 -> "только что"
        seconds in 61..60 * 60 -> minutesToText(seconds)
        seconds in 60 * 60 + 1..24 * 60 * 60 -> hoursToText(seconds)
        seconds in 24 * 60 * 60 + 1..2 * 24 * 60 * 60 -> "вчера"
        seconds in 2 * 24 * 60 * 60 + 1..3 * 24 * 60 * 60 -> "позавчера"
        else -> "давно"
    }
    return "был(а) $phrase"
}

private fun minutesToText(seconds: Int): String {
    val minutes = seconds / 60
    return "$minutes ${minutesWord(minutes)} назад"
}

private fun hoursToText(seconds: Int): String {
    val hours = seconds / 3_600
    return "$hours ${hoursWord(hours)} назад"
}

// 1 минута, 2 минуты, 5 минут, 11 минут, 21 минуту, 25 минут
private fun minutesWord(n: Int): String {
    val lastDigit = n % 10
    val lastTwo = n % 100
    return when {
        lastTwo in 11..14 -> "минут"
        lastDigit == 1 -> "минуту"
        lastDigit in 2..4 -> "минуты"
        else -> "минут"
    }
}

// 1 час, 2 часа, 5 часов, 11 часов, 21 час, 25 часов
private fun hoursWord(n: Int): String {
    val lastDigit = n % 10
    val lastTwo = n % 100
    return when {
        lastTwo in 11..14 -> "часов"
        lastDigit == 1 -> "час"
        lastDigit in 2..4 -> "часа"
        else -> "часов"
    }
}