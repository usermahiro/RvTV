package com.ion.tv;

import androidx.media3.exoplayer.drm.ExoMediaDrm;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements ExoMediaDrm.Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4354b;

    public /* synthetic */ f0(MainActivity mainActivity, int i5) {
        this.f4353a = i5;
        this.f4354b = mainActivity;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
    public final ExoMediaDrm acquireExoMediaDrm(UUID uuid) {
        int i5 = this.f4353a;
        MainActivity mainActivity = this.f4354b;
        switch (i5) {
            case 0:
                return MainActivity.initExoPlayer$lambda$64(mainActivity, uuid);
            default:
                return MainActivity.initExoPlayer$lambda$68$lambda$67(mainActivity, uuid);
        }
    }
}
