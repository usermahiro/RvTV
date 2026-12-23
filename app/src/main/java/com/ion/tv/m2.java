package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class m2 extends kotlin.jvm.internal.j implements k4.a {
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(MainActivity mainActivity) {
        super(0);
        this.this$0 = mainActivity;
    }

    @Override // k4.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m70invoke();
        return b4.m.f2622a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m70invoke() {
        this.this$0.releasePlayer();
    }
}
