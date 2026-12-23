package com.ion.tv;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class r1 extends kotlin.jvm.internal.j implements k4.p {
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(MainActivity mainActivity) {
        super(2);
        this.this$0 = mainActivity;
    }

    @Override // k4.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Boolean) obj).booleanValue(), (String) obj2);
        return b4.m.f2622a;
    }

    public final void invoke(boolean z5, String str) {
        int size = this.this$0.allChannels.size();
        int i5 = this.this$0.selChanIdx;
        o oVar = (i5 < 0 || i5 >= size) ? null : (o) this.this$0.allChannels.get(this.this$0.selChanIdx);
        if (oVar != null) {
            oVar.f4429n = "";
            MainActivity.playChannel$default(this.this$0, oVar, 0, true, 2, null);
        }
    }
}
