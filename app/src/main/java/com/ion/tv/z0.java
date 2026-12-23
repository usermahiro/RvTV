package com.ion.tv;

import android.app.Dialog;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class z0 extends d4.i implements k4.p {
    final /* synthetic */ View $buttonsContainer;
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ Exception $e;
    final /* synthetic */ boolean $forceUpdate;
    final /* synthetic */ View $progressContainer;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(MainActivity mainActivity, Exception exc, View view, View view2, Dialog dialog, boolean z5, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$e = exc;
        this.$buttonsContainer = view;
        this.$progressContainer = view2;
        this.$dialog = dialog;
        this.$forceUpdate = z5;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new z0(this.this$0, this.$e, this.$buttonsContainer, this.$progressContainer, this.$dialog, this.$forceUpdate, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        MainActivity mainActivity = this.this$0;
        Object[] objArr = new Object[1];
        String message = this.$e.getMessage();
        if (message == null) {
            message = "";
        }
        objArr[0] = message;
        Toast.makeText(mainActivity, mainActivity.getString(R.string.update_download_failed, objArr), 1).show();
        this.$buttonsContainer.setVisibility(0);
        this.$progressContainer.setVisibility(8);
        this.$dialog.setCancelable(true ^ this.$forceUpdate);
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((z0) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
