package kz.college.cinema

fun selectSeat(seats: MutableMap<Int, Boolean>, number: Int): String {
    if (number !in seats) return "Мұндай орын жоқ"
<<<<<<<
    if (seats[number] == true) return "Бұл орын брондалған"
    seats[number] = true // орынды белгілеу
>>>>>>> bugfix/double-booking
    return "Орын брондалды"
}