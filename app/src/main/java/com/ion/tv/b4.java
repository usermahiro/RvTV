package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class b4 extends d4.i implements k4.p {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(SplashActivity splashActivity, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = splashActivity;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new b4(this.this$0, hVar);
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
        a4 a4Var = new a4(splashActivity);
        this.label = 1;
        obj = kotlinx.coroutines.f0.u(this, kotlinx.coroutines.n0.f6144b, new i3(a4Var, splashActivity, null));
        if (obj == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        s4.f fVar = kotlinx.coroutines.n0.f6143a;
        kotlinx.coroutines.r1 r1Var = kotlinx.coroutines.internal.q.f6122a;
        z3 z3Var = new z3(zBooleanValue, this.this$0, null);
        this.label = 2;
        if (kotlinx.coroutines.f0.u(this, r1Var, z3Var) == aVar) {
            return aVar;
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((b4) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
