package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class t4 extends kotlin.jvm.internal.j implements k4.l {
    final /* synthetic */ kotlinx.coroutines.g $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(kotlinx.coroutines.g gVar) {
        super(1);
        this.$continuation = gVar;
    }

    @Override // k4.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return b4.m.f2622a;
    }

    public final void invoke(String str) {
        if (this.$continuation.isActive()) {
            this.$continuation.resumeWith(b4.i.m6constructorimpl(str));
        }
    }
}
