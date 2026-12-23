package com.ion.tv;

import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.google.common.collect.a5;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements MediaCodecSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f4401a = new m();

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
    public final List getDecoderInfos(String str, boolean z5, boolean z6) {
        i4.b.p(str, "mimeType");
        List<MediaCodecInfo> decoderInfos = MediaCodecUtil.getDecoderInfos(str, false, false);
        i4.b.o(decoderInfos, "getDecoderInfos(...)");
        return kotlin.collections.n.T0(decoderInfos, new a5(l.INSTANCE, 1));
    }
}
