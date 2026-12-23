package com.ion.tv;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class i extends d4.i implements k4.p {
    final /* synthetic */ Set<String> $targetTvgIds;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, Set<String> set, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$url = str;
        this.$targetTvgIds = set;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new i(this.$url, this.$targetTvgIds, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        okhttp3.k0 k0Var;
        InputStream inputStreamZ;
        b4.m mVar = b4.m.f2622a;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        try {
            okhttp3.b0 b0Var = new okhttp3.b0(new okhttp3.a0());
            okhttp3.e0 e0Var = new okhttp3.e0();
            e0Var.e(this.$url);
            e0Var.c("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/100.0.0.0 Safari/537.36");
            okhttp3.i0 i0VarExecute = FirebasePerfOkHttpClient.execute(b0Var.a(e0Var.b()));
            if (i0VarExecute.k() && (k0Var = i0VarExecute.f6782r) != null && (inputStreamZ = ((okhttp3.j0) k0Var).f6883n.z()) != null) {
                String strI = okhttp3.i0.i(i0VarExecute, "Content-Encoding");
                if (kotlin.text.x.z0(this.$url, ".gz", true) || kotlin.text.x.A0("gzip", strI)) {
                    inputStreamZ = new GZIPInputStream(inputStreamZ);
                }
                Set<String> set = this.$targetTvgIds;
                ArrayList arrayList = new ArrayList(kotlin.collections.k.w0(set));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                    i4.b.o(lowerCase, "toLowerCase(...)");
                    arrayList.add(lowerCase);
                }
                j.a(inputStreamZ, kotlin.collections.n.Z0(arrayList));
                inputStreamZ.close();
                j.f4374a.size();
            }
        } catch (Exception unused) {
        }
        return mVar;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((i) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
