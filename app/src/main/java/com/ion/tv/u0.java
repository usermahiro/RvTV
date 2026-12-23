package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4477a;

    static {
        int[] iArr = new int[s0.values().length];
        try {
            iArr[s0.SCHEDULED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[s0.LIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[s0.PASSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f4477a = iArr;
    }
}
