package com.example.twiga_wellnessapp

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
    private var mInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //initialize Admob ads
        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()//request ad from admob
        //display the add
        adView.loadAd(adRequest)


        //load interstitial ad
        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //intents
        //finmf views by id

        val healthy_tips = findViewById<Button>(R.id.healthy_tips)
        val nutrition_advice = findViewById<Button>(R.id.nutrition_advice)
        val medication = findViewById<Button>(R.id.medication)
        val hydration = findViewById<Button>(R.id.hydration_alert)
        val checkProgress = findViewById<Button>(R.id.check_progress)
        val dailyMotivation = findViewById<Button>(R.id.daily_motivation)
        val startActivity = findViewById<Button>(R.id.start_alert)
        val weeklyGoals = findViewById<Button>(R.id.weekly_goals)

        checkProgress.setOnClickListener {
            val intent = Intent( applicationContext, Check_Progress::class.java)
            startActivity(intent)
            showinterstitialAd()
        }
        dailyMotivation.setOnClickListener {
            val intent = Intent( applicationContext, Daily_Motivation::class.java)
            startActivity(intent)
        }
        startActivity.setOnClickListener {
            val intent = Intent( applicationContext, Start_Activity::class.java)
            startActivity(intent)
        }
        weeklyGoals.setOnClickListener {
            val intent = Intent( applicationContext, Weekly_Goals::class.java)
            startActivity(intent)
        }
        healthy_tips.setOnClickListener {
            val intent = Intent( applicationContext,Healthy_Tips::class.java)
            startActivity(intent)
        }
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext,Nutrition_Advice::class.java)
            startActivity(intent)
        }
        medication.setOnClickListener {
            val intent = Intent(applicationContext,Medication::class.java  )
            startActivity(intent)
        }
        hydration.setOnClickListener {
            val intent = Intent(applicationContext, Hydration::class.java  )
            startActivity(intent)
        }


    }
    //load interstitial ad (function) request a ad from admob
    fun loadInterstitialAd(){
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {//load the ad and store in member variable
                    mInterstitialAd = ad

                }

                override fun onAdFailedToLoad(error : LoadAdError) {//setting ad to null if it fails e.g Network
                    mInterstitialAd = null
                }
            }
        )
    }
    //display the ad in this activity
    fun showinterstitialAd(){
        if(mInterstitialAd != null){
            mInterstitialAd?.show(this)
        }
    }
}