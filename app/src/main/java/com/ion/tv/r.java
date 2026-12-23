package com.ion.tv;

import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4452c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextView f4453m;

    public /* synthetic */ r(TextView textView, int i5) {
        this.f4452c = i5;
        this.f4453m = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4452c;
        TextView textView = this.f4453m;
        switch (i5) {
            case 0:
                textView.requestFocus();
                break;
            case 1:
                textView.requestFocus();
                break;
            default:
                textView.requestFocus();
                break;
        }
    }
}
