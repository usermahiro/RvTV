package com.ion.tv;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.j implements k4.l {
    public static final o3 INSTANCE = new o3();

    public o3() {
        super(1);
    }

    public final CharSequence invoke(byte b6) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b6)}, 1));
        i4.b.o(str, "format(...)");
        return str;
    }

    @Override // k4.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
