package br.com.heiderlopes.devfest.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import br.com.heiderlopes.devfest.data.devFestTalks
import br.com.heiderlopes.devfest.model.Talk
import br.com.heiderlopes.devfest.navigation.navtype.TalkNavType
import br.com.heiderlopes.devfest.ui.screens.about.AboutScreen
import br.com.heiderlopes.devfest.ui.screens.home.HomeScreen
import br.com.heiderlopes.devfest.ui.screens.login.LoginScreen
import br.com.heiderlopes.devfest.ui.screens.signin.SignInScreen
import br.com.heiderlopes.devfest.ui.screens.splash.SplashScreen
import br.com.heiderlopes.devfest.ui.screens.talk.TalkDetailScreen
import kotlin.reflect.typeOf

@Composable
fun AppNavigation() {
    val navController =
        rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(LoginRoute)
                    {
                        popUpTo(SplashRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {},
                onSignInClick = {}
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = { email ->
                },
                onSignInClick = { email ->

                }
            )
        }

        composable<AboutRoute> {
            AboutScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<SignInRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<SignInRoute>()
            SignInScreen(
                email = args.email,
                onCreateAccountClick = { email ->
                    navController.navigate(HomeRoute(email
                    = email)) {
                        popUpTo(LoginRoute) {
                            inclusive = true
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<HomeRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<HomeRoute>()
            HomeScreen(email = args.email,
                onAboutClick = {
                    navController.navigate(AboutRoute)},
                onTalkClick = { speaker ->
                    /*navController.navigate(
                    TalkDetailRoute(talk = speaker)
                    )*/
                },
                onLogoutClick = {
                    navController.navigate(LoginRoute) {
                        popUpTo<HomeRoute> {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = { email ->
                    navController.navigate(HomeRoute(email =
                        email)) {
                        popUpTo(LoginRoute) {
                            inclusive = true
                        }
                    }
                },
                onSignInClick = { email ->
                    navController.navigate(
                        SignInRoute(email = email)
                    )
                }
            )
        }

        composable<TalkDetailRoute>(
            typeMap = mapOf(
                typeOf<Talk>() to TalkNavType
            )
        ) { backStackEntry ->
            val args =
                backStackEntry.toRoute<TalkDetailRoute>()
            TalkDetailScreen(
                talk = args.talk,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }


    }
}
