package com.ion.tv;

import androidx.media3.common.C;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class f4 extends d4.i implements k4.p {
    final /* synthetic */ g4 $self;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(SplashActivity splashActivity, g4 g4Var, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = splashActivity;
        this.$self = g4Var;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new f4(this.this$0, this.$self, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 == 0) {
            i2.f.m0(obj);
            if (this.this$0.isVpnOrProxyActive()) {
                s4.f fVar = kotlinx.coroutines.n0.f6143a;
                kotlinx.coroutines.r1 r1Var = kotlinx.coroutines.internal.q.f6122a;
                e4 e4Var = new e4(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.f0.u(this, r1Var, e4Var) == aVar) {
                    return aVar;
                }
            } else {
                this.this$0.mainHandler.postDelayed(this.$self, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2.f.m0(obj);
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((f4) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
