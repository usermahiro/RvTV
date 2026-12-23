package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4406c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k4.p f4407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f4408n;

    public /* synthetic */ m3(k4.p pVar, String str, int i5) {
        this.f4406c = i5;
        this.f4407m = pVar;
        this.f4408n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f4406c;
        String str = this.f4408n;
        k4.p pVar = this.f4407m;
        switch (i5) {
            case 0:
                i4.b.p(pVar, "$callback");
                pVar.invoke(Boolean.TRUE, str);
                break;
            case 1:
                i4.b.p(pVar, "$callback");
                pVar.invoke(Boolean.FALSE, str);
                break;
            default:
                pVar.invoke(Boolean.TRUE, str);
                break;
        }
    }
}
