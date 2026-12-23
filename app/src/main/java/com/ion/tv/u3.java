package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4483c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f4484m;

    public /* synthetic */ u3(SplashActivity splashActivity, int i5) {
        this.f4483c = i5;
        this.f4484m = splashActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4483c;
        SplashActivity splashActivity = this.f4484m;
        switch (i5) {
            case 0:
                SplashActivity.fallbackRunnable$lambda$1(splashActivity);
                break;
            case 1:
                int i6 = c4.f4334b;
                i4.b.p(splashActivity, "this$0");
                splashActivity.navigateToMain();
                break;
            case 2:
                i4.b.p(splashActivity, "this$0");
                splashActivity.handleRetry();
                break;
            default:
                i4.b.p(splashActivity, "this$0");
                splashActivity.navigateToMain();
                break;
        }
    }
}
