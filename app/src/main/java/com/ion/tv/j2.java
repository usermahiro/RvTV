package com.ion.tv;

import android.net.Uri;
import android.util.Base64;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class j2 extends d4.i implements k4.p {
    final /* synthetic */ String $m3uContent;
    final /* synthetic */ List<o> $parsedChannels;
    final /* synthetic */ Map<String, b4.f> $parsedClearKeyMap;
    final /* synthetic */ Set<String> $parsedEpgUrls;
    final /* synthetic */ LinkedHashSet<String> $parsedUniqueCategories;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(String str, MainActivity mainActivity, Set<String> set, LinkedHashSet<String> linkedHashSet, Map<String, b4.f> map, List<o> list, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$m3uContent = str;
        this.this$0 = mainActivity;
        this.$parsedEpgUrls = set;
        this.$parsedUniqueCategories = linkedHashSet;
        this.$parsedClearKeyMap = map;
        this.$parsedChannels = list;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new j2(this.$m3uContent, this.this$0, this.$parsedEpgUrls, this.$parsedUniqueCategories, this.$parsedClearKeyMap, this.$parsedChannels, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:277:0x0674 A[PHI: r8 r9 r11 r14 r17 r21
      0x0674: PHI (r8v13 java.lang.String) = (r8v12 java.lang.String), (r4v6 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r9v19 java.lang.String) = (r9v18 java.lang.String), (r9v38 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r11v11 java.lang.String) = (r11v10 java.lang.String), (r11v24 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r14v12 java.lang.String) = (r14v11 java.lang.String), (r14v14 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r17v4 java.lang.String) = (r17v3 java.lang.String), (r17v6 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r21v10 java.lang.String) = (r21v9 java.lang.String), (r21v18 java.lang.String) binds: [B:283:0x068a, B:271:0x0661] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:284:0x068c A[Catch: Exception -> 0x06ba, TryCatch #14 {Exception -> 0x06ba, blocks: (B:282:0x0686, B:284:0x068c, B:286:0x0694, B:288:0x06a4), top: B:363:0x0686 }] */
    /* JADX WARN: Code duplicated, block: B:286:0x0694 A[Catch: Exception -> 0x06ba, TryCatch #14 {Exception -> 0x06ba, blocks: (B:282:0x0686, B:284:0x068c, B:286:0x0694, B:288:0x06a4), top: B:363:0x0686 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x06a4 A[Catch: Exception -> 0x06ba, TRY_LEAVE, TryCatch #14 {Exception -> 0x06ba, blocks: (B:282:0x0686, B:284:0x068c, B:286:0x0694, B:288:0x06a4), top: B:363:0x0686 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:309:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:311:0x0702  */
    /* JADX WARN: Code duplicated, block: B:316:0x073f  */
    /* JADX WARN: Code duplicated, block: B:318:0x074e  */
    /* JADX WARN: Code duplicated, block: B:327:0x076a  */
    /* JADX WARN: Code duplicated, block: B:328:0x0770  */
    /* JADX WARN: Code duplicated, block: B:396:0x075a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0765 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0739 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x06c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x06be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x02ee  */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0390, code lost:
    
        if (r9.equals("http-referer") == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0397, code lost:
    
        if (r9.equals("http-referrer") == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x039b, code lost:
    
        r6 = "Referer";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // d4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        String string;
        String str;
        BufferedReader bufferedReader;
        kotlin.jvm.internal.t tVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        s3 s3Var;
        CountDownLatch countDownLatch;
        s3 s3Var2;
        String str9;
        String str10;
        String strI;
        String str11;
        String cleanChannelName;
        String sourceName;
        MainActivity mainActivity;
        i4 i4Var;
        MainActivity mainActivity2;
        Iterator<T> it;
        Object next;
        o oVar;
        o oVar2;
        String str12;
        String str13;
        String string2;
        String str14;
        String str15 = RemoteSettings.FORWARD_SLASH_STRING;
        String str16 = "_";
        String str17 = "+";
        String str18 = "-";
        String str19 = "decode(...)";
        String str20 = "getString(...)";
        String str21 = "sessionManager";
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2.f.m0(obj);
        BufferedReader bufferedReader2 = new BufferedReader(new StringReader(this.$m3uContent));
        kotlin.jvm.internal.t tVar2 = new kotlin.jvm.internal.t();
        while (true) {
            o oVar3 = null;
            while (true) {
                String line = bufferedReader2.readLine();
                tVar2.element = line;
                if (line == null) {
                    return b4.m.f2622a;
                }
                string = kotlin.text.x.f1(line).toString();
                if (kotlin.text.x.X0(string, "#EXTM3U", false)) {
                    String strExtractAttribute = this.this$0.extractAttribute(string, "x-tvg-url");
                    if (strExtractAttribute.length() == 0) {
                        strExtractAttribute = this.this$0.extractAttribute(string, "url-tvg");
                    }
                    if (strExtractAttribute.length() > 0) {
                        Iterator it2 = kotlin.text.x.V0(strExtractAttribute, new String[]{","}, 0, 6).iterator();
                        while (it2.hasNext()) {
                            String string3 = kotlin.text.x.f1((String) it2.next()).toString();
                            if (string3.length() > 0) {
                                this.$parsedEpgUrls.add(string3);
                            }
                        }
                    }
                    str = str15;
                    str16 = str16;
                    str18 = str18;
                    str20 = str20;
                    str21 = str21;
                    bufferedReader = bufferedReader2;
                    tVar = tVar2;
                    str2 = str19;
                } else if (kotlin.text.x.X0(string, "#EXTINF:", false)) {
                    String string4 = kotlin.text.x.f1(kotlin.text.x.c1(string)).toString();
                    String strExtractAttribute2 = this.this$0.extractAttribute(string, "tvg-name");
                    if (strExtractAttribute2.length() == 0) {
                        strExtractAttribute2 = kotlin.text.x.f1(kotlin.text.x.d1(string4, " |")).toString();
                    }
                    String str22 = strExtractAttribute2;
                    String strExtractAttribute3 = this.this$0.extractAttribute(string, "tvg-id");
                    String str23 = strExtractAttribute3.length() == 0 ? str22 : strExtractAttribute3;
                    String strExtractAttribute4 = this.this$0.extractAttribute(string, "tvg-url");
                    if (strExtractAttribute4.length() == 0) {
                        strExtractAttribute4 = this.this$0.extractAttribute(string, "epg-url");
                    }
                    if (strExtractAttribute4.length() > 0) {
                        this.$parsedEpgUrls.add(kotlin.text.x.f1(strExtractAttribute4).toString());
                        kotlin.text.x.f1(strExtractAttribute4).toString();
                    }
                    String strExtractAttribute5 = this.this$0.extractAttribute(string, "tvg-logo");
                    String strExtractAttribute6 = this.this$0.extractAttribute(string, "group-title");
                    if (strExtractAttribute6.length() == 0) {
                        strExtractAttribute6 = "Lainnya";
                    }
                    String strExtractAttribute7 = this.this$0.extractAttribute(string, "event-name");
                    String strExtractAttribute8 = this.this$0.extractAttribute(string, "event-time");
                    String strExtractAttribute9 = this.this$0.extractAttribute(string, "event-duration");
                    String strExtractAttribute10 = this.this$0.extractAttribute(string, "server");
                    String strExtractAttribute11 = this.this$0.extractAttribute(string, "tvg-rec");
                    this.$parsedUniqueCategories.add(strExtractAttribute6);
                    oVar3 = new o(str22, "", strExtractAttribute5, strExtractAttribute6, str23, strExtractAttribute7, strExtractAttribute8, strExtractAttribute9, string4, strExtractAttribute10, strExtractAttribute11, 244736);
                } else {
                    if (!kotlin.text.x.X0(string, "#KODIPROP:", false)) {
                        bufferedReader = bufferedReader2;
                        tVar = tVar2;
                        if (!kotlin.text.x.X0(string, "#EXTVLCOPT:", false)) {
                            str3 = str15;
                            str4 = str19;
                            if (kotlin.text.x.X0(string, "#EXTHTTP:", false)) {
                                if (oVar3 != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(kotlin.text.x.f1(kotlin.text.x.a1(string, "#EXTHTTP:")).toString());
                                        Iterator<String> itKeys = jSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next2 = itKeys.next();
                                            String strOptString = jSONObject.optString(next2);
                                            i4.b.m(next2);
                                            if (next2.length() > 0) {
                                                i4.b.m(strOptString);
                                                if (strOptString.length() > 0) {
                                                    oVar3.f4431p.put(next2, strOptString);
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    } catch (Exception e6) {
                                        e6.getMessage();
                                    }
                                }
                            } else if (string.length() > 0 && !kotlin.text.x.X0(string, "#", false) && oVar3 != null) {
                            }
                        } else if (oVar3 != null) {
                            List listV0 = kotlin.text.x.V0(kotlin.text.x.f1(kotlin.text.x.a1(string, "#EXTVLCOPT:")).toString(), new String[]{"="}, 2, 2);
                            if (listV0.size() == 2) {
                                String lowerCase = kotlin.text.x.f1((String) listV0.get(0)).toString().toLowerCase(Locale.ROOT);
                                i4.b.o(lowerCase, "toLowerCase(...)");
                                String string5 = kotlin.text.x.f1((String) listV0.get(1)).toString();
                                str4 = str19;
                                switch (lowerCase.hashCode()) {
                                    case -1813365528:
                                        if (lowerCase.equals("http-user-agent")) {
                                            str14 = "http-user-agent=";
                                            string5 = kotlin.text.x.f1(kotlin.text.x.O0(str14, string5)).toString();
                                            break;
                                        }
                                        break;
                                    case -1636692028:
                                        if (lowerCase.equals("http-referrer")) {
                                            string5 = kotlin.text.x.O0("http-referrer=", string5);
                                            str14 = "http-referer=";
                                            string5 = kotlin.text.x.f1(kotlin.text.x.O0(str14, string5)).toString();
                                            break;
                                        }
                                        break;
                                    case -1438270232:
                                        if (lowerCase.equals("http-referer")) {
                                            string5 = kotlin.text.x.O0("http-referrer=", string5);
                                            str14 = "http-referer=";
                                            string5 = kotlin.text.x.f1(kotlin.text.x.O0(str14, string5)).toString();
                                            break;
                                        }
                                        break;
                                    case -881966263:
                                        if (lowerCase.equals("http-cookie")) {
                                            str14 = "http-cookie=";
                                            string5 = kotlin.text.x.f1(kotlin.text.x.O0(str14, string5)).toString();
                                            break;
                                        }
                                        break;
                                    case -535828469:
                                        if (lowerCase.equals("http-origin")) {
                                            str14 = "http-origin=";
                                            string5 = kotlin.text.x.f1(kotlin.text.x.O0(str14, string5)).toString();
                                            break;
                                        }
                                        break;
                                }
                                int iHashCode = lowerCase.hashCode();
                                str3 = str15;
                                Map map = oVar3.f4431p;
                                switch (iHashCode) {
                                    case -1813365528:
                                        if (lowerCase.equals("http-user-agent")) {
                                            string2 = "User-Agent";
                                            map.put(string2, string5);
                                        }
                                        break;
                                    case -1636692028:
                                        break;
                                    case -1438270232:
                                        break;
                                    case -950669843:
                                        if (lowerCase.equals("http-accept")) {
                                            string2 = "Accept";
                                            map.put(string2, string5);
                                        }
                                        break;
                                    case -881966263:
                                        if (lowerCase.equals("http-cookie")) {
                                            string2 = "Cookie";
                                            map.put(string2, string5);
                                        }
                                        break;
                                    case -748479630:
                                        if (lowerCase.equals("http-header")) {
                                            List listV1 = kotlin.text.x.V0(string5, new String[]{":"}, 2, 2);
                                            if (listV1.size() == 2) {
                                                string2 = kotlin.text.x.f1((String) listV1.get(0)).toString();
                                                string5 = kotlin.text.x.f1((String) listV1.get(1)).toString();
                                                map.put(string2, string5);
                                            }
                                        }
                                        break;
                                    case -535828469:
                                        if (lowerCase.equals("http-origin")) {
                                            string2 = "Origin";
                                            map.put(string2, string5);
                                        }
                                        break;
                                    case 1219607875:
                                        if (lowerCase.equals("http-connection")) {
                                            string2 = "Connection";
                                            map.put(string2, string5);
                                        }
                                        break;
                                    case 2111603512:
                                        if (lowerCase.equals("http-accept-language")) {
                                            string2 = "Accept-Language";
                                            map.put(string2, string5);
                                        }
                                        break;
                                }
                            }
                        }
                        str2 = str4;
                        str = str3;
                    } else if (oVar3 != null) {
                        String string6 = kotlin.text.x.f1(kotlin.text.x.Q0(kotlin.text.x.Q0(string, "\"", "", false), "'", "", false)).toString();
                        kotlin.text.p pVar = kotlin.text.p.IGNORE_CASE;
                        bufferedReader = bufferedReader2;
                        tVar = tVar2;
                        kotlin.text.e eVarFind$default = kotlin.text.o.find$default(new kotlin.text.o("license_key\\s*=\\s*([0-9a-fA-F]{32})\\s*:\\s*([0-9a-fA-F]{32})", pVar), string6, 0, 2, null);
                        if (eVarFind$default != null) {
                            kotlin.text.g gVar = (kotlin.text.g) eVarFind$default;
                            String string7 = kotlin.text.x.f1((String) ((kotlin.text.f) gVar.a()).get(1)).toString();
                            i4.b.p(string7, "<set-?>");
                            oVar3.f4426k = string7;
                            String string8 = kotlin.text.x.f1((String) ((kotlin.text.f) gVar.a()).get(2)).toString();
                            i4.b.p(string8, "<set-?>");
                            oVar3.f4427l = string8;
                        }
                        kotlin.text.e eVarFind$default2 = kotlin.text.o.find$default(new kotlin.text.o("license_key\\s*=\\s*(https?://[^\\s]+)", pVar), string6, 0, 2, null);
                        if (eVarFind$default2 != null) {
                            r0 r0Var = MainActivity.Companion;
                            String string9 = kotlin.text.x.f1((String) ((kotlin.text.f) ((kotlin.text.g) eVarFind$default2).a()).get(1)).toString();
                            r0Var.getClass();
                            String strA = r0.a(string9);
                            i4.b.p(strA, "<set-?>");
                            oVar3.f4429n = strA;
                            kotlin.text.y.i1(60, strA);
                        } else if (kotlin.text.x.w0(string6, "license_key", true)) {
                            kotlin.text.y.i1(100, string6);
                        }
                        kotlin.text.e eVarFind$default3 = kotlin.text.o.find$default(new kotlin.text.o("license_type\\s*=\\s*([^\\s]+)", pVar), string6, 0, 2, null);
                        if (eVarFind$default3 != null) {
                            String string10 = kotlin.text.x.f1((String) ((kotlin.text.f) ((kotlin.text.g) eVarFind$default3).a()).get(1)).toString();
                            i4.b.p(string10, "<set-?>");
                            oVar3.f4428m = string10;
                        }
                    } else {
                        bufferedReader = bufferedReader2;
                        tVar = tVar2;
                    }
                    str = str15;
                    str2 = str19;
                }
                str17 = str17;
                str19 = str2;
                str15 = str;
                str18 = str18;
                str21 = str21;
                str20 = str20;
                bufferedReader2 = bufferedReader;
                tVar2 = tVar;
                str16 = str16;
            }
            MainActivity.Companion.getClass();
            String strA2 = r0.a(string);
            oVar3.r(strA2);
            if (oVar3.f4426k.length() <= 0 || oVar3.f4427l.length() <= 0) {
                String str24 = "clearkey";
                if (kotlin.text.x.A0(oVar3.f4428m, "clearkey") && oVar3.f4429n.length() > 0 && kotlin.text.x.X0(oVar3.f4429n, "http", false)) {
                    try {
                        String str25 = oVar3.f4429n;
                        b4.f fVar = (b4.f) MainActivity.clearKeyUrlCache.get(str25);
                        if (fVar != null) {
                            String str26 = (String) fVar.getFirst();
                            i4.b.p(str26, "<set-?>");
                            oVar3.f4426k = str26;
                            String str27 = (String) fVar.getSecond();
                            i4.b.p(str27, "<set-?>");
                            oVar3.f4427l = str27;
                            this.$parsedClearKeyMap.put(strA2, fVar);
                        } else {
                            int i5 = 1;
                            while (true) {
                                if (i5 < 3) {
                                    okhttp3.e0 e0Var = new okhttp3.e0();
                                    e0Var.e(str25);
                                    try {
                                        String queryParameter = Uri.parse(str25).getQueryParameter(str24);
                                        if (queryParameter == null) {
                                            queryParameter = "";
                                        }
                                        s3 s3Var3 = this.this$0.sessionManager;
                                        if (s3Var3 == null) {
                                            i4.b.l0(str21);
                                            throw null;
                                        }
                                        for (Map.Entry entry : s3Var3.m(queryParameter).entrySet()) {
                                            e0Var.a((String) entry.getKey(), (String) entry.getValue());
                                        }
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        okhttp3.a0 a0Var = new okhttp3.a0();
                                        TimeUnit timeUnit = TimeUnit.SECONDS;
                                        str6 = str21;
                                        str8 = str25;
                                        try {
                                            try {
                                                a0Var.a(10L, timeUnit);
                                                a0Var.c(10L, timeUnit);
                                                a0Var.f6675h = false;
                                                okhttp3.i0 i0VarExecute = FirebasePerfOkHttpClient.execute(new okhttp3.b0(a0Var).a(e0Var.b()));
                                                int i6 = i0VarExecute.f6779o;
                                                if (i6 == 200) {
                                                    try {
                                                        okhttp3.k0 k0Var = i0VarExecute.f6782r;
                                                        if (k0Var == null || (strI = k0Var.i()) == null) {
                                                            strI = "";
                                                        }
                                                        try {
                                                            i0VarExecute.close();
                                                            JSONArray jSONArray = new JSONObject(strI).getJSONArray(UserMetadata.KEYDATA_FILENAME);
                                                            if (jSONArray.length() > 0) {
                                                                JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                                                                String string11 = jSONObject2.getString("kid");
                                                                i4.b.o(string11, str20);
                                                                str7 = str3;
                                                                try {
                                                                    String strQ0 = kotlin.text.x.Q0(kotlin.text.x.Q0(string11, str18, str17, false), str16, str7, false);
                                                                    try {
                                                                        String string12 = jSONObject2.getString("k");
                                                                        i4.b.o(string12, str20);
                                                                        String strQ1 = kotlin.text.x.Q0(kotlin.text.x.Q0(string12, str18, str17, false), str16, str7, false);
                                                                        while (strQ0.length() % 4 != 0) {
                                                                            try {
                                                                                strQ0 = strQ0 + '=';
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                str16 = str16;
                                                                                e.getMessage();
                                                                                if (i5 == 1) {
                                                                                    s3Var = this.this$0.sessionManager;
                                                                                    if (s3Var != null) {
                                                                                        s3Var.g();
                                                                                        countDownLatch = new CountDownLatch(1);
                                                                                        s3Var2 = this.this$0.sessionManager;
                                                                                        if (s3Var2 == null) {
                                                                                            str5 = str18;
                                                                                            i4.b.l0(str6);
                                                                                            throw null;
                                                                                        }
                                                                                        s3Var2.j(new g2(countDownLatch));
                                                                                        str5 = str18;
                                                                                        try {
                                                                                            countDownLatch.await(8L, TimeUnit.SECONDS);
                                                                                        } catch (Exception e8) {
                                                                                            e = e8;
                                                                                        }
                                                                                        e = e8;
                                                                                    } else {
                                                                                        str5 = str18;
                                                                                        i4.b.l0(str6);
                                                                                        try {
                                                                                            throw null;
                                                                                        } catch (Exception e9) {
                                                                                            e = e9;
                                                                                        }
                                                                                    }
                                                                                    e.getMessage();
                                                                                    MainActivity mainActivity3 = this.this$0;
                                                                                    str11 = oVar3.f4416a;
                                                                                    if (str11.length() == 0) {
                                                                                        str11 = oVar3.f4424i;
                                                                                    }
                                                                                    cleanChannelName = mainActivity3.getCleanChannelName(str11);
                                                                                    sourceName = oVar3.f4425j;
                                                                                    mainActivity = this.this$0;
                                                                                    if (sourceName.length() == 0) {
                                                                                        str13 = oVar3.f4416a;
                                                                                        if (str13.length() == 0) {
                                                                                            str13 = oVar3.f4424i;
                                                                                        }
                                                                                        sourceName = mainActivity.getSourceName(str13);
                                                                                    }
                                                                                    String str28 = str20;
                                                                                    i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
                                                                                    List<o> list = this.$parsedChannels;
                                                                                    mainActivity2 = this.this$0;
                                                                                    it = list.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            next = it.next();
                                                                                            oVar2 = (o) next;
                                                                                            str12 = oVar2.f4416a;
                                                                                            if (str12.length() == 0) {
                                                                                                str12 = oVar2.f4424i;
                                                                                            }
                                                                                            if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName)) {
                                                                                            }
                                                                                        } else {
                                                                                            next = null;
                                                                                        }
                                                                                    }
                                                                                    oVar = (o) next;
                                                                                    if (oVar != null) {
                                                                                        oVar.f4432q.add(i4Var);
                                                                                    } else {
                                                                                        oVar3.q(cleanChannelName);
                                                                                        oVar3.f4424i = cleanChannelName;
                                                                                        oVar3.f4432q.add(i4Var);
                                                                                        oVar3.f4433r = 0;
                                                                                        this.$parsedChannels.add(oVar3);
                                                                                    }
                                                                                    str17 = str17;
                                                                                    str19 = str4;
                                                                                    str15 = str7;
                                                                                    str18 = str5;
                                                                                    str21 = str6;
                                                                                    str20 = str28;
                                                                                    bufferedReader2 = bufferedReader;
                                                                                    tVar2 = tVar;
                                                                                    str16 = str16;
                                                                                } else {
                                                                                    str5 = str18;
                                                                                }
                                                                                i5++;
                                                                                str17 = str17;
                                                                                str3 = str7;
                                                                                str18 = str5;
                                                                                str21 = str6;
                                                                                str24 = str24;
                                                                                str16 = str16;
                                                                                str4 = str4;
                                                                                str25 = str8;
                                                                            }
                                                                        }
                                                                        while (strQ1.length() % 4 != 0) {
                                                                            strQ1 = strQ1 + '=';
                                                                        }
                                                                        byte[] bArrDecode = Base64.decode(strQ0, 0);
                                                                        str10 = str4;
                                                                        try {
                                                                            i4.b.o(bArrDecode, str10);
                                                                            try {
                                                                                String strC0 = kotlin.collections.k.C0(bArrDecode, "", i2.INSTANCE);
                                                                                byte[] bArrDecode2 = Base64.decode(strQ1, 0);
                                                                                i4.b.o(bArrDecode2, str10);
                                                                                String strC1 = kotlin.collections.k.C0(bArrDecode2, "", h2.INSTANCE);
                                                                                oVar3.f4426k = strC0;
                                                                                oVar3.f4427l = strC1;
                                                                                b4.f fVar2 = new b4.f(strC0, strC1);
                                                                                this.$parsedClearKeyMap.put(strA2, fVar2);
                                                                                MainActivity.Companion.getClass();
                                                                                str9 = str8;
                                                                                try {
                                                                                    MainActivity.clearKeyUrlCache.put(str9, fVar2);
                                                                                } catch (Exception e10) {
                                                                                    e = e10;
                                                                                    str8 = str9;
                                                                                    str4 = str10;
                                                                                    str17 = str17;
                                                                                    e.getMessage();
                                                                                    if (i5 == 1) {
                                                                                        s3Var = this.this$0.sessionManager;
                                                                                        if (s3Var != null) {
                                                                                            str5 = str18;
                                                                                            i4.b.l0(str6);
                                                                                            throw null;
                                                                                        }
                                                                                        s3Var.g();
                                                                                        countDownLatch = new CountDownLatch(1);
                                                                                        s3Var2 = this.this$0.sessionManager;
                                                                                        if (s3Var2 == null) {
                                                                                            str5 = str18;
                                                                                            i4.b.l0(str6);
                                                                                            throw null;
                                                                                        }
                                                                                        s3Var2.j(new g2(countDownLatch));
                                                                                        str5 = str18;
                                                                                        countDownLatch.await(8L, TimeUnit.SECONDS);
                                                                                        e = e8;
                                                                                        e.getMessage();
                                                                                        MainActivity mainActivity4 = this.this$0;
                                                                                        str11 = oVar3.f4416a;
                                                                                        if (str11.length() == 0) {
                                                                                            str11 = oVar3.f4424i;
                                                                                        }
                                                                                        cleanChannelName = mainActivity4.getCleanChannelName(str11);
                                                                                        sourceName = oVar3.f4425j;
                                                                                        mainActivity = this.this$0;
                                                                                        if (sourceName.length() == 0) {
                                                                                            str13 = oVar3.f4416a;
                                                                                            if (str13.length() == 0) {
                                                                                                str13 = oVar3.f4424i;
                                                                                            }
                                                                                            sourceName = mainActivity.getSourceName(str13);
                                                                                        }
                                                                                        String str29 = str20;
                                                                                        i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
                                                                                        List<o> list2 = this.$parsedChannels;
                                                                                        mainActivity2 = this.this$0;
                                                                                        it = list2.iterator();
                                                                                        while (true) {
                                                                                            if (it.hasNext()) {
                                                                                                next = it.next();
                                                                                                oVar2 = (o) next;
                                                                                                str12 = oVar2.f4416a;
                                                                                                if (str12.length() == 0) {
                                                                                                    str12 = oVar2.f4424i;
                                                                                                }
                                                                                                if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName)) {
                                                                                                }
                                                                                            } else {
                                                                                                next = null;
                                                                                            }
                                                                                        }
                                                                                        oVar = (o) next;
                                                                                        if (oVar != null) {
                                                                                            oVar.f4432q.add(i4Var);
                                                                                        } else {
                                                                                            oVar3.q(cleanChannelName);
                                                                                            oVar3.f4424i = cleanChannelName;
                                                                                            oVar3.f4432q.add(i4Var);
                                                                                            oVar3.f4433r = 0;
                                                                                            this.$parsedChannels.add(oVar3);
                                                                                        }
                                                                                        str17 = str17;
                                                                                        str19 = str4;
                                                                                        str15 = str7;
                                                                                        str18 = str5;
                                                                                        str21 = str6;
                                                                                        str20 = str29;
                                                                                        bufferedReader2 = bufferedReader;
                                                                                        tVar2 = tVar;
                                                                                        str16 = str16;
                                                                                    } else {
                                                                                        str5 = str18;
                                                                                    }
                                                                                    i5++;
                                                                                    str17 = str17;
                                                                                    str3 = str7;
                                                                                    str18 = str5;
                                                                                    str21 = str6;
                                                                                    str24 = str24;
                                                                                    str16 = str16;
                                                                                    str4 = str4;
                                                                                    str25 = str8;
                                                                                }
                                                                            } catch (Exception e11) {
                                                                                e = e11;
                                                                                str9 = str8;
                                                                            }
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            str4 = str10;
                                                                            str17 = str17;
                                                                            e.getMessage();
                                                                            if (i5 == 1) {
                                                                                s3Var = this.this$0.sessionManager;
                                                                                if (s3Var != null) {
                                                                                    str5 = str18;
                                                                                    i4.b.l0(str6);
                                                                                    throw null;
                                                                                }
                                                                                s3Var.g();
                                                                                countDownLatch = new CountDownLatch(1);
                                                                                s3Var2 = this.this$0.sessionManager;
                                                                                if (s3Var2 == null) {
                                                                                    str5 = str18;
                                                                                    i4.b.l0(str6);
                                                                                    throw null;
                                                                                }
                                                                                s3Var2.j(new g2(countDownLatch));
                                                                                str5 = str18;
                                                                                countDownLatch.await(8L, TimeUnit.SECONDS);
                                                                                e = e8;
                                                                                e.getMessage();
                                                                                MainActivity mainActivity5 = this.this$0;
                                                                                str11 = oVar3.f4416a;
                                                                                if (str11.length() == 0) {
                                                                                    str11 = oVar3.f4424i;
                                                                                }
                                                                                cleanChannelName = mainActivity5.getCleanChannelName(str11);
                                                                                sourceName = oVar3.f4425j;
                                                                                mainActivity = this.this$0;
                                                                                if (sourceName.length() == 0) {
                                                                                    str13 = oVar3.f4416a;
                                                                                    if (str13.length() == 0) {
                                                                                        str13 = oVar3.f4424i;
                                                                                    }
                                                                                    sourceName = mainActivity.getSourceName(str13);
                                                                                }
                                                                                String str210 = str20;
                                                                                i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
                                                                                List<o> list3 = this.$parsedChannels;
                                                                                mainActivity2 = this.this$0;
                                                                                it = list3.iterator();
                                                                                while (true) {
                                                                                    if (it.hasNext()) {
                                                                                        next = it.next();
                                                                                        oVar2 = (o) next;
                                                                                        str12 = oVar2.f4416a;
                                                                                        if (str12.length() == 0) {
                                                                                            str12 = oVar2.f4424i;
                                                                                        }
                                                                                        if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName)) {
                                                                                        }
                                                                                    } else {
                                                                                        next = null;
                                                                                    }
                                                                                }
                                                                                oVar = (o) next;
                                                                                if (oVar != null) {
                                                                                    oVar.f4432q.add(i4Var);
                                                                                } else {
                                                                                    oVar3.q(cleanChannelName);
                                                                                    oVar3.f4424i = cleanChannelName;
                                                                                    oVar3.f4432q.add(i4Var);
                                                                                    oVar3.f4433r = 0;
                                                                                    this.$parsedChannels.add(oVar3);
                                                                                }
                                                                                str17 = str17;
                                                                                str19 = str4;
                                                                                str15 = str7;
                                                                                str18 = str5;
                                                                                str21 = str6;
                                                                                str20 = str210;
                                                                                bufferedReader2 = bufferedReader;
                                                                                tVar2 = tVar;
                                                                                str16 = str16;
                                                                            } else {
                                                                                str5 = str18;
                                                                            }
                                                                            i5++;
                                                                            str17 = str17;
                                                                            str3 = str7;
                                                                            str18 = str5;
                                                                            str21 = str6;
                                                                            str24 = str24;
                                                                            str16 = str16;
                                                                            str4 = str4;
                                                                            str25 = str8;
                                                                        }
                                                                    } catch (Exception e13) {
                                                                        e = e13;
                                                                        str10 = str4;
                                                                    }
                                                                } catch (Exception e14) {
                                                                    e = e14;
                                                                    str9 = str8;
                                                                    str10 = str4;
                                                                }
                                                            } else {
                                                                str10 = str4;
                                                                str7 = str3;
                                                            }
                                                            str16 = str16;
                                                            str17 = str17;
                                                            str4 = str10;
                                                            str5 = str18;
                                                        } catch (Exception e15) {
                                                            e = e15;
                                                            str10 = str4;
                                                            str7 = str3;
                                                        }
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        str9 = str8;
                                                        str10 = str4;
                                                        str7 = str3;
                                                    }
                                                } else {
                                                    str4 = str4;
                                                    str7 = str3;
                                                    try {
                                                        i0VarExecute.close();
                                                        str16 = str16;
                                                        int i7 = 1;
                                                        if (i5 == 1) {
                                                            if (i6 == 302) {
                                                                try {
                                                                    s3 s3Var4 = this.this$0.sessionManager;
                                                                    if (s3Var4 == null) {
                                                                        i4.b.l0(str6);
                                                                        throw null;
                                                                    }
                                                                    s3Var4.g();
                                                                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                                                    s3 s3Var5 = this.this$0.sessionManager;
                                                                    if (s3Var5 == null) {
                                                                        i4.b.l0(str6);
                                                                        throw null;
                                                                    }
                                                                    s3Var5.j(new f2(countDownLatch2));
                                                                    str17 = str17;
                                                                    try {
                                                                        countDownLatch2.await(8L, timeUnit);
                                                                    } catch (Exception e17) {
                                                                        e = e17;
                                                                        e.getMessage();
                                                                        if (i5 == 1) {
                                                                            s3Var = this.this$0.sessionManager;
                                                                            if (s3Var != null) {
                                                                                str5 = str18;
                                                                                i4.b.l0(str6);
                                                                                throw null;
                                                                            }
                                                                            s3Var.g();
                                                                            countDownLatch = new CountDownLatch(1);
                                                                            s3Var2 = this.this$0.sessionManager;
                                                                            if (s3Var2 == null) {
                                                                                str5 = str18;
                                                                                i4.b.l0(str6);
                                                                                throw null;
                                                                            }
                                                                            s3Var2.j(new g2(countDownLatch));
                                                                            str5 = str18;
                                                                            countDownLatch.await(8L, TimeUnit.SECONDS);
                                                                            e = e8;
                                                                            e.getMessage();
                                                                            MainActivity mainActivity6 = this.this$0;
                                                                            str11 = oVar3.f4416a;
                                                                            if (str11.length() == 0) {
                                                                                str11 = oVar3.f4424i;
                                                                            }
                                                                            cleanChannelName = mainActivity6.getCleanChannelName(str11);
                                                                            sourceName = oVar3.f4425j;
                                                                            mainActivity = this.this$0;
                                                                            if (sourceName.length() == 0) {
                                                                                str13 = oVar3.f4416a;
                                                                                if (str13.length() == 0) {
                                                                                    str13 = oVar3.f4424i;
                                                                                }
                                                                                sourceName = mainActivity.getSourceName(str13);
                                                                            }
                                                                            String str211 = str20;
                                                                            i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
                                                                            List<o> list4 = this.$parsedChannels;
                                                                            mainActivity2 = this.this$0;
                                                                            it = list4.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    next = it.next();
                                                                                    oVar2 = (o) next;
                                                                                    str12 = oVar2.f4416a;
                                                                                    if (str12.length() == 0) {
                                                                                        str12 = oVar2.f4424i;
                                                                                    }
                                                                                    if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName)) {
                                                                                    }
                                                                                } else {
                                                                                    next = null;
                                                                                }
                                                                            }
                                                                            oVar = (o) next;
                                                                            if (oVar != null) {
                                                                                oVar.f4432q.add(i4Var);
                                                                            } else {
                                                                                oVar3.q(cleanChannelName);
                                                                                oVar3.f4424i = cleanChannelName;
                                                                                oVar3.f4432q.add(i4Var);
                                                                                oVar3.f4433r = 0;
                                                                                this.$parsedChannels.add(oVar3);
                                                                            }
                                                                            str17 = str17;
                                                                            str19 = str4;
                                                                            str15 = str7;
                                                                            str18 = str5;
                                                                            str21 = str6;
                                                                            str20 = str211;
                                                                            bufferedReader2 = bufferedReader;
                                                                            tVar2 = tVar;
                                                                            str16 = str16;
                                                                        } else {
                                                                            str5 = str18;
                                                                        }
                                                                    }
                                                                } catch (Exception e18) {
                                                                    e = e18;
                                                                    str17 = str17;
                                                                }
                                                            } else {
                                                                i7 = 1;
                                                            }
                                                            str5 = str18;
                                                            i5++;
                                                            str17 = str17;
                                                            str3 = str7;
                                                            str18 = str5;
                                                            str21 = str6;
                                                            str24 = str24;
                                                            str16 = str16;
                                                            str4 = str4;
                                                            str25 = str8;
                                                        }
                                                        if (i5 == i7) {
                                                            s3 s3Var6 = this.this$0.sessionManager;
                                                            if (s3Var6 == null) {
                                                                i4.b.l0(str6);
                                                                throw null;
                                                            }
                                                            s3Var6.b();
                                                            str5 = str18;
                                                        } else {
                                                            str5 = str18;
                                                        }
                                                    } catch (Exception e19) {
                                                        e = e19;
                                                        str16 = str16;
                                                    }
                                                    i5++;
                                                    str17 = str17;
                                                    str3 = str7;
                                                    str18 = str5;
                                                    str21 = str6;
                                                    str24 = str24;
                                                    str16 = str16;
                                                    str4 = str4;
                                                    str25 = str8;
                                                }
                                            } catch (Exception e20) {
                                                e = e20;
                                                str7 = str3;
                                            }
                                            e.getMessage();
                                            if (i5 == 1) {
                                                s3Var = this.this$0.sessionManager;
                                                if (s3Var != null) {
                                                    str5 = str18;
                                                    i4.b.l0(str6);
                                                    throw null;
                                                }
                                                s3Var.g();
                                                countDownLatch = new CountDownLatch(1);
                                                s3Var2 = this.this$0.sessionManager;
                                                if (s3Var2 == null) {
                                                    str5 = str18;
                                                    i4.b.l0(str6);
                                                    throw null;
                                                }
                                                s3Var2.j(new g2(countDownLatch));
                                                str5 = str18;
                                                countDownLatch.await(8L, TimeUnit.SECONDS);
                                                e = e8;
                                                e.getMessage();
                                            } else {
                                                str5 = str18;
                                            }
                                            i5++;
                                            str17 = str17;
                                            str3 = str7;
                                            str18 = str5;
                                            str21 = str6;
                                            str24 = str24;
                                            str16 = str16;
                                            str4 = str4;
                                            str25 = str8;
                                        } catch (Exception e21) {
                                            e = e21;
                                            str5 = str18;
                                        }
                                    } catch (Exception e22) {
                                        e = e22;
                                        str6 = str21;
                                        str8 = str25;
                                        str4 = str4;
                                        str7 = str3;
                                    }
                                    str17 = str17;
                                }
                            }
                        }
                    } catch (Exception e23) {
                        e = e23;
                        str5 = str18;
                        str6 = str21;
                        str4 = str4;
                        str7 = str3;
                        str16 = str16;
                        str17 = str17;
                    }
                }
                MainActivity mainActivity7 = this.this$0;
                str11 = oVar3.f4416a;
                if (str11.length() == 0) {
                    str11 = oVar3.f4424i;
                }
                cleanChannelName = mainActivity7.getCleanChannelName(str11);
                sourceName = oVar3.f4425j;
                mainActivity = this.this$0;
                if (sourceName.length() == 0) {
                    str13 = oVar3.f4416a;
                    if (str13.length() == 0) {
                        str13 = oVar3.f4424i;
                    }
                    sourceName = mainActivity.getSourceName(str13);
                }
                String str212 = str20;
                i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
                List<o> list5 = this.$parsedChannels;
                mainActivity2 = this.this$0;
                it = list5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        oVar2 = (o) next;
                        str12 = oVar2.f4416a;
                        if (str12.length() == 0) {
                            str12 = oVar2.f4424i;
                        }
                        if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName) || !i4.b.b(oVar2.f4421f, oVar3.f4421f)) {
                        }
                    } else {
                        next = null;
                    }
                }
                oVar = (o) next;
                if (oVar != null) {
                    oVar.f4432q.add(i4Var);
                } else {
                    oVar3.q(cleanChannelName);
                    oVar3.f4424i = cleanChannelName;
                    oVar3.f4432q.add(i4Var);
                    oVar3.f4433r = 0;
                    this.$parsedChannels.add(oVar3);
                }
                str17 = str17;
                str19 = str4;
                str15 = str7;
                str18 = str5;
                str21 = str6;
                str20 = str212;
                bufferedReader2 = bufferedReader;
                tVar2 = tVar;
                str16 = str16;
            } else {
                this.$parsedClearKeyMap.put(strA2, new b4.f(oVar3.f4426k, oVar3.f4427l));
            }
            str5 = str18;
            str6 = str21;
            str4 = str4;
            str7 = str3;
            str16 = str16;
            str17 = str17;
            MainActivity mainActivity8 = this.this$0;
            str11 = oVar3.f4416a;
            if (str11.length() == 0) {
                str11 = oVar3.f4424i;
            }
            cleanChannelName = mainActivity8.getCleanChannelName(str11);
            sourceName = oVar3.f4425j;
            mainActivity = this.this$0;
            if (sourceName.length() == 0) {
                str13 = oVar3.f4416a;
                if (str13.length() == 0) {
                    str13 = oVar3.f4424i;
                }
                sourceName = mainActivity.getSourceName(str13);
            }
            String str213 = str20;
            i4Var = new i4(sourceName, strA2, oVar3.f4426k, oVar3.f4427l, oVar3.f4428m, oVar3.f4429n, oVar3.f4430o, kotlin.collections.k.I0(oVar3.f4431p));
            List<o> list6 = this.$parsedChannels;
            mainActivity2 = this.this$0;
            it = list6.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    oVar2 = (o) next;
                    str12 = oVar2.f4416a;
                    if (str12.length() == 0) {
                        str12 = oVar2.f4424i;
                    }
                    if (i4.b.b(mainActivity2.getCleanChannelName(str12), cleanChannelName)) {
                    }
                } else {
                    next = null;
                }
            }
            oVar = (o) next;
            if (oVar != null) {
                oVar.f4432q.add(i4Var);
            } else {
                oVar3.q(cleanChannelName);
                oVar3.f4424i = cleanChannelName;
                oVar3.f4432q.add(i4Var);
                oVar3.f4433r = 0;
                this.$parsedChannels.add(oVar3);
            }
            str17 = str17;
            str19 = str4;
            str15 = str7;
            str18 = str5;
            str21 = str6;
            str20 = str213;
            bufferedReader2 = bufferedReader;
            tVar2 = tVar;
            str16 = str16;
        }
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((j2) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
