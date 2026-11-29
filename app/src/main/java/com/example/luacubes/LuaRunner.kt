package com.example.luacubes

import org.luaj.vm2.LuaValue
import org.luaj.vm2.lib.jse.JsePlatform

/** Запускает Lua-код игрока; возвращает множество поставленных блоков или бросает исключение с ошибкой. */
fun runLua(code: String): Set<Cell> {
    val g = JsePlatform.standardGlobals()
    g.load(code, "player").call()
    val f = g.get("voxel")
    if (!f.isfunction()) error("Не найдена функция voxel(x, y, z)")
    val out = mutableSetOf<Cell>()
    for ((x, y, z) in allCells()) {
        val r = f.call(LuaValue.valueOf(x), LuaValue.valueOf(y), LuaValue.valueOf(z))
        if (r.toboolean()) out += Cell(x, y, z)
    }
    return out
}