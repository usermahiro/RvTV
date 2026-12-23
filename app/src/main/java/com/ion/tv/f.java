package com.ion.tv;

import android.os.Looper;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class f implements DrmSessionManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DrmSessionManager f4351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4352b;

    public f(DrmSessionManager drmSessionManager, List list) {
        this.f4351a = drmSessionManager;
        this.f4352b = list;
    }

    public static byte[] a(String str) {
        String strReplace = new kotlin.text.o("[^0-9a-fA-F]").replace(str, "");
        int length = strReplace.length();
        byte[] bArr = new byte[length / 2];
        for (int i5 = 0; i5 < length; i5 += 2) {
            bArr[i5 / 2] = (byte) (Character.digit(strReplace.charAt(i5 + 1), 16) + (Character.digit(strReplace.charAt(i5), 16) << 4));
        }
        return bArr;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final DrmSession acquireSession(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        i4.b.p(format, "format");
        return this.f4351a.acquireSession(eventDispatcher, b(format));
    }

    public final Format b(Format format) {
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[1];
        UUID uuid = C.CLEARKEY_UUID;
        List list = this.f4352b;
        int size = list.size();
        int i5 = (size * 16) + 36;
        byte[] bArr = new byte[i5];
        bArr[0] = (byte) (i5 >> 24);
        bArr[1] = (byte) (i5 >> 16);
        bArr[2] = (byte) (i5 >> 8);
        bArr[3] = (byte) i5;
        bArr[4] = 112;
        bArr[5] = 115;
        bArr[6] = 115;
        bArr[7] = 104;
        bArr[8] = 1;
        bArr[9] = 0;
        bArr[10] = 0;
        bArr[11] = 0;
        System.arraycopy(a("1077efecc0b24d02ace33c1e52e2fb4b"), 0, bArr, 12, 16);
        bArr[28] = (byte) (size >> 24);
        bArr[29] = (byte) (size >> 16);
        bArr[30] = (byte) (size >> 8);
        bArr[31] = (byte) size;
        Iterator it = list.iterator();
        int i6 = 32;
        while (it.hasNext()) {
            System.arraycopy(a((String) it.next()), 0, bArr, i6, 16);
            i6 += 16;
        }
        bArr[i6] = 0;
        bArr[i6 + 1] = 0;
        bArr[i6 + 2] = 0;
        bArr[i6 + 3] = 0;
        schemeDataArr[0] = new DrmInitData.SchemeData(uuid, null, MimeTypes.VIDEO_MP4, bArr);
        Format formatBuild = format.buildUpon().setDrmInitData(new DrmInitData(schemeDataArr)).build();
        i4.b.o(formatBuild, "build(...)");
        return formatBuild;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final int getCryptoType(Format format) {
        i4.b.p(format, "format");
        return this.f4351a.getCryptoType(b(format));
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final DrmSessionManager.DrmSessionReference preacquireSession(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
        i4.b.p(format, "format");
        DrmSessionManager.DrmSessionReference drmSessionReferencePreacquireSession = this.f4351a.preacquireSession(eventDispatcher, b(format));
        i4.b.o(drmSessionReferencePreacquireSession, "preacquireSession(...)");
        return drmSessionReferencePreacquireSession;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void prepare() {
        this.f4351a.prepare();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void release() {
        this.f4351a.release();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager
    public final void setPlayer(Looper looper, PlayerId playerId) {
        i4.b.p(looper, "playbackLooper");
        i4.b.p(playerId, "playerId");
        this.f4351a.setPlayer(looper, playerId);
    }
}
