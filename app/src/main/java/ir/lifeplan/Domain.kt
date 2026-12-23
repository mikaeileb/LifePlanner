package ir.lifeplan
fun completionPercent(done: Int, total: Int): Int =
    if (total <= 0) 0 else ((done.coerceAtLeast(0).toFloat() / total) * 100).toInt().coerceIn(0, 100)
