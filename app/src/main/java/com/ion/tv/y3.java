package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class y3 extends d4.i implements k4.p {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(SplashActivity splashActivity, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = splashActivity;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new y3(this.this$0, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 != 0) {
            if (i5 == 1) {
                i2.f.m0(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2.f.m0(obj);
            }
            return b4.m.f2622a;
        }
        i2.f.m0(obj);
        SplashActivity splashActivity = this.this$0;
        x3 x3Var = new x3(splashActivity);
        this.label = 1;
        obj = kotlinx.coroutines.f0.u(this, kotlinx.coroutines.n0.f6144b, new i3(x3Var, splashActivity, null));
        if (obj == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        s4.f fVar = kotlinx.coroutines.n0.f6143a;
        kotlinx.coroutines.r1 r1Var = kotlinx.coroutines.internal.q.f6122a;
        v3 v3Var = new v3(zBooleanValue, this.this$0, null);
        this.label = 2;
        if (kotlinx.coroutines.f0.u(this, r1Var, v3Var) == aVar) {
            return aVar;
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((y3) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
