package com.example.a26lttd02_act88_2415053122231

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenVatTu: EditText
    private lateinit var edtTonDau: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvVatTu: RecyclerView

    private val dsVatTu = mutableListOf<VatTu>()
    private lateinit var adapter: VatTuAdapter
    private var demMa = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenVatTu = findViewById(R.id.edtTenVatTu)
        edtTonDau = findViewById(R.id.edtTonDau)
        btnThem= findViewById(R.id.btnThem)
        txtDangChon= findViewById(R.id.txtDangChon)
        rvVatTu= findViewById(R.id.rvVatTu)

        adapter = VatTuAdapter(dsVatTu) {ma ->
            chonVatTu(ma)
        }
        rvVatTu.layoutManager = LinearLayoutManager(this)
        rvVatTu.adapter = adapter
        btnThem.setOnClickListener { themVatTu_2231() }
    }
    private fun chonVatTu(maVatTu: String) {
        val v = dsVatTu.find {it.maVatTu_2231 == maVatTu} ?: return
        maDangChon = v.maVatTu_2231
        txtDangChon.text =
            "${v.maVatTu_2231} - ${v.tenVatTu_2231} - ton dau ${v.tonDau_2231}"
        AlertDialog.Builder(this)
            .setTitle(v.maVatTu_2231)
            .setMessage(
                "Ma: ${v.maVatTu_2231}\n" +
                "Ten: ${v.tenVatTu_2231}\n" +
                "Viet tat: ${v.tenVietTat_2231}\n" +
                "Ton dau: ${v.tonDau_2231}\n" +
                "Nhom: ${v.nhomTon_2231}"
            ).setPositiveButton("Dong", null)
            .show()
    }
    fun themVatTu_2231(){
        val ten = edtTenVatTu.text.toString().chuanHoaTen_2231()
        val ton = edtTonDau.text.toString().trim().toIntOrNull()
        demMa ++
        val item = VatTu(
            maVatTu_2231 = QuyTacVatTu_2231.taoMaVatTu_2231(demMa),
            tenVatTu_2231 = ten,
            tonDau_2231 = ton,
            tenVietTat_2231 = ten.vietTatTen_2231(),
            nhomTon_2231 = QuyTacVatTu_2231.phanLoai_2231(ton)

        )
        if (ten.length !in 2..40){
            edtTenVatTu.error = "Ten tu 2-40 ki tu"
            return
        }
        if (ton == null || ton !in 1..9) {
            edtTonDau.error = "Ton dau tu 1-9"
            return
        }
        edtTenVatTu.error = null
        edtTonDau.error = null
        dsVatTu.add(item)
        adapter.notifyDataSetChanged()
        edtTenVatTu.text.clear()
        edtTonDau.text.clear()
    }

}