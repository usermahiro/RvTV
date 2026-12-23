package com.ion.tv;

import androidx.media3.common.C;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class y2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4513c;

    public y2(MainActivity mainActivity) {
        this.f4513c = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.f4513c;
        if (mainActivity.isVpnOrProxyActive()) {
            mainActivity.showVpnWarningDialog();
        } else {
            mainActivity.vpnCheckHandler.postDelayed(this, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }
}
