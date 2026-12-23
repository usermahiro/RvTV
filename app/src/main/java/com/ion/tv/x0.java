package com.ion.tv;

import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class x0 extends d4.i implements k4.p {
    final /* synthetic */ int $progress;
    final /* synthetic */ ProgressBar $progressBar;
    final /* synthetic */ TextView $txtProgressPercent;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(ProgressBar progressBar, int i5, TextView textView, MainActivity mainActivity, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$progressBar = progressBar;
        this.$progress = i5;
        this.$txtProgressPercent = textView;
        this.this$0 = mainActivity;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new x0(this.$progressBar, this.$progress, this.$txtProgressPercent, this.this$0, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        this.$progressBar.setProgress(this.$progress);
        this.$txtProgressPercent.setText(this.this$0.getString(R.string.update_downloading_progress, new Integer(this.$progress)));
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((x0) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
