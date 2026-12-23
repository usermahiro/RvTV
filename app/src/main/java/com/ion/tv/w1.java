package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.j implements k4.p {
    final /* synthetic */ kotlinx.coroutines.g $cont;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(kotlinx.coroutines.g gVar) {
        super(2);
        this.$cont = gVar;
    }

    @Override // k4.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Boolean) obj).booleanValue(), (String) obj2);
        return b4.m.f2622a;
    }

    public final void invoke(boolean z5, String str) {
        this.$cont.resumeWith(b4.i.m6constructorimpl(b4.m.f2622a));
    }
}
