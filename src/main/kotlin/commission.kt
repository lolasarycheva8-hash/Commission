fun main() {
    val amount = 1000.0

    val commission = maxOf(amount * 0.0075, 35.0)

    println("Сумма перевода: $amount руб.")
    println("Комиссия: $commission руб.")
}