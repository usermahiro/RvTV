package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4466c = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4467m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f4468n;

    public /* synthetic */ t(MainActivity mainActivity, boolean z5) {
        this.f4467m = mainActivity;
        this.f4468n = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4466c;
        boolean z5 = this.f4468n;
        MainActivity mainActivity = this.f4467m;
        switch (i5) {
            case 0:
                MainActivity.showOfflineState$lambda$96(z5, mainActivity);
                break;
            default:
                MainActivity.parseM3UPlaintext$lambda$95(mainActivity, z5);
                break;
        }
    }

    public /* synthetic */ t(boolean z5, MainActivity mainActivity) {
        this.f4468n = z5;
        this.f4467m = mainActivity;
    }
}
