package com.ion.tv;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.media3.common.C;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class SplashActivity extends f.o {
    private boolean isNavigated;
    private boolean isPageFinished;
    private boolean isVpnDialogShowing;
    private int retryCount;
    private WebView webView;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final g4 vpnCheckRunnable = new g4(this);
    private final Runnable fallbackRunnable = new u3(this, 0);

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkConnectionAndStart() {
        if (this.isPageFinished) {
            safeEvaluateJavascript(android.support.v4.media.session.a.k("setAppVersion('", "ION TV v" + getAppVersionName(), "');"));
            if (!isNetworkAvailable()) {
                this.mainHandler.removeCallbacks(this.fallbackRunnable);
                safeEvaluateJavascript("showError();");
            } else {
                this.mainHandler.removeCallbacks(this.fallbackRunnable);
                this.mainHandler.postDelayed(this.fallbackRunnable, 25000L);
                safeEvaluateJavascript("startLoading();");
                kotlinx.coroutines.f0.l(i2.f.H(this), kotlinx.coroutines.n0.f6144b, new y3(this, null), 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fallbackRunnable$lambda$1(SplashActivity splashActivity) {
        i4.b.p(splashActivity, "this$0");
        splashActivity.safeEvaluateJavascript("showError();");
    }

    private final String getAppVersionName() {
        try {
            String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            return str == null ? "1.1.3" : str;
        } catch (Exception unused) {
            return "1.1.3";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRetry() {
        int i5 = this.retryCount + 1;
        this.retryCount = i5;
        if (i5 >= 3) {
            Toast.makeText(this, "Melewati preload, memuat langsung...", 0).show();
            navigateToMain();
            return;
        }
        if (isNetworkAvailable()) {
            this.mainHandler.removeCallbacks(this.fallbackRunnable);
            this.mainHandler.postDelayed(this.fallbackRunnable, 25000L);
            safeEvaluateJavascript("startLoading();");
            kotlinx.coroutines.f0.l(i2.f.H(this), kotlinx.coroutines.n0.f6144b, new b4(this, null), 2);
            return;
        }
        this.mainHandler.removeCallbacks(this.fallbackRunnable);
        Toast.makeText(this, "Koneksi masih terputus. Coba lagi (" + (3 - this.retryCount) + " sisa).", 0).show();
        safeEvaluateJavascript("shakeErrorCard();");
    }

    private final boolean isNetworkAvailable() {
        NetworkCapabilities networkCapabilities;
        Object systemService = getSystemService("connectivity");
        i4.b.n(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z5 = true;
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12)) {
            return true;
        }
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL("https://www.google.com/generate_204").openConnection());
            i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setReadTimeout(3000);
            httpURLConnection.setUseCaches(false);
            int responseCode = httpURLConnection.getResponseCode();
            httpURLConnection.disconnect();
            if (responseCode != 204 && responseCode != 200) {
                z5 = false;
            }
            return z5;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVpnOrProxyActive() {
        return g2.a.z0(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToMain() {
        if (this.isNavigated) {
            return;
        }
        this.isNavigated = true;
        this.mainHandler.removeCallbacks(this.fallbackRunnable);
        try {
            startActivity(new Intent(this, (Class<?>) MainActivity.class));
        } catch (Exception unused) {
        }
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$5$lambda$4$lambda$3(View view, MotionEvent motionEvent) {
        return motionEvent.getAction() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeEvaluateJavascript(String str) {
        WebView webView = this.webView;
        if (webView != null) {
            try {
                if (webView != null) {
                    webView.evaluateJavascript(str, null);
                } else {
                    i4.b.l0("webView");
                    throw null;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVpnWarningDialog() {
        if (isFinishing() || isDestroyed() || this.isVpnDialogShowing) {
            return;
        }
        int i5 = 1;
        this.isVpnDialogShowing = true;
        this.mainHandler.removeCallbacksAndMessages(null);
        WebView webView = this.webView;
        if (webView != null) {
            if (webView == null) {
                i4.b.l0("webView");
                throw null;
            }
            webView.stopLoading();
        }
        new AlertDialog.Builder(this).setTitle("Peringatan Keamanan").setMessage("Aplikasi mendeteksi penggunaan VPN, Proxy, atau alat pelacak jaringan (seperti PCAPDroid). Harap matikan alat tersebut untuk menggunakan aplikasi ini.").setCancelable(false).setPositiveButton("Tutup Aplikasi", new n0(this, i5)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVpnWarningDialog$lambda$0(SplashActivity splashActivity, DialogInterface dialogInterface, int i5) {
        i4.b.p(splashActivity, "this$0");
        splashActivity.finishAffinity();
    }

    @Override // androidx.fragment.app.h0, androidx.activity.ComponentActivity, androidx.core.app.o, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(Bundle bundle) {
        m3.e s2Var;
        super.onCreate(bundle);
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
            return;
        }
        this.mainHandler.postDelayed(this.vpnCheckRunnable, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        i4.b.b0(getWindow(), false);
        Window window = getWindow();
        f.p0 p0Var = new f.p0(getWindow().getDecorView(), 12);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            androidx.core.view.u2 u2Var = new androidx.core.view.u2(window.getInsetsController(), p0Var);
            u2Var.f907p = window;
            s2Var = u2Var;
        } else {
            s2Var = i5 >= 26 ? new androidx.core.view.s2(window, p0Var) : new androidx.core.view.r2(window, p0Var);
        }
        s2Var.i();
        s2Var.r();
        try {
            WebView webView = new WebView(this);
            webView.setBackgroundColor(Color.parseColor("#0B0F16"));
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setOnTouchListener(new t3());
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            settings.setCacheMode(-1);
            webView.setWebViewClient(new c4(this));
            webView.addJavascriptInterface(new d4(this), "Android");
            this.webView = webView;
            setContentView(webView);
            WebView webView2 = this.webView;
            if (webView2 == null) {
                i4.b.l0("webView");
                throw null;
            }
            webView2.loadUrl("file:///android_asset/splash.html");
            this.mainHandler.postDelayed(this.fallbackRunnable, 25000L);
        } catch (Throwable unused) {
            navigateToMain();
        }
    }

    @Override // f.o, androidx.fragment.app.h0, android.app.Activity
    public void onDestroy() {
        this.mainHandler.removeCallbacks(this.fallbackRunnable);
        WebView webView = this.webView;
        if (webView != null) {
            try {
                if (webView == null) {
                    i4.b.l0("webView");
                    throw null;
                }
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    WebView webView2 = this.webView;
                    if (webView2 == null) {
                        i4.b.l0("webView");
                        throw null;
                    }
                    viewGroup.removeView(webView2);
                }
                WebView webView3 = this.webView;
                if (webView3 == null) {
                    i4.b.l0("webView");
                    throw null;
                }
                webView3.stopLoading();
                WebView webView4 = this.webView;
                if (webView4 == null) {
                    i4.b.l0("webView");
                    throw null;
                }
                webView4.removeAllViews();
                WebView webView5 = this.webView;
                if (webView5 == null) {
                    i4.b.l0("webView");
                    throw null;
                }
                webView5.destroy();
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.h0, android.app.Activity
    public void onResume() {
        super.onResume();
        if (isVpnOrProxyActive()) {
            showVpnWarningDialog();
        }
    }
}
