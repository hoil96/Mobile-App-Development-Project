package com.example.whina.ui.activities

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.whina.R
import com.example.whina.databinding.ActivityHomeBinding
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.core.content.edit
import androidx.core.os.LocaleListCompat


class HomeActivity : AppCompatActivity() {

    // Variables for setting up the toolbar, navigation and bindings
    private lateinit var binding: ActivityHomeBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration


    override fun onCreate(savedInstanceState: Bundle?) {

        initLanguage()

        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHostFragment.navController

        // Setting up the top Toolbar with nav graph
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // defining the four main pages as top level views
        appBarConfiguration = AppBarConfiguration(setOf(R.id.homeFragment,R.id.aboutFragment,R.id.contactFragment,R.id.profileFragment))

        setupActionBarWithNavController(navController,appBarConfiguration)

        // setting up the bottom navigation bar with nav graph
        val bottomnav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomnav.setupWithNavController(navController)

    }

    // on back pressed navigate using the nav graph or default
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() ||  super.onSupportNavigateUp()
    }

    // Inflating the language menu in the tool bar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_lang_menu,menu)

        val item = menu?.findItem(R.id.actionLanguage)
        val view = item?.actionView

        val btnEng = view?.findViewById<TextView>(R.id.btnEng)
        val btnMi = view?.findViewById<TextView>(R.id.btnMi)

        updateLanguageUI(btnEng!!,btnMi!!)

        btnEng.setOnClickListener {
            saveLang("en")
            setAppLanguage("en")
            updateLanguageUI(btnEng, btnMi)
        }
        btnMi.setOnClickListener {
            saveLang("mi")
            setAppLanguage("mi")
            updateLanguageUI(btnEng, btnMi)
        }

        return true
    }

    // Update the Language UI to show Which Language is currently Selected
    private fun updateLanguageUI(btnEng: TextView, btnMi: TextView) {

        val currentLang = getCurrentLang() // "en" or "mi"

        val darkBlue = ContextCompat.getColor(binding.root.context,R.color.dark_blue)

        if (currentLang == "en") {

            btnEng.setBackgroundResource(R.drawable.lang_switch_bg_left)
            btnEng.setTextColor(darkBlue)

            btnMi.setBackgroundColor(Color.TRANSPARENT)
            btnMi.setTextColor(Color.GRAY)

        } else {

            btnMi.setBackgroundResource(R.drawable.lang_switch_bg_right)
            btnMi.setTextColor(darkBlue)

            btnEng.setBackgroundColor(Color.TRANSPARENT)
            btnEng.setTextColor(Color.GRAY)
        }
    }

    // Save the Current Language in Shared Preferences for persistance
    private fun saveLang(lang: String) {
        val prefs = getSharedPreferences("app", MODE_PRIVATE)
        prefs.edit { putString("lang", lang) }
    }

    // Get the Current Language from the Shared Preferences
    private fun getCurrentLang(): String {
        val prefs = getSharedPreferences("app", MODE_PRIVATE)
        return prefs.getString("lang", "en") ?: "en"
    }

    // Get the Inital Language in case of first Startup
    private fun initLanguage() {
        val prefs = getSharedPreferences("app", MODE_PRIVATE)

        val savedLang = prefs.getString("lang", null)

        if (savedLang == null) {
            saveLang("en")
            setAppLanguage("en")
        } else {
            setAppLanguage(savedLang)
        }
    }

    // Used to Actually Change the Language of the App
    private fun setAppLanguage(langCode: String) {
        val appLocale = LocaleListCompat.forLanguageTags(langCode)
        AppCompatDelegate.setApplicationLocales(appLocale)
    }
}