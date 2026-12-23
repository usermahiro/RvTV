package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class o2 extends d4.i implements k4.p {
    final /* synthetic */ o $channel;
    final /* synthetic */ kotlin.jvm.internal.t $cleanUrl;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(MainActivity mainActivity, o oVar, kotlin.jvm.internal.t tVar, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$channel = oVar;
        this.$cleanUrl = tVar;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new o2(this.this$0, this.$channel, this.$cleanUrl, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        this.this$0.fetchAndRegisterClearKeys(this.$channel.f4429n, (String) this.$cleanUrl.element);
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((o2) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
