package com.ion.tv;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class b1 extends d4.i implements k4.p {
    final /* synthetic */ File $cacheFile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(File file, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$cacheFile = file;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new b1(this.$cacheFile, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        return i4.b.X(this.$cacheFile);
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((b1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
