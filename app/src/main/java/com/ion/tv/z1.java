package com.ion.tv;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class z1 extends d4.i implements k4.p {
    final /* synthetic */ String $configUrl;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(MainActivity mainActivity, String str, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.this$0 = mainActivity;
        this.$configUrl = str;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new z1(this.this$0, this.$configUrl, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        String strI;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        for (int i5 = 1; i5 < 3; i5++) {
            try {
                s3 s3Var = this.this$0.sessionManager;
                if (s3Var == null) {
                    i4.b.l0("sessionManager");
                    throw null;
                }
                LinkedHashMap linkedHashMapM = s3Var.m("config");
                okhttp3.a0 a0Var = new okhttp3.a0();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                a0Var.a(10L, timeUnit);
                a0Var.c(10L, timeUnit);
                a0Var.f6675h = false;
                okhttp3.b0 b0Var = new okhttp3.b0(a0Var);
                okhttp3.e0 e0Var = new okhttp3.e0();
                e0Var.e(this.$configUrl);
                for (Map.Entry entry : linkedHashMapM.entrySet()) {
                    e0Var.a((String) entry.getKey(), (String) entry.getValue());
                }
                okhttp3.i0 i0VarExecute = FirebasePerfOkHttpClient.execute(b0Var.a(e0Var.b()));
                okhttp3.k0 k0Var = i0VarExecute.f6782r;
                if (k0Var == null || (strI = k0Var.i()) == null) {
                    strI = "";
                }
                i0VarExecute.close();
                int i6 = i0VarExecute.f6779o;
                if (i6 == 200 && strI.length() > 0) {
                    return strI;
                }
                if (i5 == 1 && i6 == 302) {
                    s3 s3Var2 = this.this$0.sessionManager;
                    if (s3Var2 == null) {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                    s3Var2.g();
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    s3 s3Var3 = this.this$0.sessionManager;
                    if (s3Var3 == null) {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                    s3Var3.j(new x1(countDownLatch));
                    countDownLatch.await(8L, TimeUnit.SECONDS);
                } else if (i5 != 1) {
                    continue;
                } else {
                    s3 s3Var4 = this.this$0.sessionManager;
                    if (s3Var4 == null) {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                    s3Var4.b();
                }
            } catch (Exception e6) {
                e6.getMessage();
                if (i5 == 1) {
                    s3 s3Var5 = this.this$0.sessionManager;
                    if (s3Var5 == null) {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                    s3Var5.g();
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    s3 s3Var6 = this.this$0.sessionManager;
                    if (s3Var6 == null) {
                        i4.b.l0("sessionManager");
                        throw null;
                    }
                    s3Var6.j(new y1(countDownLatch2));
                    countDownLatch2.await(8L, TimeUnit.SECONDS);
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((z1) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
