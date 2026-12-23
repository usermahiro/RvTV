package com.ion.tv;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4494c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4495m;

    public /* synthetic */ w(MainActivity mainActivity, int i5) {
        this.f4494c = i5;
        this.f4495m = mainActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i5 = this.f4494c;
        MainActivity mainActivity = this.f4495m;
        switch (i5) {
            case 0:
                MainActivity.checkAndShowUpdate$lambda$145(mainActivity, dialogInterface);
                break;
            case 1:
                MainActivity.showExitDialog$lambda$131(mainActivity, dialogInterface);
                break;
            default:
                MainActivity.showCategoryDialog$lambda$152(mainActivity, dialogInterface);
                break;
        }
    }
}
