package com.ion.tv;

import java.security.KeyStore;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class z2 extends kotlin.jvm.internal.j implements k4.a {
    public static final z2 INSTANCE = new z2();

    public z2() {
        super(0);
    }

    @Override // k4.a
    public final okhttp3.b0 invoke() {
        okhttp3.a0 a0Var = new okhttp3.a0();
        a0Var.b(i2.f.Q(okhttp3.d0.HTTP_2, okhttp3.d0.HTTP_1_1));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a0Var.a(15L, timeUnit);
        a0Var.c(15L, timeUnit);
        a0Var.f6675h = true;
        okhttp3.b0 b0Var = new okhttp3.b0(a0Var);
        okhttp3.a0 a0Var2 = new okhttp3.a0();
        a0Var2.f6668a = b0Var.f6695c;
        a0Var2.f6669b = b0Var.f6696m;
        kotlin.collections.m.L0(b0Var.f6697n, a0Var2.f6670c);
        kotlin.collections.m.L0(b0Var.f6698o, a0Var2.f6671d);
        a0Var2.f6672e = b0Var.f6699p;
        a0Var2.f6673f = b0Var.f6700q;
        a0Var2.f6674g = b0Var.f6701r;
        a0Var2.f6675h = b0Var.f6702s;
        a0Var2.f6676i = b0Var.f6703t;
        a0Var2.f6677j = b0Var.f6704u;
        a0Var2.f6678k = b0Var.f6705v;
        a0Var2.f6679l = b0Var.f6706w;
        a0Var2.f6680m = b0Var.f6707x;
        a0Var2.f6681n = b0Var.f6708y;
        a0Var2.f6682o = b0Var.f6709z;
        a0Var2.f6683p = b0Var.A;
        a0Var2.f6684q = b0Var.B;
        a0Var2.f6685r = b0Var.C;
        a0Var2.f6686s = b0Var.D;
        a0Var2.f6687t = b0Var.E;
        a0Var2.f6688u = b0Var.F;
        a0Var2.f6689v = b0Var.G;
        a0Var2.f6690w = b0Var.H;
        a0Var2.f6691x = b0Var.I;
        a0Var2.f6692y = b0Var.J;
        a0Var2.f6693z = b0Var.K;
        a0Var2.A = b0Var.L;
        a0Var2.B = b0Var.M;
        a0Var2.C = b0Var.N;
        a0Var2.f6669b = new q2.j(10, 60L, timeUnit);
        a0Var2.a(15L, timeUnit);
        a0Var2.c(20L, timeUnit);
        m3.e eVar = c3.f4325j;
        i4.b.p(eVar, "cookieJar");
        a0Var2.f6677j = eVar;
        a0Var2.f6675h = true;
        a0Var2.f6676i = true;
        a0Var2.f6673f = true;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
            sSLContext.init(null, null, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            i4.b.o(socketFactory, "getSocketFactory(...)");
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager trustManager = trustManagerFactory.getTrustManagers()[0];
            i4.b.n(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            a0Var2.d(socketFactory, (X509TrustManager) trustManager);
        } catch (Exception e6) {
            e6.getMessage();
        }
        return new okhttp3.b0(a0Var2);
    }
}
