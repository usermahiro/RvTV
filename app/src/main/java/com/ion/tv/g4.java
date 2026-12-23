package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class g4 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f4358c;

    public g4(SplashActivity splashActivity) {
        this.f4358c = splashActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplashActivity splashActivity = this.f4358c;
        kotlinx.coroutines.f0.l(i2.f.H(splashActivity), kotlinx.coroutines.n0.f6144b, new f4(splashActivity, this, null), 2);
    }
}
