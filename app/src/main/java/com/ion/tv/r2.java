package com.ion.tv;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class r2 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4454b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4455a;

    public r2(MainActivity mainActivity) {
        this.f4455a = mainActivity;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        i4.b.p(network, "network");
        MainActivity mainActivity = this.f4455a;
        mainActivity.runOnUiThread(new s(mainActivity, 25));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        i4.b.p(network, "network");
        MainActivity mainActivity = this.f4455a;
        mainActivity.runOnUiThread(new s(mainActivity, 26));
    }
}
