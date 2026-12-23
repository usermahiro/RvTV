package com.ion.tv;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.j implements k4.l {
    public static final q1 INSTANCE = new q1();

    public q1() {
        super(1);
    }

    public final CharSequence invoke(byte b6) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b6)}, 1));
        i4.b.o(str, "format(...)");
        return str;
    }

    @Override // k4.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
