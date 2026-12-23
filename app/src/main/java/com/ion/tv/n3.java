package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4413c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k4.p f4414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Exception f4415n;

    public /* synthetic */ n3(k4.p pVar, Exception exc, int i5) {
        this.f4413c = i5;
        this.f4414m = pVar;
        this.f4415n = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4413c;
        k4.p pVar = this.f4414m;
        Exception exc = this.f4415n;
        switch (i5) {
            case 0:
                i4.b.p(pVar, "$callback");
                i4.b.p(exc, "$e");
                pVar.invoke(Boolean.FALSE, exc.getMessage());
                break;
            default:
                i4.b.p(exc, "$e");
                pVar.invoke(Boolean.FALSE, exc.getMessage());
                break;
        }
    }
}
