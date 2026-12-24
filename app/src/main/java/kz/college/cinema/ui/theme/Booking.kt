package kz.college.cinema

fun selectSeat(seats: MutableMap<Int, Boolean>, number: Int): String {
    if (number !in seats) return "Мұндай орын жоқ"
    seats[number] = true // орынды белгілеу
    return "Орын брондалды"
}