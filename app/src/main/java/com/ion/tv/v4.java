package com.ion.tv;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile WebView f4488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f4489b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Context f4491d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f4490c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f4492e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s1.a f4493f = new s1.a(1);

    public static void a(Context context) {
        try {
            if (f4488a != null) {
                return;
            }
            WebView webView = new WebView(context);
            webView.setLayerType(1, null);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setAllowFileAccess(true);
            webView.getSettings().setAllowContentAccess(true);
            try {
                webView.getSettings().setAllowFileAccessFromFileURLs(true);
                webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
            } catch (Throwable unused) {
            }
            webView.getSettings().setSupportMultipleWindows(false);
            webView.addJavascriptInterface(new p4(), "AndroidBridge");
            webView.setWebViewClient(new q4());
            webView.setWebChromeClient(new s4());
            webView.loadUrl("file:///android_asset/nsigsolver/solver.html");
            f4488a = webView;
        } catch (Exception unused2) {
        }
    }

    public static void b(long j5) {
        Handler handler = f4492e;
        s1.a aVar = f4493f;
        handler.removeCallbacks(aVar);
        if (j5 > 0) {
            handler.postDelayed(aVar, j5);
        } else if (i4.b.b(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.run();
        } else {
            handler.post(aVar);
        }
    }
}
