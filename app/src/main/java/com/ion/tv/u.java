package com.ion.tv;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4474c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f4475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4476n;

    public /* synthetic */ u(MainActivity mainActivity, String str, int i5) {
        this.f4474c = i5;
        this.f4476n = mainActivity;
        this.f4475m = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4474c;
        String str = this.f4475m;
        MainActivity mainActivity = this.f4476n;
        switch (i5) {
            case 0:
                MainActivity.checkAndShowMobileStartupDialog$lambda$140(str, mainActivity, view);
                break;
            case 1:
                MainActivity.checkAndShowMobileStartupDialog$lambda$141(str, mainActivity, view);
                break;
            case 2:
                MainActivity.initViews$lambda$31$lambda$28(mainActivity, str, view);
                break;
            default:
                MainActivity.initViews$lambda$31$lambda$29(mainActivity, str, view);
                break;
        }
    }

    public /* synthetic */ u(String str, MainActivity mainActivity, int i5) {
        this.f4474c = i5;
        this.f4475m = str;
        this.f4476n = mainActivity;
    }
}
