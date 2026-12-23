package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class f1 extends d4.i implements k4.p {
    final /* synthetic */ t0 $freshResult;
    final /* synthetic */ String $keyPartB;
    final /* synthetic */ String $keyVersion;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(MainActivity mainActivity, t0 t0Var, String str, String str2, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$freshResult = t0Var;
        this.$keyPartB = str;
        this.$keyVersion = str2;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new f1(this.this$0, this.$freshResult, this.$keyPartB, this.$keyVersion, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        MainActivity mainActivity = this.this$0;
        byte[] bArr = this.$freshResult.f4469a;
        i4.b.m(bArr);
        return mainActivity.resolveMediaCodecSurface(bArr, this.$keyPartB, this.$keyVersion);
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((f1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
