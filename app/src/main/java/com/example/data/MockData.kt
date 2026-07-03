package com.example.data

import com.example.model.Exam
import com.example.model.Portion
import com.example.model.UpdateNotice

object MockData {
    val portionsTerm1 = listOf(
        // Unit Test
        Portion(id = "t1_m_ut", termName = "1st Terminal", subject = "Mathematics", chapters = listOf("Number Systems", "Polynomials"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_s_ut", termName = "1st Terminal", subject = "Science", chapters = listOf("Matter in Our Surroundings"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_e_ut", termName = "1st Terminal", subject = "English", chapters = listOf("The Fun They Had"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_h_ut", termName = "1st Terminal", subject = "Hindi", chapters = listOf("दो बैलों की कथा"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_b_ut", termName = "1st Terminal", subject = "Biology", chapters = listOf("Tissues"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_p_ut", termName = "1st Terminal", subject = "Physics", chapters = listOf("Force and Laws of Motion"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_c_ut", termName = "1st Terminal", subject = "Chemistry", chapters = listOf("Is Matter Around Us Pure?"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        Portion(id = "t1_sst_ut", termName = "1st Terminal", subject = "SST", chapters = listOf("The French Revolution"), lastUpdated = "10 May", progress = 1.0f, category = "Unit Test"),
        // Exam
        Portion(id = "t1_m_ex", termName = "1st Terminal", subject = "Mathematics", chapters = listOf("Number Systems", "Polynomials", "Coordinate Geometry", "Linear Equations"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_s_ex", termName = "1st Terminal", subject = "Science", chapters = listOf("Matter in Our Surroundings", "The Fundamental Unit of Life", "Motion"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_e_ex", termName = "1st Terminal", subject = "English", chapters = listOf("The Fun They Had", "The Sound of Music", "The Road Not Taken"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_h_ex", termName = "1st Terminal", subject = "Hindi", chapters = listOf("दो बैलों की कथा", "ल्हासा की ओर", "साखियाँ एवं सबद"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_b_ex", termName = "1st Terminal", subject = "Biology", chapters = listOf("Tissues", "Improvement in Food Resources"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_p_ex", termName = "1st Terminal", subject = "Physics", chapters = listOf("Force and Laws of Motion", "Gravitation (Part 1)"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_c_ex", termName = "1st Terminal", subject = "Chemistry", chapters = listOf("Is Matter Around Us Pure?"), lastUpdated = "10 May", progress = 0.5f, category = "Exam"),
        Portion(id = "t1_sst_ex", termName = "1st Terminal", subject = "SST", chapters = listOf("The French Revolution", "India - Size and Location", "What is Democracy?"), lastUpdated = "10 May", progress = 0.5f, category = "Exam")
    )

    val portionsTerm2 = listOf(
        // Unit Test
        Portion(id = "t2_m_ut", termName = "2nd Terminal", subject = "Mathematics", chapters = listOf("Lines and Angles"), lastUpdated = "12 Oct", progress = 0.1f, category = "Unit Test"),
        Portion(id = "t2_s_ut", termName = "2nd Terminal", subject = "Science", chapters = listOf("Diversity in Living Organisms"), lastUpdated = "12 Oct", progress = 0.1f, category = "Unit Test"),
        // Exam
        Portion(id = "t2_m_ex", termName = "2nd Terminal", subject = "Mathematics", chapters = listOf("Lines and Angles", "Triangles", "Quadrilaterals"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_s_ex", termName = "2nd Terminal", subject = "Science", chapters = listOf("Diversity in Living Organisms", "Work and Energy"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_e_ex", termName = "2nd Terminal", subject = "English", chapters = listOf("A Truly Beautiful Mind", "The Snake and the Mirror"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_h_ex", termName = "2nd Terminal", subject = "Hindi", chapters = listOf("उपभोक्तावाद की संस्कृति", "साँवले सपनों की याद"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_b_ex", termName = "2nd Terminal", subject = "Biology", chapters = listOf("Why do we fall ill?"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_p_ex", termName = "2nd Terminal", subject = "Physics", chapters = listOf("Floatation", "Work and Energy"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_c_ex", termName = "2nd Terminal", subject = "Chemistry", chapters = listOf("Atoms and Molecules"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_sst_ex", termName = "2nd Terminal", subject = "SST", chapters = listOf("Socialism in Europe", "Physical Features of India", "Constitutional Design"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_eg_ex", termName = "2nd Terminal", subject = "English Grammar", chapters = listOf("Reported Speech", "Determiners"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam"),
        Portion(id = "t2_hg_ex", termName = "2nd Terminal", subject = "Hindi Grammar", chapters = listOf("वाक्य भेद", "अलंकार"), lastUpdated = "12 Oct", progress = 0.1f, category = "Exam")
    )

    val portionsTerm3 = listOf(
        // Unit Test
        Portion(id = "t3_m_ut", termName = "3rd Terminal", subject = "Mathematics", chapters = listOf("Circles"), lastUpdated = "-", progress = 0.0f, category = "Unit Test"),
        Portion(id = "t3_s_ut", termName = "3rd Terminal", subject = "Science", chapters = listOf("Structure of the Atom"), lastUpdated = "-", progress = 0.0f, category = "Unit Test"),
        // Exam
        Portion(id = "t3_m_ex", termName = "3rd Terminal", subject = "Mathematics", chapters = listOf("Circles", "Surface Areas and Volumes", "Statistics"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_s_ex", termName = "3rd Terminal", subject = "Science", chapters = listOf("Structure of the Atom", "Sound"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_e_ex", termName = "3rd Terminal", subject = "English", chapters = listOf("My Childhood", "Reach for the Top"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_h_ex", termName = "3rd Terminal", subject = "Hindi", chapters = listOf("नाना साहब की पुत्री मैना", "प्रेमचंद के फटे जूते"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_b_ex", termName = "3rd Terminal", subject = "Biology", chapters = listOf("Natural Resources"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_p_ex", termName = "3rd Terminal", subject = "Physics", chapters = listOf("Sound"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_c_ex", termName = "3rd Terminal", subject = "Chemistry", chapters = listOf("Structure of the Atom"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_sst_ex", termName = "3rd Terminal", subject = "SST", chapters = listOf("Nazism and the Rise of Hitler", "Drainage", "Electoral Politics"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_eg_ex", termName = "3rd Terminal", subject = "English Grammar", chapters = listOf("Active and Passive Voice", "Prepositions"), lastUpdated = "-", progress = 0.0f, category = "Exam"),
        Portion(id = "t3_hg_ex", termName = "3rd Terminal", subject = "Hindi Grammar", chapters = listOf("पत्र लेखन", "निबंध लेखन"), lastUpdated = "-", progress = 0.0f, category = "Exam")
    )

    val exams = listOf(
        Exam(
            id = "e1",
            title = "Class 9 - Term 1 Exam",
            date = "31 Jul 2026",
            time = "09:00 AM - 12:00 PM",
            subject = "English",
            duration = "3 Hours",
            room = "Room 101",
            instructions = listOf("Bring Hall Ticket", "Blue/Black Pen Only", "Reach 30 mins before")
        ),
        Exam(
            id = "e2",
            title = "Class 9 - Term 1 Exam",
            date = "02 Aug 2026",
            time = "09:00 AM - 12:00 PM",
            subject = "Mathematics",
            duration = "3 Hours",
            room = "Room 102",
            instructions = listOf("Bring Geometry Box", "Reach 30 mins before")
        )
    )

    val updates = listOf(
        UpdateNotice(
            id = "u1",
            title = "Physics Unit Test",
            subtitle = "Will be held on 20 May 2024",
            date = "Today",
            time = "08:00 AM",
            isNew = true,
            isImportant = true
        ),
        UpdateNotice(
            id = "u2",
            title = "Mathematics Portion Updated",
            subtitle = "Chapter 5 & 6 added",
            date = "Yesterday",
            time = "14:30 PM",
            isNew = false,
            isImportant = false
        )
    )
}
