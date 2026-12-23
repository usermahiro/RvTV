package com.ion.tv;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.webkit.WebView;
import com.bumptech.glide.Glide;

/* JADX INFO: loaded from: classes.dex */
public final class IonApplication extends Application {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f4310c = 0;

    @Override // android.app.Application
    public final void onCreate() {
        Context context;
        super.onCreate();
        try {
            o4 o4Var = o4.f4437a;
            o4.f4442f = getApplicationContext();
            WebView webView = v4.f4488a;
            Context applicationContext = getApplicationContext();
            i4.b.o(applicationContext, "getApplicationContext(...)");
            v4.f4491d = applicationContext.getApplicationContext();
            v4.f4491d = getApplicationContext();
            if (v4.f4488a == null && (context = v4.f4491d) != null) {
                if (i4.b.b(Looper.myLooper(), Looper.getMainLooper())) {
                    v4.a(context);
                } else {
                    new Handler(Looper.getMainLooper()).post(new f.q(context, 3));
                }
                v4.b(300000L);
            }
        } catch (Throwable unused) {
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ion.tv.n
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                int i5 = IonApplication.f4310c;
                IonApplication ionApplication = this.f4409a;
                i4.b.p(ionApplication, "this$0");
                thread.getName();
                try {
                    Intent intent = new Intent(ionApplication, (Class<?>) SplashActivity.class);
                    intent.addFlags(268468224);
                    ionApplication.startActivity(intent);
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                } catch (Exception unused2) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            }
        });
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        if (i5 >= 10) {
            try {
                Glide.get(this).clearMemory();
            } catch (Throwable unused) {
            }
            try {
                v4.b(0L);
            } catch (Throwable unused2) {
            }
        }
    }
}
