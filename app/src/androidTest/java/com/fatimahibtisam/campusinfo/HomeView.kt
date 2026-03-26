package com.fatimahibtisam.campusinfo

import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    val announcements = listOf(
        Announcement(1, "Libur Lebaran", "22 Maret", "Info", "Kampus libur"),
        Announcement(2, "Seminar AI", "20 Maret", "Event", "Seminar AI nasional"),
        Announcement(3, "Beasiswa", "18 Maret", "Info", "Beasiswa dibuka"),
        Announcement(4, "Kompetisi Programming", "15 Maret", "Event", "Ikuti lomba coding"),
        Announcement(5, "Update Jadwal", "10 Maret", "Akademik", "Jadwal terbaru")
    )
}