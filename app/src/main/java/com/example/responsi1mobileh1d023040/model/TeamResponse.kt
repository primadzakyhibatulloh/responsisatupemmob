package com.example.responsi1mobileh1d023040.model

data class TeamResponse(
    val area: Area?,
    val id: Int,
    val name: String,
    val shortName: String?,
    val tla: String?,
    val crest: String?,
    val address: String?,
    val website: String?,
    val founded: Int?,
    val clubColors: String?,
    val venue: String?,
    val coach: Coach?,
    val squad: List<Squad>,
    val staff: List<Squad>?
)