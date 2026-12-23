package com.ion.tv;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4393c = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4394m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4395n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f4396o;

    public /* synthetic */ l0(MainActivity mainActivity, int i5, Dialog dialog) {
        this.f4394m = mainActivity;
        this.f4395n = i5;
        this.f4396o = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4393c;
        int i6 = this.f4395n;
        MainActivity mainActivity = this.f4394m;
        Object obj = this.f4396o;
        switch (i5) {
            case 0:
                MainActivity.updateServerChips$lambda$123(i6, (o) obj, mainActivity, view);
                break;
            default:
                Dialog dialog = (Dialog) obj;
                int i7 = u2.f4479o;
                i4.b.p(mainActivity, "this$0");
                i4.b.p(dialog, "$dialog");
                mainActivity.selCatIdx = i6;
                mainActivity.applyCatFilter();
                mainActivity.resetCursorForNewCategory();
                mainActivity.buildCategories();
                mainActivity.updateChannelAdapter();
                mainActivity.syncCursorToAdapter();
                dialog.dismiss();
                break;
        }
    }

    public /* synthetic */ l0(MainActivity mainActivity, o oVar, int i5) {
        this.f4395n = i5;
        this.f4396o = oVar;
        this.f4394m = mainActivity;
    }
}
