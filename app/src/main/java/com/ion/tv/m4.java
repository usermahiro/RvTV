package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class m4 extends d4.i implements k4.p {
    final /* synthetic */ boolean $forceFresh;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(String str, boolean z5, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$url = str;
        this.$forceFresh = z5;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new m4(this.$url, this.$forceFresh, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                i2.f.m0(obj);
                l4 l4Var = new l4(this.$url, this.$forceFresh, null);
                this.label = 1;
                obj = kotlinx.coroutines.f0.q(new kotlinx.coroutines.b2(25000L, this), l4Var);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2.f.m0(obj);
            }
            return (String) obj;
        } catch (kotlinx.coroutines.a2 unused) {
            return null;
        }
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((m4) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
