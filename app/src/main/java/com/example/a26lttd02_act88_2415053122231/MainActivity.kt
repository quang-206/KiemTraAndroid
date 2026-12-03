package com.example.a26lttd02_act88_2415053122231

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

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
    }
    private fun chonVatTu(maVatTu: String) {
        val v = dsVatTu.find {it.maVatTu_2231 == maVatTu} ?: return
        maDangChon = v.maVatTu_2231
        txtDangChon.text =
            "${v.maVatTu_2231} - ${v.tenVatTu_2231} - ton dau ${v.tonDau_2231}"
        AlertDialog.Builder(this)
            .setTitle(v.maVatTu_2231)
            .setMessage(
                "Ma: ${v.maVatTu_2231}" +
                "Ten: ${v.tenVatTu_2231}" +
                "Viet tat: ${v.tenVietTat_2231}" +
                "Ton dau: ${v.tonDau_2231} +" +
                "Nhom: ${v.nhomTon_2231}"
            ).setPositiveButton("Dong", null)
            .show()
    }
}