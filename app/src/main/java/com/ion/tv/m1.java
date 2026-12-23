package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class m1 extends d4.i implements k4.p {
    final /* synthetic */ boolean $isUserTriggered;
    final /* synthetic */ String $playlistUrl;
    final /* synthetic */ String $savedEtag;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(MainActivity mainActivity, String str, boolean z5, String str2, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$playlistUrl = str;
        this.$isUserTriggered = z5;
        this.$savedEtag = str2;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new m1(this.this$0, this.$playlistUrl, this.$isUserTriggered, this.$savedEtag, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        return this.this$0.downloadBytes(this.$playlistUrl, this.$isUserTriggered ? null : this.$savedEtag);
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((m1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
