package com.example.a2409020092

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val recyclerTokoh =
            findViewById<RecyclerView>(R.id.recyclerTokoh)

        val daftarTokoh = listOf(

            Tokoh(
                "Buya Hamka",
                "Ulama, sastrawan, dan jurnalis Indonesia. Ia dikenal melalui karya Tafsir Al-Azhar dan pernah menjadi Ketua Umum MUI pertama.",
                R.drawable.buya_hamka,
            ),

            Tokoh(
                "Tuanku Imam Bonjol",
                "Ulama dan pemimpin Perang Padri yang memimpin perlawanan terhadap Belanda di Sumatra Barat.",
                R.drawable.tuanku_imam_bonjol
            ),

            Tokoh(
                "Tuanku Tambusai",
                "Ulama dan pejuang asal Rokan Hulu, Riau, yang memimpin perlawanan terhadap Belanda dalam Perang Padri.",
                R.drawable.tuanku_tambusai
            ),

            Tokoh(
                "Cut Nyak Dien",
                "Pahlawan perempuan dari Aceh yang memimpin perjuangan rakyat Aceh melawan Belanda.",
                R.drawable.cut_nyak_dien
            ),

            Tokoh(
                "Pangeran Diponegoro",
                "Pangeran dari Yogyakarta yang memimpin Perang Jawa melawan Belanda pada tahun 1825–1830.",
                R.drawable.pangeran_diponegoro
            ),

            Tokoh(
                "Jenderal Sudirman",
                "Panglima Besar TNI yang memimpin perjuangan mempertahankan kemerdekaan Indonesia melalui perang gerilya.",
                R.drawable.sudirman
            ),

            Tokoh(
                "Jenderal Ahmad Yani",
                "Perwira TNI Angkatan Darat yang pernah menjabat sebagai Kepala Staf Angkatan Darat dan dikenal sebagai Pahlawan Revolusi.",
                R.drawable.ahmad_yani
            )
        )

        recyclerTokoh.layoutManager =
            LinearLayoutManager(this)

        recyclerTokoh.adapter =
            TokohAdapter(daftarTokoh)
    }
}
