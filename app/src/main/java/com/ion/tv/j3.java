package com.ion.tv;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4379a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f4380b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j3 f4381c = new j3();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile h4 f4382d;

    public static final okhttp3.b0 a(Context context) {
        okhttp3.a0 a0Var = new okhttp3.a0();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a0Var.a(15L, timeUnit);
        a0Var.c(20L, timeUnit);
        i4.b.t(a0Var, context);
        return new okhttp3.b0(a0Var);
    }

    public static h4 b() {
        return f4382d;
    }

    public static void c(h4 h4Var) {
        f4382d = h4Var;
    }
}
