package com.example.laba1_zhukov

class PolynomialTask {

    fun generatePolynomial(degree: Int): List<Int> {
        val deg = if (degree < 0) 0 else degree
        val size = deg + 1
        val coeffs = MutableList(size) { 0 }
        val rnd = java.util.Random()

        for (i in 0 until size) {
            coeffs[i] = rnd.nextInt(11) - 5
        }
        if (coeffs[size - 1] == 0) coeffs[size - 1] = 1
        return coeffs
    }

    fun sumPolynomials(a: List<Int>, b: List<Int>): List<Int> {
        val maxSize = if (a.size > b.size) a.size else b.size
        val res = MutableList(maxSize) { 0 }

        for (i in 0 until a.size) res[i] += a[i]
        for (i in 0 until b.size) res[i] += b[i]

        return res
    }

    fun formatPolynomial(coeffs: List<Int>): String {
        val n = coeffs.size
        val sb = StringBuilder()
        var first = true

        for (i in n - 1 downTo 0) {
            val c = coeffs[i]
            if (c == 0) continue

            if (!first) {
                if (c > 0) sb.append(" + ") else sb.append(" - ")
            } else {
                if (c < 0) sb.append("-")
            }

            val absC = if (c < 0) -c else c

            when (i) {
                0 -> sb.append(absC)
                1 -> {
                    if (absC == 1) sb.append("x") else sb.append("${absC}x")
                }
                else -> {
                    if (absC == 1) sb.append("x^$i") else sb.append("${absC}x^$i")
                }
            }
            first = false
        }

        if (sb.isEmpty()) return "0"
        return sb.toString()
    }
}