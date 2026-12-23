package com.ion.tv;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;

/* JADX INFO: loaded from: classes.dex */
public final class h implements DrmSessionManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DrmSessionManager f4359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DrmSessionManager f4360b;

    public h(DefaultDrmSessionManager defaultDrmSessionManager, DefaultDrmSessionManager defaultDrmSessionManager2) {
        this.f4359a = defaultDrmSessionManager;
        this.f4360b = defaultDrmSessionManager2;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final DrmSession acquireSession(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        i4.b.p(format, "format");
        DrmSessionManager drmSessionManager = this.f4359a;
        if (drmSessionManager.getCryptoType(format) != 1) {
            return drmSessionManager.acquireSession(eventDispatcher, format);
        }
        DrmSessionManager drmSessionManager2 = this.f4360b;
        return (drmSessionManager2.getCryptoType(format) != 1 || format.drmInitData == null) ? drmSessionManager2.acquireSession(eventDispatcher, format) : drmSessionManager.acquireSession(eventDispatcher, format);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final int getCryptoType(Format format) {
        i4.b.p(format, "format");
        int cryptoType = this.f4359a.getCryptoType(format);
        if (cryptoType != 1) {
            return cryptoType;
        }
        int cryptoType2 = this.f4360b.getCryptoType(format);
        if (cryptoType2 != 1) {
            return cryptoType2;
        }
        return format.drmInitData == null ? 1 : 2;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void prepare() {
        this.f4359a.prepare();
        this.f4360b.prepare();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void release() {
        this.f4359a.release();
        this.f4360b.release();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void setPlayer(Looper looper, PlayerId playerId) {
        i4.b.p(looper, "playbackLooper");
        i4.b.p(playerId, "playerId");
        this.f4359a.setPlayer(looper, playerId);
        this.f4360b.setPlayer(looper, playerId);
    }
}
