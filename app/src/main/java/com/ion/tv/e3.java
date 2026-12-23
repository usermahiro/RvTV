package com.ion.tv;

import android.os.PersistableBundle;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e3 implements ExoMediaDrm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExoMediaDrm f4349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4350b;

    public e3(ExoMediaDrm exoMediaDrm, String str) {
        this.f4349a = exoMediaDrm;
        this.f4350b = str;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void acquire() {
        this.f4349a.acquire();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void closeSession(byte[] bArr) {
        i4.b.p(bArr, "sessionId");
        this.f4349a.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final CryptoConfig createCryptoConfig(byte[] bArr) {
        i4.b.p(bArr, "sessionId");
        CryptoConfig cryptoConfigCreateCryptoConfig = this.f4349a.createCryptoConfig(bArr);
        i4.b.o(cryptoConfigCreateCryptoConfig, "createCryptoConfig(...)");
        return cryptoConfigCreateCryptoConfig;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final int getCryptoType() {
        return this.f4349a.getCryptoType();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final ExoMediaDrm.KeyRequest getKeyRequest(byte[] bArr, List list, int i5, HashMap map) {
        i4.b.p(bArr, "scope");
        String str = this.f4350b;
        if (str.length() > 0) {
            byte[] bytes = android.support.v4.media.session.a.k("{\"kids\":[\"", str, "\"],\"type\":\"temporary\"}").getBytes(kotlin.text.a.f5945a);
            i4.b.o(bytes, "getBytes(...)");
            return new ExoMediaDrm.KeyRequest(bytes, "", 0);
        }
        ExoMediaDrm.KeyRequest keyRequest = this.f4349a.getKeyRequest(bArr, list, i5, map);
        i4.b.m(keyRequest);
        return keyRequest;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final PersistableBundle getMetrics() {
        return this.f4349a.getMetrics();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] getPropertyByteArray(String str) {
        i4.b.p(str, "propertyName");
        byte[] propertyByteArray = this.f4349a.getPropertyByteArray(str);
        i4.b.o(propertyByteArray, "getPropertyByteArray(...)");
        return propertyByteArray;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final String getPropertyString(String str) {
        i4.b.p(str, "propertyName");
        String propertyString = this.f4349a.getPropertyString(str);
        i4.b.o(propertyString, "getPropertyString(...)");
        return propertyString;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        ExoMediaDrm.ProvisionRequest provisionRequest = this.f4349a.getProvisionRequest();
        i4.b.o(provisionRequest, "getProvisionRequest(...)");
        return provisionRequest;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] openSession() {
        byte[] bArrOpenSession = this.f4349a.openSession();
        i4.b.o(bArrOpenSession, "openSession(...)");
        return bArrOpenSession;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        i4.b.p(bArr, "scope");
        i4.b.p(bArr2, "response");
        return this.f4349a.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void provideProvisionResponse(byte[] bArr) {
        i4.b.p(bArr, "response");
        this.f4349a.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final Map queryKeyStatus(byte[] bArr) {
        i4.b.p(bArr, "sessionId");
        Map<String, String> mapQueryKeyStatus = this.f4349a.queryKeyStatus(bArr);
        i4.b.o(mapQueryKeyStatus, "queryKeyStatus(...)");
        return mapQueryKeyStatus;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void release() {
        this.f4349a.release();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final boolean requiresSecureDecoder(byte[] bArr, String str) {
        i4.b.p(bArr, "sessionId");
        i4.b.p(str, "mimeType");
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        i4.b.p(bArr, "sessionId");
        i4.b.p(bArr2, "keySetId");
        this.f4349a.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setOnEventListener(ExoMediaDrm.OnEventListener onEventListener) {
        this.f4349a.setOnEventListener(onEventListener);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setOnExpirationUpdateListener(ExoMediaDrm.OnExpirationUpdateListener onExpirationUpdateListener) {
        this.f4349a.setOnExpirationUpdateListener(onExpirationUpdateListener);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener onKeyStatusChangeListener) {
        this.f4349a.setOnKeyStatusChangeListener(onKeyStatusChangeListener);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setPropertyByteArray(String str, byte[] bArr) {
        i4.b.p(str, "propertyName");
        i4.b.p(bArr, FirebaseAnalytics.Param.VALUE);
        this.f4349a.setPropertyByteArray(str, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public final void setPropertyString(String str, String str2) {
        i4.b.p(str, "propertyName");
        i4.b.p(str2, FirebaseAnalytics.Param.VALUE);
        this.f4349a.setPropertyString(str, str2);
    }
}
