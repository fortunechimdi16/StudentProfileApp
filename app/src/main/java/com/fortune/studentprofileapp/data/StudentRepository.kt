package com.fortune.studentprofileapp.data

import com.fortune.studentprofileapp.R

object StudentRepository {
    val studentList = listOf(
        Student(
            id = 1,
            name = "Tarun Raput",
            major = "Data Science",
            bio = "Tarun is from India, passionate about machine learning and data visualization. Loves cricket.",
            imageRes = R.drawable.tarun_rajput
        ),
        Student(
            id = 2,
            name = "Vivek Pal",
            major = "Cybersecurity",
            bio = "Vivek is a cybersecurity student from India. Enjoys CTFs and digital forensics.",
            imageRes = R.drawable.vivek_pal
        ),
        Student(
            id = 3,
            name = "Ekennia Fortune",
            major = "Computer Science",
            bio = "Fortune from Nigeria focuses on AI, mobile/web apps, and community innovation.",
            imageRes = R.drawable.fortune_ekennia
        ),
        Student(
            id = 4,
            name = "Jameel Bangura",
            major = "Information Technology",
            bio = "Jameel Sierra Leonian American- He is into networks and systems administration and also passionate about poetry and skin care! He is my Oremi.",
            imageRes = R.drawable.jameel_bangura
        ),
        Student(
            id = 5,
            name = "Christine Nill",
            major = "English Language",
            bio = "Christine loves literature and creative writing. Wants to become an author/editor.",
            imageRes = R.drawable.christine_nill
        ),
        Student(
            id = 6,
            name = "Eke Sandra",
            major = "Philosophy",
            bio = "Sandra enjoys logic and ethics, aiming for academia or public service.",
            imageRes = R.drawable.sandra_eke
        ),
        Student(
            id = 7,
            name = "Ebiringa Jane",
            major = "Public Health",
            bio = "Jane is passionate about community health and wellness outreach.",
            imageRes = R.drawable.ebiringa_jane
        )
    )
}
