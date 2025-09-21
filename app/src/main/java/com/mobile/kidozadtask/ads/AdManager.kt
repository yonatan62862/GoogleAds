package com.mobile.kidozadtask.ads

import android.app.Activity
import android.content.Context
import android.widget.FrameLayout
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardItem
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.mobile.kidozadtask.viewmodel.AdViewModel

class AdManager(private val adViewModel: AdViewModel) {

    private var interstitialAd: InterstitialAd? = null
    private var rewardedAd: RewardedAd? = null
    private var bannerAdView: AdView? = null

    fun loadBanner(context: Context, container: FrameLayout) {
        val adView = AdView(context).apply {
            setAdSize(AdSize.BANNER)
            adUnitId = "ca-app-pub-3940256099942544/6300978111"
            adListener = object : AdListener() {
                override fun onAdLoaded() {
                    adViewModel.log("Banner Ad Loaded")
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    adViewModel.log("Banner Ad Failed: ${adError.message}")
                }

                override fun onAdOpened() {
                    adViewModel.log("Banner Ad Opened")
                }

                override fun onAdClosed() {
                    adViewModel.log("Banner Ad Closed")
                }
            }
        }

        container.removeAllViews()
        container.addView(adView)
        adView.loadAd(AdRequest.Builder().build())
        bannerAdView = adView
    }

    fun closeBanner(container: FrameLayout) {
        bannerAdView?.destroy()
        container.removeAllViews()
        adViewModel.log("Banner Ad Closed by user")
    }

    fun loadInterstitial(context: Context) {
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            context,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    adViewModel.log("Interstitial Ad Loaded")
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    interstitialAd = null
                    adViewModel.log("Interstitial Ad Failed: ${adError.message}")
                }
            }
        )
    }

    fun showInterstitial(activity: Activity) {
        interstitialAd?.let {
            it.show(activity)
            adViewModel.log("Interstitial Ad Shown")
        } ?: adViewModel.log("Interstitial Ad Not Ready")
    }

    fun loadRewarded(context: Context) {
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(
            context,
            "ca-app-pub-3940256099942544/5224354917",
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                    adViewModel.log("Rewarded Ad Loaded")
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    rewardedAd = null
                    adViewModel.log("Rewarded Ad Failed: ${adError.message}")
                }
            }
        )
    }

    fun showRewarded(activity: Activity) {
        rewardedAd?.let { ad ->
            ad.show(activity) { rewardItem: RewardItem ->
                adViewModel.log("User earned reward: ${rewardItem.amount} ${rewardItem.type}")
            }
            adViewModel.log("Rewarded Ad Shown")
        } ?: adViewModel.log("Rewarded Ad Not Ready")
    }
}
