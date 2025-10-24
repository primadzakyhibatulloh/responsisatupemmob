package com.example.responsi1mobileh1d023040.api

import com.example.responsi1mobileh1d023040.model.TeamResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface FootballApiService {

    @GET("v4/teams/{teamId}")
    suspend fun getTeamData(
        @Header("X-Auth-Token") apiKey: String,
        @Path("teamId") teamId: Int
    ): Response<TeamResponse>
}