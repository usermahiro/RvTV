package com.ion.tv;

import android.content.Context;
import androidx.media3.exoplayer.mediacodec.DefaultMediaCodecAdapterFactory;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class d implements MediaCodecAdapter.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodecAdapter.Factory f4336a;

    public d(Context context) {
        DefaultMediaCodecAdapterFactory defaultMediaCodecAdapterFactory = new DefaultMediaCodecAdapterFactory(context);
        i4.b.p(context, "context");
        this.f4336a = defaultMediaCodecAdapterFactory;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    public final MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration configuration) {
        MediaCodecAdapter.Factory factory = this.f4336a;
        i4.b.p(configuration, "configuration");
        try {
            String str = configuration.format.sampleMimeType;
            if (str != null) {
                kotlin.text.x.X0(str, "audio/", false);
            }
            MediaCodecAdapter mediaCodecAdapterCreateAdapter = factory.createAdapter(configuration);
            i4.b.o(mediaCodecAdapterCreateAdapter, "createAdapter(...)");
            MainActivity.Companion.getClass();
            return (MainActivity.activeClearKey != null || (MainActivity.dynamicClearKeyMap.isEmpty() ^ true)) ? new c(mediaCodecAdapterCreateAdapter) : mediaCodecAdapterCreateAdapter;
        } catch (Throwable th) {
            th.getMessage();
            MediaCodecAdapter mediaCodecAdapterCreateAdapter2 = factory.createAdapter(configuration);
            i4.b.m(mediaCodecAdapterCreateAdapter2);
            return mediaCodecAdapterCreateAdapter2;
        }
    }
}
