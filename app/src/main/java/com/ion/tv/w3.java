package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4498c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f4499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f4501o;

    public /* synthetic */ w3(SplashActivity splashActivity, int i5, String str, int i6) {
        this.f4498c = i6;
        this.f4499m = splashActivity;
        this.f4500n = i5;
        this.f4501o = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4498c;
        SplashActivity splashActivity = this.f4499m;
        String str = this.f4501o;
        int i6 = this.f4500n;
        switch (i5) {
            case 0:
                x3.invoke$lambda$0(splashActivity, i6, str);
                break;
            default:
                a4.invoke$lambda$0(splashActivity, i6, str);
                break;
        }
    }
}
