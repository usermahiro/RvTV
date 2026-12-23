package com.ion.tv;

import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class c2 extends androidx.activity.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f4322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(MainActivity mainActivity, kotlin.jvm.internal.s sVar) {
        super(true);
        this.f4321d = mainActivity;
        this.f4322e = sVar;
    }

    @Override // androidx.activity.q
    public final void a() {
        MainActivity mainActivity = this.f4321d;
        if (mainActivity.isSettingsVisible) {
            mainActivity.isSettingsVisible = false;
            mainActivity.syncDrawerVisibilities();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z5 = mainActivity.isMenuVisible;
        kotlin.jvm.internal.s sVar = this.f4322e;
        if (!z5) {
            mainActivity.showMenu();
            sVar.element = jCurrentTimeMillis;
            Toast.makeText(mainActivity, mainActivity.getString(R.string.press_back_3x_to_exit), 0).show();
        } else if (jCurrentTimeMillis - sVar.element < 2500) {
            mainActivity.finish();
        } else {
            mainActivity.hideMenu();
        }
    }
}
