package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class g3 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.h f4357b;

    public /* synthetic */ g3(int i5, kotlin.coroutines.h hVar) {
        this.f4356a = i5;
        this.f4357b = hVar;
    }

    @Override // u2.e
    public final void onComplete(u2.j jVar) {
        kotlinx.coroutines.g gVar;
        Object objW;
        int i5 = this.f4356a;
        kotlin.coroutines.h hVar = this.f4357b;
        switch (i5) {
            case 0:
                i4.b.p(jVar, "task");
                hVar.resumeWith(b4.i.m6constructorimpl(Boolean.valueOf(jVar.isSuccessful())));
                break;
            default:
                Exception exception = jVar.getException();
                if (exception != null) {
                    gVar = (kotlinx.coroutines.g) hVar;
                    objW = i2.f.w(exception);
                } else if (jVar.isCanceled()) {
                    ((kotlinx.coroutines.g) hVar).g(null);
                } else {
                    gVar = (kotlinx.coroutines.g) hVar;
                    objW = jVar.getResult();
                }
                gVar.resumeWith(b4.i.m6constructorimpl(objW));
                break;
        }
    }
}
