package com.example.islami

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.islami.fragments.quran.QuranFragment
import com.example.islami.fragments.quran.SuraDM

class SuraDetailsActivity : AppCompatActivity() {
    lateinit var suraNameAr: TextView
    lateinit var suraNameEn: TextView
    lateinit var suraContent: TextView
    lateinit var backArrow: ImageView
    lateinit var sura: SuraDM
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sura_details)

        sura=(if (Build.VERSION.SDK_INT<33){
                intent.getSerializableExtra(QuranFragment.SURA)as SuraDM
            }
            else{
                intent.getSerializableExtra(QuranFragment.SURA, SuraDM::class.java)
            })!!
        initViews()
        initListeners()
        readSuraFile()
    }

    private fun readSuraFile() {
        var allLines: String=""
        val fileName="Suras/${sura.suraNumber}.txt"
        val file=assets.open(fileName)
        val lines=file.reader().readLines()
        for (i in lines.indices){
            if (lines[i].isEmpty()){
                return
            }
            suraContent.append("${lines[i]}(${i+1})")

        }
        file.close()
    }

    private fun initViews() {
        suraNameAr=findViewById(R.id.sura_nameAr_details)
        suraNameEn=findViewById(R.id.sura_nameEn_details)
        suraContent=findViewById(R.id.sura_content)
        backArrow=findViewById(R.id.back_arrow)
        suraNameEn.text=sura.suraNameEn
        suraNameAr.text=sura.suraNameAr
    }
    private fun initListeners(){
        backArrow.setOnClickListener {
            finish()
        }
    }

}