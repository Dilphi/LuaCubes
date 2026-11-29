package com.example.luacubes

const val N = 5 // размер поля N x N x N, координаты 0..N-1

typealias Cell = Triple<Int, Int, Int>

class Level(val title: String, val task: String, val starter: String, val target: (Int, Int, Int) -> Boolean) {
    val cells: Set<Cell> by lazy { allCells().filter { (x, y, z) -> target(x, y, z) }.toSet() }
}

fun allCells() = (0 until N).flatMap { x -> (0 until N).flatMap { y -> (0 until N).map { z -> Cell(x, y, z) } } }

val levels = listOf(
    Level("1. Пол", "Заполни нижний слой (y = 0).",
        "function voxel(x, y, z)\n  return false\nend") { _, y, _ -> y == 0 },
    Level("2. Колонна", "Построй колонну в центре (x=2, z=2).",
        "function voxel(x, y, z)\n  return false\nend") { x, _, z -> x == 2 && z == 2 },
    Level("3. Шахматка", "Шахматный узор на полу. Подсказка: оператор % (остаток).",
        "function voxel(x, y, z)\n  return false\nend") { x, y, z -> y == 0 && (x + z) % 2 == 0 },
    Level("4. Пирамида", "Ступенчатая пирамида. Подсказка: math.abs, math.max.",
        "function voxel(x, y, z)\n  return false\nend") { x, y, z -> y < 3 - maxOf(Math.abs(x - 2), Math.abs(z - 2)) },
)