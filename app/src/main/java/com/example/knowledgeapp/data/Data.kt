package com.example.knowledgeapp.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.knowledgeapp.R

data class CardItem(
    @StringRes val dayNo: Int,
    @StringRes val title: Int,
    @DrawableRes val image: Int,
    @StringRes val description: Int
)


    val discoveries = listOf(
        CardItem(R.string.day1 , R.string.title1, R.drawable.gravity, R.string.description1),
        CardItem(R.string.day2 , R.string.title2, R.drawable.helio, R.string.description2),
        CardItem(R.string.day3 , R.string.title3, R.drawable.laws_of_motion, R.string.description3),
        CardItem(R.string.day4 , R.string.title4, R.drawable.oppenheimer, R.string.description4),
        CardItem(R.string.day5 , R.string.title5, R.drawable.alt_current, R.string.description5),
        CardItem(R.string.day6 , R.string.title6, R.drawable.germ_theory, R.string.description6),
        CardItem(R.string.day7 , R.string.title7, R.drawable.evolution, R.string.description7),
        CardItem(R.string.day8 , R.string.title8, R.drawable.relativity, R.string.description8),
        CardItem(R.string.day9 , R.string.title9, R.drawable.atomic_particle, R.string.description9),
        CardItem(R.string.day10 , R.string.title10, R.drawable.dna, R.string.description10),
        CardItem(R.string.day11 , R.string.title11, R.drawable.periodic_table, R.string.description11),
        CardItem(R.string.day12 , R.string.title12, R.drawable.penicilin, R.string.description12),
        CardItem(R.string.day13 , R.string.title13, R.drawable.vaccine, R.string.description13),
        CardItem(R.string.day14 , R.string.title14, R.drawable.electromagnetism, R.string.description14),
        CardItem(R.string.day15 , R.string.title15, R.drawable.atoms, R.string.description15),
        CardItem(R.string.day16 , R.string.title16, R.drawable.quantum, R.string.description16),
        CardItem(R.string.day17 , R.string.title17, R.drawable.insulin, R.string.description17),
        CardItem(R.string.day18 , R.string.title18, R.drawable.transmission, R.string.description18),
        CardItem(R.string.day19 , R.string.title19, R.drawable.telephone, R.string.description19),
        CardItem(R.string.day20 , R.string.title20, R.drawable.internet, R.string.description20),
        CardItem(R.string.day21 , R.string.title21, R.drawable.istockphoto_2206472967_1024x1024, R.string.description21),

    )
