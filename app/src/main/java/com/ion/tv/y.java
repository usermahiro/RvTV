package com.ion.tv;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4511c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Dialog f4512m;

    public /* synthetic */ y(Dialog dialog, int i5) {
        this.f4511c = i5;
        this.f4512m = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4511c;
        Dialog dialog = this.f4512m;
        switch (i5) {
            case 0:
                MainActivity.checkAndShowUpdate$lambda$147(dialog, view);
                break;
            default:
                MainActivity.showCategoryDialog$lambda$153(dialog, view);
                break;
        }
    }
}
