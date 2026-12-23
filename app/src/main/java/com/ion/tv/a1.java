package com.ion.tv;

import android.app.Dialog;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends d4.i implements k4.p {
    final /* synthetic */ View $buttonsContainer;
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ boolean $forceUpdate;
    final /* synthetic */ ProgressBar $progressBar;
    final /* synthetic */ View $progressContainer;
    final /* synthetic */ TextView $txtProgressPercent;
    final /* synthetic */ String $updateUrl;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String str, MainActivity mainActivity, ProgressBar progressBar, TextView textView, boolean z5, Dialog dialog, View view, View view2, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$updateUrl = str;
        this.this$0 = mainActivity;
        this.$progressBar = progressBar;
        this.$txtProgressPercent = textView;
        this.$forceUpdate = z5;
        this.$dialog = dialog;
        this.$buttonsContainer = view;
        this.$progressContainer = view2;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new a1(this.$updateUrl, this.this$0, this.$progressBar, this.$txtProgressPercent, this.$forceUpdate, this.$dialog, this.$buttonsContainer, this.$progressContainer, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:31:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0106  */
    /* JADX WARN: Code duplicated, block: B:42:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0106 -> B:33:0x0107). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:26:0x00c2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // d4.a
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ion.tv.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((a1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
