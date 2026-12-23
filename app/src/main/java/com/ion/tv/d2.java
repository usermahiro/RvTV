package com.ion.tv;

import android.provider.Settings;
import android.view.OrientationEventListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class d2 extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4338a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(MainActivity mainActivity) {
        super(mainActivity);
        this.f4338a = mainActivity;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i5) {
        if (i5 == -1) {
            return;
        }
        boolean z5 = (i5 > 250 && i5 < 290) || (i5 > 70 && i5 < 110);
        boolean z6 = i5 > 340 || i5 < 20 || (i5 > 160 && i5 < 200);
        MainActivity mainActivity = this.f4338a;
        if (Settings.System.getInt(mainActivity.getContentResolver(), "accelerometer_rotation", 0) == 1) {
            if ((z5 && mainActivity.getRequestedOrientation() == 6) || (z6 && mainActivity.getRequestedOrientation() == 1)) {
                mainActivity.setRequestedOrientation(4);
            }
        }
    }
}
