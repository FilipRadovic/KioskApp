package com.frcoding.kioskapp.data.remote

import com.apollographql.apollo.ApolloClient

object ApolloProvider {
    val client: ApolloClient = ApolloClient.Builder()
        .serverUrl("https://api-qa.tabski.com/graphql")
        .addHttpHeader("x-app", "kiosk")
        .addHttpHeader("Content-Type", "application/json")
        .addHttpHeader("Accept", "application/json")
        .build()
}