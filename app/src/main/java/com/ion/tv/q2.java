package com.ion.tv;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class q2 extends d4.i implements k4.p {
    final /* synthetic */ o $channel;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(o oVar, MainActivity mainActivity, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$channel = oVar;
        this.this$0 = mainActivity;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new q2(this.$channel, this.this$0, hVar);
    }

    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        b4.f fVar;
        Object next;
        String strI;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        int size = this.$channel.f4432q.size();
        for (int i5 = 0; i5 < size; i5++) {
            o oVar = this.$channel;
            if (i5 != oVar.f4433r) {
                String str = ((i4) oVar.f4432q.get(i5)).f4367b;
                if ((kotlin.text.x.w0(str, ".mpd", true) || kotlin.text.x.w0(str, "manifest.mpd", true)) && ((fVar = (b4.f) c3.f4323h.get(str)) == null || System.currentTimeMillis() - ((Number) fVar.getFirst()).longValue() >= 8000)) {
                    try {
                        okhttp3.b0 b0VarBuildPermissiveMediaClient = this.this$0.buildPermissiveMediaClient();
                        okhttp3.e0 e0Var = new okhttp3.e0();
                        e0Var.e(str);
                        e0Var.c("User-Agent", MainActivity.BROWSER_USER_AGENT);
                        Iterator it = this.this$0.refererMap.entrySet().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!kotlin.text.x.w0(str, (CharSequence) ((Map.Entry) next).getKey(), true));
                        Map.Entry entry = (Map.Entry) next;
                        String str2 = entry != null ? (String) entry.getValue() : null;
                        if (str2 != null) {
                            e0Var.c("Referer", str2);
                            e0Var.c("Origin", kotlin.text.x.g1(str2, '/'));
                        }
                        okhttp3.i0 i0VarExecute = FirebasePerfOkHttpClient.execute(b0VarBuildPermissiveMediaClient.a(e0Var.b()));
                        if (i0VarExecute.k()) {
                            okhttp3.k0 k0Var = i0VarExecute.f6782r;
                            if (k0Var == null || (strI = k0Var.i()) == null) {
                                strI = "";
                            }
                            if (strI.length() > 0) {
                                c3.f4323h.put(str, new b4.f(new Long(System.currentTimeMillis()), strI));
                                kotlin.text.y.j1(50, str);
                            }
                        }
                        i0VarExecute.close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return b4.m.f2622a;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((q2) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
