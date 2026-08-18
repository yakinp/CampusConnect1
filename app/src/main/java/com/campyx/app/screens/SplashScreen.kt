package com.campyx.app.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay


@Composable
fun SplashScreen() {

    // =========================================================
    // START
    // =========================================================

    var started by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {

        delay(100)

        started = true

    }


    // =========================================================
    // ENTRANCE ANIMATION
    // =========================================================

    val alpha by animateFloatAsState(

        targetValue =
            if (started) 1f else 0f,

        animationSpec =
            tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),

        label = "alpha"

    )


    val scale by animateFloatAsState(

        targetValue =
            if (started) 1f else 0.92f,

        animationSpec =
            tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),

        label = "scale"

    )


    val logoOffset by animateFloatAsState(

        targetValue =
            if (started) 0f else 35f,

        animationSpec =
            tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),

        label = "logoOffset"

    )


    // =========================================================
    // INFINITE ANIMATION
    // =========================================================

    val transition =
        rememberInfiniteTransition(
            label = "infinite"
        )


    // =========================================================
    // VERY SUBTLE LOGO FLOAT
    // =========================================================

    val floating by transition.animateFloat(

        initialValue = -2.5f,

        targetValue = 2.5f,

        animationSpec =
            infiniteRepeatable(

                animation =
                    tween(
                        durationMillis = 2200,
                        easing =
                            FastOutSlowInEasing
                    ),

                repeatMode =
                    RepeatMode.Reverse

            ),

        label = "floating"

    )


    // =========================================================
    // SUBTLE GLOW
    // =========================================================

    val glow by transition.animateFloat(

        initialValue = 0.75f,

        targetValue = 1f,

        animationSpec =
            infiniteRepeatable(

                animation =
                    tween(
                        durationMillis = 1600
                    ),

                repeatMode =
                    RepeatMode.Reverse

            ),

        label = "glow"

    )


    // =========================================================
    // LOADING DOTS
    // =========================================================

    val dot1 by transition.animateFloat(

        initialValue = 0.25f,

        targetValue = 1f,

        animationSpec =
            infiniteRepeatable(

                animation =
                    tween(600),

                repeatMode =
                    RepeatMode.Reverse

            ),

        label = "dot1"

    )


    val dot2 by transition.animateFloat(

        initialValue = 0.25f,

        targetValue = 1f,

        animationSpec =
            infiniteRepeatable(

                animation =
                    tween(
                        durationMillis = 600,
                        delayMillis = 160
                    ),

                repeatMode =
                    RepeatMode.Reverse

            ),

        label = "dot2"

    )


    val dot3 by transition.animateFloat(

        initialValue = 0.25f,

        targetValue = 1f,

        animationSpec =
            infiniteRepeatable(

                animation =
                    tween(
                        durationMillis = 600,
                        delayMillis = 320
                    ),

                repeatMode =
                    RepeatMode.Reverse

            ),

        label = "dot3"

    )


    // =========================================================
    // SCREEN
    // =========================================================

    Box(

        modifier =
            Modifier
                .fillMaxSize()
                .background(
                    MaterialTheme
                        .colorScheme
                        .background
                ),

        contentAlignment =
            Alignment.Center

    ) {

        Column(

            modifier =
                Modifier
                    .alpha(alpha)
                    .graphicsLayer {

                        translationY =
                            logoOffset

                        scaleX =
                            scale

                        scaleY =
                            scale

                    },

            horizontalAlignment =
                Alignment.CenterHorizontally

        ) {


            // =================================================
            // LOGO
            // =================================================

            Text(

                text = "🎓",

                fontSize = 82.sp,

                modifier =
                    Modifier
                        .graphicsLayer {

                            translationY =
                                floating

                            scaleX =
                                0.98f +
                                        (glow * 0.02f)

                            scaleY =
                                0.98f +
                                        (glow * 0.02f)

                        }

            )


            Spacer(
                modifier =
                    Modifier.height(18.dp)
            )


            // =================================================
            // BRAND
            // =================================================

            Text(

                text =
                    buildAnnotatedString {

                        withStyle(

                            SpanStyle(

                                color =
                                    MaterialTheme
                                        .colorScheme
                                        .onBackground,

                                fontWeight =
                                    FontWeight.ExtraBold

                            )

                        ) {

                            append("Campy")

                        }

                        withStyle(

                            SpanStyle(

                                color =
                                    MaterialTheme
                                        .colorScheme
                                        .primary,

                                fontWeight =
                                    FontWeight.ExtraBold

                            )

                        ) {

                            append("X")

                        }

                    },

                fontSize = 52.sp,

                letterSpacing = 1.2.sp

            )


            Spacer(
                modifier =
                    Modifier.height(10.dp)
            )


            // =================================================
            // TAGLINE
            // =================================================

            Text(

                text =
                    "Your complete campus experience.",

                color =
                    MaterialTheme
                        .colorScheme
                        .onSurfaceVariant,

                fontSize = 15.sp,

                fontWeight =
                    FontWeight.Medium

            )


            Spacer(
                modifier =
                    Modifier.height(38.dp)
            )


            // =================================================
            // LOADING DOTS
            // =================================================

            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(7.dp),

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                Box(

                    modifier =
                        Modifier
                            .size(7.dp)
                            .alpha(dot1)
                            .background(
                                MaterialTheme
                                    .colorScheme
                                    .primary,
                                CircleShape
                            )

                )

                Box(

                    modifier =
                        Modifier
                            .size(7.dp)
                            .alpha(dot2)
                            .background(
                                MaterialTheme
                                    .colorScheme
                                    .primary,
                                CircleShape
                            )

                )

                Box(

                    modifier =
                        Modifier
                            .size(7.dp)
                            .alpha(dot3)
                            .background(
                                MaterialTheme
                                    .colorScheme
                                    .primary,
                                CircleShape
                            )

                )

            }

        }

    }

}