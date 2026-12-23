package com.ion.tv;

import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.MediaDrmCallback;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class t1 implements MediaDrmCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4472a;

    public t1(MainActivity mainActivity) {
        this.f4472a = mainActivity;
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] executeKeyRequest(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        MainActivity mainActivity;
        i4.b.p(uuid, "uuid");
        i4.b.p(keyRequest, "request");
        byte[] data = keyRequest.getData();
        i4.b.o(data, "getData(...)");
        Charset charset = StandardCharsets.UTF_8;
        i4.b.o(charset, "UTF_8");
        String str = new String(data, charset);
        ArrayList arrayList = new ArrayList();
        kotlin.text.e eVarFind$default = kotlin.text.o.find$default(new kotlin.text.o("\"kids\"\\s*:\\s*\\[([^\\]]+)\\]", kotlin.text.p.IGNORE_CASE), str, 0, 2, null);
        if (eVarFind$default != null) {
            Matcher matcher = Pattern.compile("\"([A-Za-z0-9_=/+-]+)\"").matcher((String) ((kotlin.text.f) ((kotlin.text.g) eVarFind$default).a()).get(1));
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup != null) {
                    arrayList.add(strGroup);
                }
            }
        }
        if (arrayList.isEmpty()) {
            Matcher matcher2 = Pattern.compile("\"([A-Za-z0-9_=/+-]+)\"").matcher(str);
            while (matcher2.find()) {
                String strGroup2 = matcher2.group(1);
                if (strGroup2 != null && !i4.b.b(strGroup2, "kids") && !i4.b.b(strGroup2, "type") && !i4.b.b(strGroup2, "temporary")) {
                    arrayList.add(strGroup2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mainActivity = this.f4472a;
            if (!zHasNext) {
                break;
            }
            String str2 = (String) it.next();
            String strBase64UrlToHex = mainActivity.base64UrlToHex(str2);
            if (strBase64UrlToHex.length() != 0) {
                MainActivity.Companion.getClass();
                b4.f fVar = (b4.f) MainActivity.dynamicClearKeyMap.get(strBase64UrlToHex);
                if (fVar == null) {
                    Iterator it2 = MainActivity.dynamicClearKeyMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        b4.f fVar2 = (b4.f) ((Map.Entry) it2.next()).getValue();
                        if (kotlin.text.x.A0((String) fVar2.getFirst(), strBase64UrlToHex)) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar != null) {
                    arrayList2.add("{\"kty\":\"oct\",\"k\":\"" + mainActivity.hexToBase64Url((String) fVar.getSecond()) + "\",\"kid\":\"" + str2 + "\"}");
                    kotlin.text.y.i1(8, strBase64UrlToHex);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            String strM = android.support.v4.media.session.a.m(new StringBuilder("{\"keys\":["), kotlin.collections.n.S0(arrayList2, ",", null, null, null, 62), "],\"type\":\"temporary\"}");
            Charset charset2 = StandardCharsets.UTF_8;
            i4.b.o(charset2, "UTF_8");
            byte[] bytes = strM.getBytes(charset2);
            i4.b.o(bytes, "getBytes(...)");
            return bytes;
        }
        MainActivity.Companion.getClass();
        b4.f fVar3 = MainActivity.activeClearKey;
        if (fVar3 == null) {
            return new byte[0];
        }
        String strHexToBase64Url = mainActivity.hexToBase64Url((String) fVar3.component2());
        String strHexToBase64Url2 = mainActivity.hexToBase64Url((String) fVar3.getFirst());
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("{\"kty\":\"oct\",\"k\":\"" + strHexToBase64Url + "\",\"kid\":\"" + strHexToBase64Url2 + "\"}");
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add("{\"kty\":\"oct\",\"k\":\"" + strHexToBase64Url + "\",\"kid\":\"" + ((String) it3.next()) + "\"}");
        }
        String strM2 = android.support.v4.media.session.a.m(new StringBuilder("{\"keys\":["), kotlin.collections.n.S0(arrayList3, ",", null, null, null, 62), "],\"type\":\"temporary\"}");
        Charset charset3 = StandardCharsets.UTF_8;
        i4.b.o(charset3, "UTF_8");
        byte[] bytes2 = strM2.getBytes(charset3);
        i4.b.o(bytes2, "getBytes(...)");
        return bytes2;
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public final byte[] executeProvisionRequest(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        i4.b.p(uuid, "uuid");
        i4.b.p(provisionRequest, "request");
        throw new UnsupportedOperationException();
    }
}
