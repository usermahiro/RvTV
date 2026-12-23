package com.ion.tv;

import android.webkit.JavascriptInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f4340a;

    public d4(SplashActivity splashActivity) {
        this.f4340a = splashActivity;
    }

    @JavascriptInterface
    public final String getDeviceLanguage() {
        String language = Locale.getDefault().getLanguage();
        return (i4.b.b(language, "in") || i4.b.b(language, TtmlNode.ATTR_ID)) ? TtmlNode.ATTR_ID : "en";
    }

    @JavascriptInterface
    public final void onLoadingComplete() {
        SplashActivity splashActivity = this.f4340a;
        splashActivity.mainHandler.post(new u3(splashActivity, 3));
    }

    @JavascriptInterface
    public final void retryConnection() {
        SplashActivity splashActivity = this.f4340a;
        splashActivity.mainHandler.post(new u3(splashActivity, 2));
    }
}
