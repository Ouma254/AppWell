package com.den.wellness

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    // initialize the interstitial ads
    private var mInterstitialAd : InterstitialAd? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // initialize the Admob ads
        MobileAds.initialize(this)

        // load the banner
        val adView = findViewById<AdView>(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        // call the interstitial function
        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // healthyrecipe activity
        val healthy_recipe = findViewById<Button>(R.id.healthy)
        healthy_recipe.setOnClickListener {
            val healthy_recipe_intent = Intent(applicationContext, HealthyRecipeActivity::class.java)
            startActivity(healthy_recipe_intent)

            showInterstitialAd()
        }

        // nutrition activity
        val nutrition_button = findViewById<Button>(R.id.nutrition)
        nutrition_button.setOnClickListener {
            val nutrition_intent = Intent(applicationContext, NutritionActivity::class.java)
            startActivity(nutrition_intent)
        }
    }

    // function to load the interstitial ad
    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // test ID
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error : LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }

    // function to help display the ad
    fun showInterstitialAd() {
        // call the load ad function
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }
}