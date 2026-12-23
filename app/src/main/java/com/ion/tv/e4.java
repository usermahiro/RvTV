package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends d4.i implements k4.p {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(SplashActivity splashActivity, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = splashActivity;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new e4(this.this$0, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        this.this$0.showVpnWarningDialog();
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((e4) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
