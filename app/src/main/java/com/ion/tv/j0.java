package com.ion.tv;

import android.app.AlertDialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4377c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f4378m;

    public /* synthetic */ j0(AlertDialog alertDialog, int i5) {
        this.f4377c = i5;
        this.f4378m = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4377c;
        AlertDialog alertDialog = this.f4378m;
        switch (i5) {
            case 0:
                alertDialog.dismiss();
                break;
            default:
                alertDialog.dismiss();
                break;
        }
    }
}
