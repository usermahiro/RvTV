package com.ion.tv;

import android.widget.TextView;

/* JADX INFO: renamed from: com.ion.tv.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0011r implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4452c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextView f4453m;

    public /* synthetic */ RunnableC0011r(TextView textView, int i5) {
        this.f4452c = i5;
        this.f4453m = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4452c;
        TextView textView = this.f4453m;
        switch (i5) {
            case 0:
                MainActivity.checkAndShowTvStartupDialog$lambda$139(textView);
                break;
            case 1:
                MainActivity.showExitDialog$lambda$135(textView);
                break;
            default:
                MainActivity.checkAndShowAnnouncement$lambda$137(textView);
                break;
        }
    }
}
