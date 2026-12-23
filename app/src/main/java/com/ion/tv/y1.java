package com.ion.tv;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.j implements k4.p {
    final /* synthetic */ CountDownLatch $cfgLatch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(CountDownLatch countDownLatch) {
        super(2);
        this.$cfgLatch = countDownLatch;
    }

    @Override // k4.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Boolean) obj).booleanValue(), (String) obj2);
        return b4.m.f2622a;
    }

    public final void invoke(boolean z5, String str) {
        this.$cfgLatch.countDown();
    }
}
