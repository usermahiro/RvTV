package com.ion.tv;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends d4.i implements k4.p {
    final /* synthetic */ File $cacheFile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(File file, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$cacheFile = file;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new e1(this.$cacheFile, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        try {
            return Boolean.valueOf(this.$cacheFile.delete());
        } catch (Exception unused) {
            return b4.m.f2622a;
        }
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((e1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
