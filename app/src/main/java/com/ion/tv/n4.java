package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class n4 extends d4.c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ o4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(o4 o4Var, kotlin.coroutines.h hVar) {
        super(hVar);
        this.this$0 = o4Var;
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return o4.a(this.this$0, null, this);
    }
}
