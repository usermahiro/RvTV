package com.ion.tv;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class h3 extends d4.i implements k4.p {
    final /* synthetic */ FirebaseRemoteConfig $rc;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(FirebaseRemoteConfig firebaseRemoteConfig, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$rc = firebaseRemoteConfig;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new h3(this.$rc, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 == 0) {
            i2.f.m0(obj);
            FirebaseRemoteConfig firebaseRemoteConfig = this.$rc;
            this.L$0 = firebaseRemoteConfig;
            this.label = 1;
            kotlin.coroutines.p pVar = new kotlin.coroutines.p(i2.f.L(this));
            firebaseRemoteConfig.fetchAndActivate().addOnCompleteListener(new g3(0, pVar));
            obj = pVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2.f.m0(obj);
        }
        return obj;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((h3) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
