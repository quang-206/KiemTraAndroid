package com.example.a26lttd02_act88_2415053122231

data class VatTu (
    val maVatTu_2231: String,
    val tenVatTu_2231: String,
    val tonDau_2231: Int?,
    val tenVietTat_2231: String,
    val nhomTon_2231: String
)

fun String.chuanHoaTen_2231(): String = trim()
fun  String.vietTatTen_2231(): String {
    val sach = trim()
    if (sach.isEmpty()) return ""
    return sach.split(Regex("\\s+"))
        .filter {it.isNotEmpty()}
        .joinToString ("") {it.first().uppercase()}

}
object QuyTacVatTu_2231 {
    fun taoMaVatTu_2231(soThuTu: Int): String ="VT$soThuTu"

    fun phanLoai_2231(soLuong: Int?): String = when (soLuong){
        in 1..3 -> "Ton it"
        in 4..6 -> "Ton vua"
        in 7..9 -> "Ton nhieu"
        else -> "Khong hop le"
    }
}