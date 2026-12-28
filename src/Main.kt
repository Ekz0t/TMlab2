import java.util.Scanner

open class Person(age: Int, FIO: String, number: String) {
    private var age: Int = age
    var FIO: String = FIO
    var number: String = number
    fun getAge(): Int {
        return age
    }
}

class Student(age: Int, FIO: String, number: String, var course: Int, var faculty: String, private var date: Int) :
    Person(age, FIO, number) {
    fun getDate(): Int {
        return date
    }
}

fun main() {
    val students = arrayOf(
        Student(19, "Абрамов Алексей Сергеевич", "79872436587", 4, "ИТ", 2024),
        Student(17, "Каскадерь Даниил Юрьевич", "71237658732", 2, "Экономика", 2025),
        Student(16, "Шкабаров Данила Андреевич", "79128766324", 1, "ИТ", 2026)
    )

    println("а) ФИО и возраст:")
    for (student in students) {
        println("ФИО: " + student.FIO + ", возраст: " + student.getAge())
    }

    println("Введите факультет: ")
    val enterfac = readln()
    println("б) Студенты факультета $enterfac:")

    students.forEach {
        if (it.faculty.equals(enterfac, ignoreCase = true)) {
            println("ФИО ${it.FIO}, курс ${it.course}")
        }
    }

    println("Введите год: ")
    val enteryear = readln().toInt()
    println("в) Поступили после $enteryear года:")
    var check : Boolean = false

    students.forEach {
        if (it.getDate() > enteryear) {
            println("ФИО ${it.FIO}, год поступления ${it.getDate()}")
            check = true
        }
    }

    if (!check) {
        println("Нет таких студентов")
    }
}