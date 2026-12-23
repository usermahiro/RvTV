package com.ion.tv;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4411c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f.o f4412m;

    public /* synthetic */ n0(f.o oVar, int i5) {
        this.f4411c = i5;
        this.f4412m = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f4411c;
        f.o oVar = this.f4412m;
        switch (i6) {
            case 0:
                MainActivity.showVpnWarningDialog$lambda$15((MainActivity) oVar, dialogInterface, i5);
                break;
            default:
                SplashActivity.showVpnWarningDialog$lambda$0((SplashActivity) oVar, dialogInterface, i5);
                break;
        }
    }
}
