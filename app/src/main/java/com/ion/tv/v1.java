package com.ion.tv;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class v1 extends kotlin.jvm.internal.j implements k4.a {
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(MainActivity mainActivity) {
        super(0);
        this.this$0 = mainActivity;
    }

    @Override // k4.a
    public final Boolean invoke() {
        boolean z5;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z6 = false;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.this$0.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            z5 = true;
            if (displayMetrics.widthPixels < 3840 && displayMetrics.heightPixels < 2160) {
                MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
                i4.b.o(codecInfos, "getCodecInfos(...)");
                boolean z7 = false;
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    try {
                        if (!mediaCodecInfo.isEncoder()) {
                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                            i4.b.o(supportedTypes, "getSupportedTypes(...)");
                            for (String str : supportedTypes) {
                                i4.b.m(str);
                                if (kotlin.text.x.X0(str, "video/", false) && (videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities()) != null && videoCapabilities.isSizeSupported(3840, 2160)) {
                                    z7 = true;
                                    break;
                                }
                            }
                            if (z7) {
                                break;
                            }
                        }
                    } catch (Exception unused) {
                        z6 = z7;
                        z5 = z6;
                    }
                }
                z5 = z7;
            }
        } catch (Exception unused2) {
        }
        return Boolean.valueOf(z5);
    }
}
