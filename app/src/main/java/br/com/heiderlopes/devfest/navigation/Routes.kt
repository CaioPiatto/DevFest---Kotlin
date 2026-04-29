package br.com.heiderlopes.devfest.navigation

import br.com.heiderlopes.devfest.model.Talk
import kotlinx.serialization.Serializable


@Serializable
object SplashRoute

@Serializable
object LoginRoute

@Serializable
object AboutRoute

@Serializable
data class SignInRoute (
    val email: String
)

@Serializable
data class HomeRoute (
    val email: String
)

@Serializable
data class TalkDetailRoute(
    val talk: Talk
)