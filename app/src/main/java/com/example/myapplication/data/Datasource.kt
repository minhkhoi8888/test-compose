package com.example.myapplication.data

import com.example.myapplication.R
import com.example.myapplication.model.Affirmation
import com.example.myapplication.model.Course
import com.example.myapplication.model.Doge

class Datasource {
    fun loadAffirmations(): List<Affirmation> {
        return listOf<Affirmation>(
            Affirmation(R.string.affirmation1, R.drawable.image1),
            Affirmation(R.string.affirmation2, R.drawable.image2),
            Affirmation(R.string.affirmation3, R.drawable.image3),
            Affirmation(R.string.affirmation4, R.drawable.image4),
            Affirmation(R.string.affirmation5, R.drawable.image5),
            Affirmation(R.string.affirmation6, R.drawable.image6),
            Affirmation(R.string.affirmation7, R.drawable.image7),
            Affirmation(R.string.affirmation8, R.drawable.image8),
            Affirmation(R.string.affirmation9, R.drawable.image9),
            Affirmation(R.string.affirmation10, R.drawable.image10)
        )
    }

    fun loadCourses(): List<Course> {
        return listOf<Course>(
            Course(R.string.architecture, 58, R.drawable.architecture),
            Course(R.string.automotive, 30, R.drawable.automotive),
            Course(R.string.biology, 90, R.drawable.biology),
            Course(R.string.crafts, 121, R.drawable.crafts),
            Course(R.string.business, 78, R.drawable.business),
            Course(R.string.culinary, 118, R.drawable.culinary),
            Course(R.string.design, 423, R.drawable.design),
            Course(R.string.ecology, 28, R.drawable.ecology),
            Course(R.string.engineering, 67, R.drawable.engineering),
            Course(R.string.fashion, 92, R.drawable.fashion),
            Course(R.string.finance, 100, R.drawable.finance),
            Course(R.string.film, 165, R.drawable.film),
            Course(R.string.gaming, 37, R.drawable.gaming),
            Course(R.string.geology, 290, R.drawable.geology),
            Course(R.string.drawing, 326, R.drawable.drawing),
            Course(R.string.history, 189, R.drawable.history),
            Course(R.string.journalism, 96, R.drawable.journalism),
            Course(R.string.law, 58, R.drawable.law),
            Course(R.string.lifestyle, 305, R.drawable.lifestyle),
            Course(R.string.music, 212, R.drawable.music),
            Course(R.string.painting, 172, R.drawable.painting),
            Course(R.string.photography, 321, R.drawable.photography),
            Course(R.string.physics, 41, R.drawable.physics),
            Course(R.string.tech, 118, R.drawable.tech),
        )
    }

    fun loadDogs(): List<Doge> {
        return listOf<Doge>(
            Doge(R.drawable.koda, R.string.dog_name_1, 2, R.string.dog_description_1),
            Doge(R.drawable.lola, R.string.dog_name_2, 16, R.string.dog_description_2),
            Doge(R.drawable.frankie, R.string.dog_name_3, 2, R.string.dog_description_3),
            Doge(R.drawable.nox, R.string.dog_name_4, 8, R.string.dog_description_4),
            Doge(R.drawable.faye, R.string.dog_name_5, 8, R.string.dog_description_5),
            Doge(R.drawable.bella, R.string.dog_name_6, 14, R.string.dog_description_6),
            Doge(R.drawable.moana, R.string.dog_name_7, 2, R.string.dog_description_7),
            Doge(R.drawable.tzeitel, R.string.dog_name_8, 7, R.string.dog_description_8),
            Doge(R.drawable.leroy, R.string.dog_name_9, 4, R.string.dog_description_9)
        )
    }
}