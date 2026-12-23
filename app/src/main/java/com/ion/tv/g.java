package com.ion.tv;

import android.content.Context;
import android.os.Handler;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.audio.AudioCapabilities;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class g extends DefaultRenderersFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context);
        i4.b.p(context, "context");
        setExtensionRendererMode(1);
        setMediaCodecSelector(m.f4401a);
        setEnableDecoderFallback(true);
    }

    @Override // androidx.media3.exoplayer.DefaultRenderersFactory
    public final void buildAudioRenderers(Context context, int i5, MediaCodecSelector mediaCodecSelector, boolean z5, AudioSink audioSink, Handler handler, AudioRendererEventListener audioRendererEventListener, ArrayList arrayList) {
        i4.b.p(context, "context");
        i4.b.p(mediaCodecSelector, "mediaCodecSelector");
        i4.b.p(audioSink, "audioSink");
        i4.b.p(handler, "eventHandler");
        i4.b.p(audioRendererEventListener, "eventListener");
        i4.b.p(arrayList, "out");
        super.buildAudioRenderers(context, i5, mediaCodecSelector, z5, audioSink, handler, audioRendererEventListener, arrayList);
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (((Renderer) it.next()) instanceof MediaCodecAudioRenderer) {
                break;
            } else {
                i6++;
            }
        }
        int i7 = i6;
        if (i7 >= 0) {
            arrayList.set(i7, new MediaCodecAudioRenderer(context, new d(context), mediaCodecSelector, z5, handler, audioRendererEventListener, audioSink));
        }
    }

    @Override // androidx.media3.exoplayer.DefaultRenderersFactory
    public final AudioSink buildAudioSink(Context context, boolean z5, boolean z6) {
        i4.b.p(context, "context");
        DefaultAudioSink defaultAudioSinkBuild = new DefaultAudioSink.Builder(context).setAudioCapabilities(AudioCapabilities.getCapabilities(context)).setEnableFloatOutput(z5).setEnableAudioTrackPlaybackParams(z6).build();
        i4.b.o(defaultAudioSinkBuild, "build(...)");
        return defaultAudioSinkBuild;
    }

    @Override // androidx.media3.exoplayer.DefaultRenderersFactory
    public final void buildVideoRenderers(Context context, int i5, MediaCodecSelector mediaCodecSelector, boolean z5, Handler handler, VideoRendererEventListener videoRendererEventListener, long j5, ArrayList arrayList) {
        i4.b.p(context, "context");
        i4.b.p(mediaCodecSelector, "mediaCodecSelector");
        i4.b.p(handler, "eventHandler");
        i4.b.p(videoRendererEventListener, "eventListener");
        i4.b.p(arrayList, "out");
        super.buildVideoRenderers(context, i5, mediaCodecSelector, z5, handler, videoRendererEventListener, j5, arrayList);
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (((Renderer) it.next()) instanceof MediaCodecVideoRenderer) {
                break;
            } else {
                i6++;
            }
        }
        int i7 = i6;
        if (i7 >= 0) {
            arrayList.set(i7, new MediaCodecVideoRenderer(context, new d(context), mediaCodecSelector, j5, z5, handler, videoRendererEventListener, 50));
        }
    }
}
