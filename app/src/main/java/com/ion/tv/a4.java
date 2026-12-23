package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends kotlin.jvm.internal.j implements k4.p {
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(SplashActivity splashActivity) {
        super(2);
        this.this$0 = splashActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SplashActivity splashActivity, int i5, String str) {
        i4.b.p(splashActivity, "this$0");
        i4.b.p(str, "$text");
        splashActivity.safeEvaluateJavascript("updateProgress(" + i5 + ", '" + str + "');");
    }

    @Override // k4.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (String) obj2);
        return b4.m.f2622a;
    }

    public final void invoke(int i5, String str) {
        i4.b.p(str, "text");
        SplashActivity splashActivity = this.this$0;
        splashActivity.runOnUiThread(new w3(splashActivity, i5, str, 1));
    }
}
