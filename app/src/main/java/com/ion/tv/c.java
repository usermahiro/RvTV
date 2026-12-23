package com.ion.tv;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class c implements MediaCodecAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodecAdapter f4318a;

    public c(MediaCodecAdapter mediaCodecAdapter) {
        this.f4318a = mediaCodecAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    public static void a(ByteBuffer byteBuffer, int i5, CryptoInfo cryptoInfo, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int iIntValue;
        int iIntValue2;
        int i6;
        int i7;
        byte[] bArr2 = cryptoInfo.iv;
        if (bArr2 == null) {
            return;
        }
        int i8 = 16;
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArrCopyOf));
        int i9 = 0;
        try {
            Field declaredField = CryptoInfo.class.getDeclaredField("patternHolder");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(cryptoInfo);
            if (obj != null) {
                Field declaredField2 = obj.getClass().getDeclaredField("pattern");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                if (obj2 != null) {
                    Method method = obj2.getClass().getMethod("getEncryptBlocks", new Class[0]);
                    Method method2 = obj2.getClass().getMethod("getSkipBlocks", new Class[0]);
                    Object objInvoke = method.invoke(obj2, new Object[0]);
                    Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                    iIntValue2 = num != null ? num.intValue() : 0;
                    Object objInvoke2 = method2.invoke(obj2, new Object[0]);
                    Integer num2 = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
                    iIntValue = num2 != null ? num2.intValue() : 0;
                } else {
                    iIntValue = 0;
                    iIntValue2 = 0;
                }
            } else {
                iIntValue = 0;
                iIntValue2 = 0;
            }
        } catch (Exception unused) {
        }
        int i10 = iIntValue2 * 16;
        int i11 = iIntValue * 16;
        boolean z5 = iIntValue2 > 0 && iIntValue > 0;
        int i12 = cryptoInfo.numSubSamples;
        int i13 = i5;
        int i14 = 0;
        while (i14 < i12) {
            int[] iArr = cryptoInfo.numBytesOfClearData;
            if (iArr == null || i14 >= iArr.length) {
                i6 = i9;
            } else {
                i4.b.m(iArr);
                i6 = iArr[i14];
            }
            int[] iArr2 = cryptoInfo.numBytesOfEncryptedData;
            if (iArr2 == null || i14 >= iArr2.length) {
                i7 = i9;
            } else {
                i4.b.m(iArr2);
                i7 = iArr2[i14];
            }
            i13 += i6;
            if (i7 > 0) {
                if (z5) {
                    int i15 = i13;
                    int i16 = i7;
                    while (i16 > 0) {
                        int iMin = Math.min(i16, i10);
                        int i17 = (iMin / 16) * i8;
                        if (i17 > 0) {
                            byte[] bArr3 = new byte[i17];
                            byteBuffer.position(i15);
                            byteBuffer.get(bArr3);
                            byte[] bArrUpdate = cipher.update(bArr3);
                            if (bArrUpdate != null && bArrUpdate.length == i17) {
                                byteBuffer.position(i15);
                                byteBuffer.put(bArrUpdate);
                            }
                        }
                        i15 += iMin;
                        i16 -= iMin;
                        if (i16 > 0) {
                            int iMin2 = Math.min(i16, i11);
                            i15 += iMin2;
                            i16 -= iMin2;
                        }
                        i8 = 16;
                    }
                } else {
                    int i18 = (i7 / 16) * i8;
                    if (i18 > 0) {
                        byte[] bArr4 = new byte[i18];
                        byteBuffer.position(i13);
                        byteBuffer.get(bArr4);
                        byte[] bArrUpdate2 = cipher.update(bArr4);
                        if (bArrUpdate2 != null && bArrUpdate2.length == i18) {
                            byteBuffer.position(i13);
                            byteBuffer.put(bArrUpdate2);
                        }
                    }
                }
                i13 += i7;
            }
            i14++;
            i8 = 16;
            i9 = 0;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int dequeueInputBufferIndex() {
        return this.f4318a.dequeueInputBufferIndex();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        i4.b.p(bufferInfo, "bufferInfo");
        return this.f4318a.dequeueOutputBufferIndex(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void detachOutputSurface() {
        this.f4318a.detachOutputSurface();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void flush() {
        try {
            this.f4318a.flush();
        } catch (IllegalStateException unused) {
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer getInputBuffer(int i5) {
        return this.f4318a.getInputBuffer(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final PersistableBundle getMetrics() {
        PersistableBundle metrics = this.f4318a.getMetrics();
        i4.b.o(metrics, "getMetrics(...)");
        return metrics;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer getOutputBuffer(int i5) {
        return this.f4318a.getOutputBuffer(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final MediaFormat getOutputFormat() {
        MediaFormat outputFormat = this.f4318a.getOutputFormat();
        i4.b.o(outputFormat, "getOutputFormat(...)");
        return outputFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final boolean needsReconfiguration() {
        return this.f4318a.needsReconfiguration();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void queueInputBuffer(int i5, int i6, int i7, long j5, int i8) {
        this.f4318a.queueInputBuffer(i5, i6, i7, j5, i8);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:83:0x0142  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void queueSecureInputBuffer(int i5, int i6, CryptoInfo cryptoInfo, long j5, int i7) {
        String str;
        Object next;
        b4.f fVar;
        String str2;
        int i8;
        i4.b.p(cryptoInfo, "info");
        if (cryptoInfo.mode == 2) {
            MainActivity.Companion.getClass();
            b4.f fVar2 = MainActivity.activeClearKey;
            byte[] bArr = null;
            int i9 = 0;
            if (fVar2 == null || (str = (String) fVar2.getSecond()) == null) {
                byte[] bArr2 = cryptoInfo.key;
                if (bArr2 == null) {
                    str = null;
                } else if (!(bArr2.length == 0)) {
                    i4.b.m(bArr2);
                    String strC0 = kotlin.collections.k.C0(bArr2, "", b.INSTANCE);
                    b4.f fVar3 = (b4.f) MainActivity.dynamicClearKeyMap.get(strC0);
                    if (fVar3 == null || (str2 = (String) fVar3.getSecond()) == null) {
                        Set setEntrySet = MainActivity.dynamicClearKeyMap.entrySet();
                        i4.b.o(setEntrySet, "<get-entries>(...)");
                        Iterator it = setEntrySet.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!kotlin.text.x.A0((String) ((b4.f) ((Map.Entry) next).getValue()).getFirst(), strC0));
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null || (fVar = (b4.f) entry.getValue()) == null) {
                            str = null;
                        } else {
                            str = (String) fVar.getSecond();
                        }
                    } else {
                        str = str2;
                    }
                } else {
                    str = null;
                }
                if (str == null) {
                    MainActivity.Companion.getClass();
                    Collection collectionValues = MainActivity.dynamicClearKeyMap.values();
                    i4.b.o(collectionValues, "<get-values>(...)");
                    b4.f fVar4 = (b4.f) kotlin.collections.n.P0(collectionValues);
                    str = fVar4 != null ? (String) fVar4.getSecond() : null;
                }
            }
            if (str != null && str.length() != 0 && str.length() == 32) {
                try {
                    byte[] bArr3 = new byte[16];
                    for (int i10 = 0; i10 < 16; i10++) {
                        int i11 = i10 * 2;
                        String strSubstring = str.substring(i11, i11 + 2);
                        i4.b.o(strSubstring, "substring(...)");
                        i4.b.q(16);
                        bArr3[i10] = (byte) Integer.parseInt(strSubstring, 16);
                    }
                    bArr = bArr3;
                } catch (Exception unused) {
                }
            }
            if (bArr != null && bArr.length == 16) {
                try {
                    try {
                        ByteBuffer inputBuffer = this.f4318a.getInputBuffer(i5);
                        if (inputBuffer != null) {
                            try {
                                a(inputBuffer, i6, cryptoInfo, bArr);
                            } catch (Exception e6) {
                                e = e6;
                                e.getMessage();
                                this.f4318a.queueSecureInputBuffer(i5, i6, cryptoInfo, j5, i7);
                            }
                        }
                        int[] iArr = cryptoInfo.numBytesOfClearData;
                        if (iArr != null) {
                            i8 = 0;
                            for (int i12 : iArr) {
                                i8 += i12;
                            }
                        } else {
                            i8 = 0;
                        }
                        int[] iArr2 = cryptoInfo.numBytesOfEncryptedData;
                        if (iArr2 != null) {
                            int length = iArr2.length;
                            int i13 = 0;
                            while (i9 < length) {
                                i13 += iArr2[i9];
                                i9++;
                            }
                            i9 = i13;
                        }
                        this.f4318a.queueInputBuffer(i5, i6, i8 + i9, j5, i7);
                        return;
                    } catch (Exception e7) {
                        e = e7;
                        e.getMessage();
                        this.f4318a.queueSecureInputBuffer(i5, i6, cryptoInfo, j5, i7);
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            }
        }
        this.f4318a.queueSecureInputBuffer(i5, i6, cryptoInfo, j5, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void release() {
        this.f4318a.release();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void releaseOutputBuffer(int i5, long j5) {
        this.f4318a.releaseOutputBuffer(i5, j5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void setOnFrameRenderedListener(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        i4.b.p(onFrameRenderedListener, "listener");
        i4.b.p(handler, "handler");
        this.f4318a.setOnFrameRenderedListener(onFrameRenderedListener, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void setOutputSurface(Surface surface) {
        i4.b.p(surface, "surface");
        this.f4318a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void setParameters(Bundle bundle) {
        i4.b.p(bundle, "params");
        this.f4318a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void setVideoScalingMode(int i5) {
        this.f4318a.setVideoScalingMode(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void releaseOutputBuffer(int i5, boolean z5) {
        this.f4318a.releaseOutputBuffer(i5, z5);
    }
}
