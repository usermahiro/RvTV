package com.ion.tv;

import android.app.Dialog;
import android.widget.TextView;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class y0 extends d4.i implements k4.p {
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ boolean $forceUpdate;
    final /* synthetic */ TextView $txtProgressPercent;
    final /* synthetic */ File $updateApk;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(TextView textView, MainActivity mainActivity, boolean z5, Dialog dialog, File file, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$txtProgressPercent = textView;
        this.this$0 = mainActivity;
        this.$forceUpdate = z5;
        this.$dialog = dialog;
        this.$updateApk = file;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new y0(this.$txtProgressPercent, this.this$0, this.$forceUpdate, this.$dialog, this.$updateApk, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        this.$txtProgressPercent.setText(this.this$0.getString(R.string.update_completed_installing));
        if (!this.$forceUpdate) {
            this.$dialog.dismiss();
        }
        if (!this.this$0.isInPictureInPictureMode()) {
            this.this$0.installApk(this.$updateApk);
            return b4.m.f2622a;
        }
        this.this$0.pendingApkFile = this.$updateApk;
        return Boolean.valueOf(this.this$0.moveTaskToBack(true));
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((y0) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
