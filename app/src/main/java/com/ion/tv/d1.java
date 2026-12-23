package com.ion.tv;

import android.content.SharedPreferences;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class d1 extends d4.i implements k4.p {
    final /* synthetic */ File $cacheFile;
    final /* synthetic */ byte[] $encryptedBytes;
    final /* synthetic */ SharedPreferences $prefs;
    final /* synthetic */ t0 $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(File file, byte[] bArr, t0 t0Var, SharedPreferences sharedPreferences, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$cacheFile = file;
        this.$encryptedBytes = bArr;
        this.$result = t0Var;
        this.$prefs = sharedPreferences;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new d1(this.$cacheFile, this.$encryptedBytes, this.$result, this.$prefs, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        try {
            i4.b.u0(this.$cacheFile, this.$encryptedBytes);
            if (this.$result.f4470b != null) {
                this.$prefs.edit().putString("etag", this.$result.f4470b).apply();
            }
        } catch (Exception unused) {
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((d1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
