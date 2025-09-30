import java.util.Scanner
import kotlin.math.abs

class phanso(var tuso: Int = 0, var mauso: Int = 1) {

    fun nhap(sc: Scanner) {
        do {
            print("tử số: ")
            tuso = sc.nextInt()
            print("mẫu số: ")
            mauso = sc.nextInt()
        } while (mauso == 0)
    }

    fun hienthi() = println("$tuso/$mauso")

    private fun ucln(a: Int, b: Int): Int =
        if (b == 0) abs(a) else ucln(b, a % b)

    fun rutgon() {
        val g = ucln(tuso, mauso)
        tuso /= g; mauso /= g
        if (mauso < 0) { tuso = -tuso; mauso = -mauso }
    }

    fun cong(ps: phanso): phanso {
        val t = tuso * ps.mauso + ps.tuso * mauso
        val m = mauso * ps.mauso
        return phanso(t, m).apply { rutgon() }
    }

    fun sosanh(ps: phanso): Int =
        (tuso * ps.mauso).compareTo(ps.tuso * mauso)
}

fun main() {
    val sc = Scanner(System.`in`)
    print("nhập số lượng phân số: ")
    val n = sc.nextInt()

    val ds = Array(n) { phanso() }
    for (i in ds.indices) {
        println("phân số ${i + 1}:")
        ds[i].nhap(sc)
    }

    println("\ndanh sách đã nhập:")
    ds.forEach { it.hienthi() }

    println("\ndanh sách sau khi rút gọn:")
    ds.forEach { it.rutgon(); it.hienthi() }

    val tong = ds.reduce { acc, ps -> acc.cong(ps) }
    print("\ntổng các phân số: "); tong.hienthi()

    val max = ds.maxWith { a, b -> a.sosanh(b) }
    print("\nphân số lớn nhất: "); max?.hienthi()

    ds.sortWith { a, b -> b.sosanh(a) }
    println("\ndanh sách giảm dần:")
    ds.forEach { it.hienthi() }
}
