package com.ion.tv;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.j implements k4.l {
    public static final v0 INSTANCE = new v0();

    public v0() {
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
