package com.ion.tv;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4434c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4436n;

    public /* synthetic */ o0(MainActivity mainActivity, int i5, int i6) {
        this.f4434c = i6;
        this.f4435m = mainActivity;
        this.f4436n = i5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f4434c;
        int i6 = this.f4436n;
        MainActivity mainActivity = this.f4435m;
        switch (i5) {
            case 0:
                MainActivity.buildCategories$lambda$121(mainActivity, i6, view);
                break;
            default:
                i4.b.p(mainActivity, "this$0");
                mainActivity.settingsFocusedIndex = i6;
                mainActivity.applySettingsSelection();
                mainActivity.renderSettingsItems();
                break;
        }
    }
}
