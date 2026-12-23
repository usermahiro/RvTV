package com.ion.tv;

import android.app.AlertDialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4446c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f4447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4448n;

    public /* synthetic */ q(AlertDialog alertDialog, MainActivity mainActivity, int i5) {
        this.f4446c = i5;
        this.f4447m = alertDialog;
        this.f4448n = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4446c;
        MainActivity mainActivity = this.f4448n;
        AlertDialog alertDialog = this.f4447m;
        switch (i5) {
            case 0:
                MainActivity.checkAndShowTvStartupDialog$lambda$138(alertDialog, mainActivity, view);
                break;
            case 1:
                MainActivity.checkAndShowMobileStartupDialog$lambda$142(alertDialog, mainActivity, view);
                break;
            default:
                MainActivity.showExitDialog$lambda$133(alertDialog, mainActivity, view);
                break;
        }
    }
}
