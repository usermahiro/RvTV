package com.ion.tv;

import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;

/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.j implements k4.p {
    public static final l INSTANCE = new l();

    public l() {
        super(2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    @Override // k4.p
    public final Integer invoke(MediaCodecInfo mediaCodecInfo, MediaCodecInfo mediaCodecInfo2) {
        boolean z5;
        String str = mediaCodecInfo.name;
        i4.b.o(str, "name");
        boolean z6 = true;
        if (kotlin.text.x.X0(str, "c2.android.", true)) {
            z5 = true;
        } else {
            String str2 = mediaCodecInfo.name;
            i4.b.o(str2, "name");
            if (kotlin.text.x.X0(str2, "OMX.google.", true)) {
                z5 = true;
            } else {
                String str3 = mediaCodecInfo.name;
                i4.b.o(str3, "name");
                if (kotlin.text.x.w0(str3, "google", true) || !mediaCodecInfo.hardwareAccelerated) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
        }
        String str4 = mediaCodecInfo2.name;
        i4.b.o(str4, "name");
        if (!kotlin.text.x.X0(str4, "c2.android.", true)) {
            String str5 = mediaCodecInfo2.name;
            i4.b.o(str5, "name");
            if (!kotlin.text.x.X0(str5, "OMX.google.", true)) {
                String str6 = mediaCodecInfo2.name;
                i4.b.o(str6, "name");
                if (!kotlin.text.x.X0(str6, "google", true) && mediaCodecInfo2.hardwareAccelerated) {
                    z6 = false;
                }
            }
        }
        return Integer.valueOf(Boolean.compare(z5, z6));
    }
}
