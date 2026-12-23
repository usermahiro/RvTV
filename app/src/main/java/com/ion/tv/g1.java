package com.ion.tv;

import android.content.SharedPreferences;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class g1 extends d4.i implements k4.p {
    final /* synthetic */ File $cacheFile;
    final /* synthetic */ t0 $freshResult;
    final /* synthetic */ SharedPreferences $prefs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(File file, t0 t0Var, SharedPreferences sharedPreferences, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$cacheFile = file;
        this.$freshResult = t0Var;
        this.$prefs = sharedPreferences;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new g1(this.$cacheFile, this.$freshResult, this.$prefs, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        try {
            File file = this.$cacheFile;
            byte[] bArr = this.$freshResult.f4469a;
            i4.b.m(bArr);
            i4.b.u0(file, bArr);
            if (this.$freshResult.f4470b != null) {
                this.$prefs.edit().putString("etag", this.$freshResult.f4470b).apply();
            }
        } catch (Exception unused) {
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((g1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
