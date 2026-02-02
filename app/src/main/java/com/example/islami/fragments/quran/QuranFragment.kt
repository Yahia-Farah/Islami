package com.example.islami.fragments.quran

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.R
import com.example.islami.SuraDetailsActivity
import com.example.islami.fragments.hadeeth.HadeethFragment

class QuranFragment : Fragment() {
    lateinit var recyclerView: RecyclerView
    val suras = arrayListOf(
        SuraDM("الفاتحه",     "Al-Fatiha",      1,  7),
        SuraDM("البقرة",      "Al-Baqarah",     2,  286),
        SuraDM("آل عمران",    "Aal-E-Imran",    3,  200),
        SuraDM("النساء",      "An-Nisa'",       4,  176),
        SuraDM("المائدة",     "Al-Ma'idah",     5,  120),
        SuraDM("الأنعام",     "Al-An'am",       6,  165),
        SuraDM("الأعراف",     "Al-A'raf",       7,  206),
        SuraDM("الأنفال",     "Al-Anfal",       8,  75),
        SuraDM("التوبة",      "At-Tawbah",      9,  129),
        SuraDM("يونس",        "Yunus",          10, 109),
        SuraDM("هود",         "Hud",            11, 123),
        SuraDM("يوسف",        "Yusuf",          12, 111),
        SuraDM("الرعد",       "Ar-Ra'd",        13, 43),
        SuraDM("إبراهيم",     "Ibrahim",        14, 52),
        SuraDM("الحجر",       "Al-Hijr",        15, 99),
        SuraDM("النحل",       "An-Nahl",        16, 128),
        SuraDM("الإسراء",     "Al-Isra",        17, 111),
        SuraDM("الكهف",       "Al-Kahf",        18, 110),
        SuraDM("مريم",        "Maryam",         19, 98),
        SuraDM("طه",          "Ta-Ha",          20, 135),
        SuraDM("الأنبياء",    "Al-Anbiya",      21, 112),
        SuraDM("الحج",        "Al-Hajj",        22, 78),
        SuraDM("المؤمنون",    "Al-Mu'minun",    23, 118),
        SuraDM("النّور",      "An-Nur",         24, 64),
        SuraDM("الفرقان",     "Al-Furqan",      25, 77),
        SuraDM("الشعراء",     "Ash-Shu'ara",    26, 227),
        SuraDM("النّمل",      "An-Naml",        27, 93),
        SuraDM("القصص",       "Al-Qasas",       28, 88),
        SuraDM("العنكبوت",    "Al-Ankabut",     29, 69),
        SuraDM("الرّوم",      "Ar-Rum",         30, 60),
        SuraDM("لقمان",       "Luqman",         31, 34),
        SuraDM("السجدة",      "As-Sajda",       32, 30),
        SuraDM("الأحزاب",     "Al-Ahzab",       33, 73),
        SuraDM("سبأ",         "Saba",           34, 54),
        SuraDM("فاطر",        "Fatir",          35, 45),
        SuraDM("يس",          "Ya-Sin",         36, 83),
        SuraDM("الصافات",     "As-Saffat",      37, 182),
        SuraDM("ص",           "Sad",            38, 88),
        SuraDM("الزمر",       "Az-Zumar",       39, 75),
        SuraDM("غافر",        "Ghafir",         40, 85),
        SuraDM("فصّلت",       "Fussilat",       41, 54),
        SuraDM("الشورى",      "Ash-Shura",      42, 53),
        SuraDM("الزخرف",      "Az-Zukhruf",     43, 89),
        SuraDM("الدّخان",     "Ad-Dukhan",      44, 59),
        SuraDM("الجاثية",     "Al-Jathiya",     45, 37),
        SuraDM("الأحقاف",     "Al-Ahqaf",       46, 35),
        SuraDM("محمد",        "Muhammad",       47, 38),
        SuraDM("الفتح",       "Al-Fath",        48, 29),
        SuraDM("الحجرات",     "Al-Hujurat",     49, 18),
        SuraDM("ق",           "Qaf",            50, 45),
        SuraDM("الذاريات",    "Adh-Dhariyat",   51, 60),
        SuraDM("الطور",       "At-Tur",         52, 49),
        SuraDM("النجم",       "An-Najm",        53, 62),
        SuraDM("القمر",       "Al-Qamar",       54, 55),
        SuraDM("الرحمن",      "Ar-Rahman",      55, 78),
        SuraDM("الواقعة",     "Al-Waqi'a",      56, 96),
        SuraDM("الحديد",      "Al-Hadid",       57, 29),
        SuraDM("المجادلة",    "Al-Mujadila",    58, 22),
        SuraDM("الحشر",       "Al-Hashr",       59, 24),
        SuraDM("الممتحنة",    "Al-Mumtahina",   60, 13),
        SuraDM("الصف",        "As-Saff",        61, 14),
        SuraDM("الجمعة",      "Al-Jumu'a",      62, 11),
        SuraDM("المنافقون",   "Al-Munafiqun",   63, 11),
        SuraDM("التغابن",     "At-Taghabun",    64, 18),
        SuraDM("الطلاق",      "At-Talaq",       65, 12),
        SuraDM("التحريم",     "At-Tahrim",      66, 12),
        SuraDM("الملك",       "Al-Mulk",        67, 30),
        SuraDM("القلم",       "Al-Qalam",       68, 52),
        SuraDM("الحاقة",      "Al-Haqqah",      69, 52),
        SuraDM("المعارج",     "Al-Ma'arij",     70, 44),
        SuraDM("نوح",         "Nuh",            71, 28),
        SuraDM("الجن",        "Al-Jinn",        72, 28),
        SuraDM("المزّمّل",    "Al-Muzzammil",   73, 20),
        SuraDM("المدّثر",     "Al-Muddathir",   74, 56),
        SuraDM("القيامة",     "Al-Qiyamah",     75, 40),
        SuraDM("الإنسان",     "Al-Insan",       76, 31),
        SuraDM("المرسلات",    "Al-Mursalat",    77, 50),
        SuraDM("النبأ",       "An-Naba'",       78, 40),
        SuraDM("النازعات",    "An-Nazi'at",     79, 46),
        SuraDM("عبس",         "Abasa",          80, 42),
        SuraDM("التكوير",     "At-Takwir",      81, 29),
        SuraDM("الإنفطار",    "Al-Infitar",     82, 19),
        SuraDM("المطفّفين",   "Al-Mutaffifin",  83, 36),
        SuraDM("الإنشقاق",    "Al-Inshiqaq",    84, 25),
        SuraDM("البروج",      "Al-Buruj",       85, 22),
        SuraDM("الطارق",      "At-Tariq",       86, 17),
        SuraDM("الأعلى",      "Al-A'la",        87, 19),
        SuraDM("الغاشية",     "Al-Ghashiyah",   88, 26),
        SuraDM("الفجر",       "Al-Fajr",        89, 30),
        SuraDM("البلد",       "Al-Balad",       90, 20),
        SuraDM("الشمس",       "Ash-Shams",      91, 15),
        SuraDM("الليل",       "Al-Lail",        92, 21),
        SuraDM("الضحى",       "Ad-Duha",        93, 11),
        SuraDM("الشرح",       "Ash-Sharh",      94, 8),
        SuraDM("التين",       "At-Tin",         95, 8),
        SuraDM("العلق",       "Al-Alaq",        96, 19),
        SuraDM("القدر",       "Al-Qadr",        97, 5),
        SuraDM("البينة",      "Al-Bayyina",     98, 8),
        SuraDM("الزلزلة",     "Az-Zalzalah",    99, 8),
        SuraDM("العاديات",    "Al-Adiyat",      100,11),
        SuraDM("القارعة",     "Al-Qari'a",      101,11),
        SuraDM("التكاثر",     "At-Takathur",    102,8),
        SuraDM("العصر",       "Al-Asr",         103,3),
        SuraDM("الهمزة",      "Al-Humazah",     104,9),
        SuraDM("الفيل",       "Al-Fil",         105,5),
        SuraDM("قريش",        "Quraysh",        106,4),
        SuraDM("الماعون",     "Al-Ma'un",       107,7),
        SuraDM("الكوثر",      "Al-Kawthar",     108,3),
        SuraDM("الكافرون",    "Al-Kafirun",     109,6),
        SuraDM("النصر",       "An-Nasr",        110,3),
        SuraDM("المسد",       "Al-Masad",       111,5),
        SuraDM("الإخلاص",     "Al-Ikhlas",      112,4),
        SuraDM("الفلق",       "Al-Falaq",       113,5),
        SuraDM("الناس",       "An-Nas",         114,6)
    )
    companion object{
        val SURA="sura"
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_quran, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.sora_recycler)
        recyclerView.adapter = SuraNamesAdapter(suras){
            val intent = Intent(activity, SuraDetailsActivity::class.java)
            intent.putExtra(SURA,it)
            startActivity(intent)
        }

        recyclerView.layoutManager
    }

}