package com.example.whina.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.whina.R
import com.google.android.material.progressindicator.CircularProgressIndicator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_splash)

        splashScreen.setOnExitAnimationListener { splashView ->
            splashView.view.animate()
                .alpha(0f)
                .setDuration(100)
                .withEndAction {
                    splashView.remove()
                    findViewById<View>(R.id.main).post {
                        startAnimations()
                    }
                }
                .start()
        }
        navigateToHome()
    }

    private fun startAnimations() {

        val pattern = findViewById<ImageView>(R.id.pattern)
        val logo = findViewById<ImageView>(R.id.logo)
        val title = findViewById<TextView>(R.id.title)
        val subtitle = findViewById<TextView>(R.id.subTitle)
        val progressBar = findViewById<CircularProgressIndicator>(R.id.loadingProgressBar)
        val loadingText = findViewById<TextView>(R.id.loadingText)

        // Pattern fade in
        pattern.animate()
            .alpha(1f)
            .setDuration(800)
            .start()

        // Logo move up
        logo.animate()
            .translationY(50f)
            .scaleX(1.5f)
            .scaleY(1.5f)
            .setStartDelay(400)
            .setDuration(700)
            .setInterpolator(DecelerateInterpolator())
            .start()

        // Title fade in
        title.animate()
            .alpha(1f)
            .scaleX(1.5f)
            .scaleY(1.5f)
            .setStartDelay(600)
            .setDuration(800)
            .start()

        //Sub title fades in
        subtitle.animate()
            .alpha(0.8f)
            .setStartDelay(800)
            .setDuration(800)
            .start()

        progressBar.animate()
            .alpha(1f)
            .setStartDelay(1000)
            .start()

        loadingText.animate()
            .alpha(1f)
            .setStartDelay(1200)
            .start()
    }

    private fun navigateToHome() {


        // TODO(" Actually code the visibility of the progress bar while loading data into the app")

        // placeholder just to see it in demo
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }, 6000)
    }
}