package com.ion.tv;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class l4 extends d4.i implements k4.p {
    final /* synthetic */ boolean $forceFresh;
    final /* synthetic */ String $url;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(String str, boolean z5, kotlin.coroutines.h hVar) {
        super(2, hVar);
        this.$url = str;
        this.$forceFresh = z5;
    }

    @Override // d4.a
    public final kotlin.coroutines.h create(Object obj, kotlin.coroutines.h hVar) {
        return new l4(this.$url, this.$forceFresh, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    @Override // d4.a
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a aVar;
        String str;
        String strQ0;
        String strQ1;
        String str2;
        String str3;
        Object r9;
        Object r29;
        Object r13;
        Object r10;
        Object r19;
        Object r30;
        String string;
        BufferedReader bufferedReader;
        String str4;
        String strGroup;
        Object objA;
        String str5;
        kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 == 0) {
            i2.f.m0(obj);
            o4 o4Var = o4.f4437a;
            if (!o4.f(this.$url)) {
                return this.$url;
            }
            String str6 = this.$url;
            i4.b.p(str6, "url");
            Matcher matcher = o4.f4441e.matcher(str6);
            String strGroup2 = matcher.find() ? matcher.group(1) : null;
            if (strGroup2 == null) {
                return this.$url;
            }
            if (this.$forceFresh) {
                k4 k4Var = o4.f4443g;
                if (i4.b.b(k4Var != null ? k4Var.f4390a : null, strGroup2)) {
                    o4.f4443g = null;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            k4 k4Var2 = o4.f4443g;
            if (this.$forceFresh || k4Var2 == null || !i4.b.b(k4Var2.f4390a, strGroup2) || jCurrentTimeMillis - k4Var2.f4392c >= 60000) {
                Iterator it = i2.f.Q(new b4.f("https://m.youtube.com/watch?v=".concat(strGroup2), "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"), new b4.f("https://www.youtube.com/embed/".concat(strGroup2), "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"), new b4.f("https://www.youtube.com/watch?v=".concat(strGroup2), "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = aVar2;
                        String str7 = "name";
                        b4.f fVar = new b4.f("name", "WEB_EMBEDDED_PLAYER");
                        String str8 = "numericId";
                        b4.f fVar2 = new b4.f("numericId", "56");
                        Object r110 = "&";
                        b4.f fVar3 = new b4.f("version", "1.20240726.01.00");
                        String str9 = "\\u0026";
                        Object r210 = RemoteSettings.FORWARD_SLASH_STRING;
                        Object r31 = "\\/";
                        String str10 = "getInputStream(...)";
                        str = strGroup2;
                        String str11 = "embed";
                        str9 = "Accept-Language";
                        String str12 = "true";
                        Iterator it2 = i2.f.P(kotlin.collections.k.D0(fVar, fVar2, fVar3, new b4.f("ua", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36"), new b4.f("apiKey", new String("AIzaSyAO_FJ2SlwbOuWuuEdblAcoyKluZdGuBoE".getBytes(), kotlin.text.a.f5945a)), new b4.f("embed", "true"))).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                str = str;
                                strQ0 = null;
                                break;
                            }
                            Map map = (Map) it2.next();
                            Object obj2 = map.get(str7);
                            i4.b.m(obj2);
                            String str13 = (String) obj2;
                            Object obj3 = map.get(str8);
                            i4.b.m(obj3);
                            String str14 = (String) obj3;
                            Object obj4 = map.get("version");
                            i4.b.m(obj4);
                            String str15 = (String) obj4;
                            Object obj5 = map.get("ua");
                            i4.b.m(obj5);
                            r31 = (String) obj5;
                            Object obj6 = map.get("apiKey");
                            i4.b.m(obj6);
                            String str16 = str8;
                            String str17 = (String) obj6;
                            boolean zB = i4.b.b(map.get(str11), str12);
                            String str18 = str7;
                            try {
                                str2 = str12;
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    str3 = str11;
                                    try {
                                        sb.append("https://www.youtube.com/youtubei/v1/player?key=");
                                        sb.append(str17);
                                        sb.append("&prettyPrint=false");
                                        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(sb.toString()).openConnection());
                                        i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                        Object r5 = (HttpURLConnection) uRLConnection;
                                        r5.setRequestMethod(FirebasePerformance.HttpMethod.POST);
                                        r5.setConnectTimeout(8000);
                                        r5.setReadTimeout(8000);
                                        r5.setDoOutput(true);
                                        r5.setRequestProperty("Content-Type", "application/json");
                                        r5.setRequestProperty("User-Agent", r31);
                                        r5.setRequestProperty("X-Youtube-Client-Name", str14);
                                        r5.setRequestProperty("X-Youtube-Client-Version", str15);
                                        str9 = str9;
                                        try {
                                            r5.setRequestProperty(str9, "en-US,en;q=0.9");
                                            if (zB) {
                                                try {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(" \"thirdParty\":{\"embedUrl\":\"https://www.youtube.com/embed/");
                                                    str = str;
                                                    try {
                                                        sb2.append(str);
                                                        sb2.append("\"},");
                                                        string = sb2.toString();
                                                    } catch (Exception unused) {
                                                        str9 = str9;
                                                        r110 = r110;
                                                        str9 = str9;
                                                        r9 = r210;
                                                        r31 = r31;
                                                        str15 = str10;
                                                    }
                                                } catch (Exception unused2) {
                                                    str = str;
                                                }
                                            } else {
                                                str = str;
                                                string = "";
                                            }
                                            String str19 = "{\"videoId\":\"" + str + "\"," + string + "\"contentCheckOk\":true,\"racyCheckOk\":true,\"context\":{\"client\":{\"clientName\":\"" + str13 + "\",\"clientVersion\":\"" + str15 + "\",\"hl\":\"en\",\"gl\":\"US\"}}}";
                                            Object outputStream = r5.getOutputStream();
                                            try {
                                                Charset charset = kotlin.text.a.f5945a;
                                                byte[] bytes = str19.getBytes(charset);
                                                i4.b.o(bytes, "getBytes(...)");
                                                outputStream.write(bytes);
                                                try {
                                                    i2.f.m(outputStream, null);
                                                    r110 = 200;
                                                    r110 = 200;
                                                    r110 = 200;
                                                    r110 = 200;
                                                    if (r5.getResponseCode() == 200) {
                                                        InputStream inputStream = r5.getInputStream();
                                                        str15 = str10;
                                                        try {
                                                            i4.b.o(inputStream, str15);
                                                            Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                                                            if (inputStreamReader instanceof BufferedReader) {
                                                                try {
                                                                    bufferedReader = (BufferedReader) inputStreamReader;
                                                                } catch (Exception unused3) {
                                                                    str9 = str9;
                                                                    r110 = r110;
                                                                    str9 = str9;
                                                                    r9 = r210;
                                                                    r31 = r31;
                                                                    str9 = str9;
                                                                    str = str;
                                                                    r29 = r9;
                                                                    r10 = r110;
                                                                    r13 = r31;
                                                                    r19 = r10;
                                                                    str10 = str15;
                                                                    r30 = r13;
                                                                }
                                                            } else {
                                                                bufferedReader = new BufferedReader(inputStreamReader, 8192);
                                                            }
                                                            try {
                                                                String strZ = i4.b.Z(bufferedReader);
                                                                outputStream = 0;
                                                                i2.f.m(bufferedReader, null);
                                                                Object Matcher = Pattern.compile("\"hlsManifestUrl\"\\s*:\\s*\"([^\"]+)\"").matcher(strZ);
                                                                if (Matcher.find()) {
                                                                    String strGroup3 = Matcher.group(1);
                                                                    if (strGroup3 == null) {
                                                                        r19 = r110;
                                                                        r29 = r210;
                                                                        r30 = r31;
                                                                    } else {
                                                                        outputStream = r210;
                                                                        Matcher = r31;
                                                                        try {
                                                                            str9 = str9;
                                                                            r110 = r110;
                                                                            str9 = str9;
                                                                            strQ0 = kotlin.text.x.Q0(kotlin.text.x.Q0(strGroup3, Matcher, outputStream, false), str9, r110, false);
                                                                            o4.f4440d = r31;
                                                                            kotlin.text.y.i1(100, strQ0);
                                                                            break;
                                                                        } catch (Exception unused4) {
                                                                            str9 = str9;
                                                                            r110 = r110;
                                                                            str9 = str9;
                                                                            r31 = Matcher;
                                                                            r9 = outputStream;
                                                                            str9 = str9;
                                                                            str = str;
                                                                            r29 = r9;
                                                                            r10 = r110;
                                                                            r13 = r31;
                                                                            r19 = r10;
                                                                            str10 = str15;
                                                                            r30 = r13;
                                                                            str7 = str18;
                                                                            str8 = str16;
                                                                            str12 = str2;
                                                                            str11 = str3;
                                                                            r110 = r19;
                                                                            r210 = r29;
                                                                            r31 = r30;
                                                                        }
                                                                    }
                                                                } else {
                                                                    try {
                                                                        Object r11 = r110;
                                                                        String str20 = str9;
                                                                        Object r6 = r210;
                                                                        Object r7 = r31;
                                                                        kotlin.text.x.w0(strZ, "dashManifestUrl", false);
                                                                        kotlin.text.y.i1(300, strZ);
                                                                        r30 = r7;
                                                                        str9 = str20;
                                                                        r29 = r6;
                                                                        r19 = r11;
                                                                    } catch (Exception unused5) {
                                                                        r31 = Matcher;
                                                                        r9 = outputStream;
                                                                        str9 = str9;
                                                                        str = str;
                                                                        r29 = r9;
                                                                        r10 = r110;
                                                                        r13 = r31;
                                                                        r19 = r10;
                                                                        str10 = str15;
                                                                        r30 = r13;
                                                                    }
                                                                }
                                                                str10 = str15;
                                                            } catch (Throwable th) {
                                                                str9 = str9;
                                                                r110 = r110;
                                                                str9 = str9;
                                                                outputStream = r210;
                                                                r31 = r31;
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th2) {
                                                                    i2.f.m(bufferedReader, th);
                                                                    throw th2;
                                                                }
                                                            }
                                                        } catch (Exception unused6) {
                                                            r9 = r210;
                                                        }
                                                        str7 = str18;
                                                        str8 = str16;
                                                        str12 = str2;
                                                        str11 = str3;
                                                        r110 = r19;
                                                        r210 = r29;
                                                        r31 = r30;
                                                    } else {
                                                        try {
                                                            str9 = str9;
                                                            r10 = r110;
                                                            String str21 = str9;
                                                            Object r8 = r210;
                                                            r13 = r31;
                                                            str15 = str10;
                                                            r5.getResponseCode();
                                                            str9 = str21;
                                                            str = str;
                                                            r29 = r8;
                                                        } catch (Exception unused7) {
                                                        }
                                                        r19 = r10;
                                                        str10 = str15;
                                                        r30 = r13;
                                                        str7 = str18;
                                                        str8 = str16;
                                                        str12 = str2;
                                                        str11 = str3;
                                                        r110 = r19;
                                                        r210 = r29;
                                                        r31 = r30;
                                                    }
                                                    r9 = outputStream;
                                                } catch (Exception unused8) {
                                                    str15 = str10;
                                                }
                                            } catch (Throwable th3) {
                                                str9 = str9;
                                                r110 = r110;
                                                str9 = str9;
                                                r9 = r210;
                                                r31 = r31;
                                                str15 = str10;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    try {
                                                        i2.f.m(outputStream, th3);
                                                        throw th4;
                                                    } catch (Exception unused9) {
                                                    }
                                                }
                                            }
                                        } catch (Exception unused10) {
                                            str9 = str9;
                                            r110 = r110;
                                            str9 = str9;
                                            r9 = r210;
                                            r31 = r31;
                                            str15 = str10;
                                            str = str;
                                        }
                                    } catch (Exception unused11) {
                                    }
                                } catch (Exception unused12) {
                                    str3 = str11;
                                    r110 = r110;
                                    str9 = str9;
                                    r9 = r210;
                                    r31 = r31;
                                    str15 = str10;
                                    str = str;
                                    str9 = str9;
                                    str = str;
                                    r29 = r9;
                                    r10 = r110;
                                    r13 = r31;
                                    r19 = r10;
                                    str10 = str15;
                                    r30 = r13;
                                    str7 = str18;
                                    str8 = str16;
                                    str12 = str2;
                                    str11 = str3;
                                    r110 = r19;
                                    r210 = r29;
                                    r31 = r30;
                                }
                            } catch (Exception unused13) {
                                str2 = str12;
                            }
                            str9 = str9;
                            str = str;
                            r29 = r9;
                            r10 = r110;
                            r13 = r31;
                            r19 = r10;
                            str10 = str15;
                            r30 = r13;
                            str7 = str18;
                            str8 = str16;
                            str12 = str2;
                            str11 = str3;
                            r110 = r19;
                            r210 = r29;
                            r31 = r30;
                        }
                        strQ1 = strQ0;
                        break;
                    }
                    b4.f fVar4 = (b4.f) it.next();
                    Iterator it3 = it;
                    String str22 = (String) fVar4.component1();
                    String str23 = (String) fVar4.component2();
                    aVar = aVar2;
                    try {
                        URLConnection uRLConnection2 = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str22).openConnection());
                        i4.b.n(uRLConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection2;
                        httpURLConnection.setConnectTimeout(4000);
                        httpURLConnection.setReadTimeout(4000);
                        httpURLConnection.setRequestProperty("User-Agent", str23);
                        httpURLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.9");
                        httpURLConnection.setInstanceFollowRedirects(true);
                        if (httpURLConnection.getResponseCode() == 200) {
                            InputStream inputStream2 = httpURLConnection.getInputStream();
                            i4.b.o(inputStream2, "getInputStream(...)");
                            Reader inputStreamReader2 = new InputStreamReader(inputStream2, kotlin.text.a.f5945a);
                            BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                            try {
                                String strZ2 = i4.b.Z(bufferedReader2);
                                i2.f.m(bufferedReader2, null);
                                o4.c(strZ2);
                                Matcher matcher2 = Pattern.compile("\"hlsManifestUrl\"\\s*:\\s*\"([^\"]+)\"").matcher(strZ2);
                                if (matcher2.find() && (strGroup = matcher2.group(1)) != null) {
                                    strQ1 = kotlin.text.x.Q0(kotlin.text.x.Q0(strGroup, "\\/", RemoteSettings.FORWARD_SLASH_STRING, false), "\\u0026", "&", false);
                                    o4.f4440d = str23;
                                    kotlin.text.y.i1(100, strQ1);
                                    str = strGroup2;
                                    break;
                                }
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    i2.f.m(bufferedReader2, th5);
                                    throw th6;
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused14) {
                    }
                    aVar2 = aVar;
                    it = it3;
                }
                if (strQ1 != null && strQ1.length() != 0) {
                    o4 o4Var2 = o4.f4437a;
                    o4.f4443g = new k4(str, strQ1, jCurrentTimeMillis);
                }
                str4 = strQ1;
            } else {
                str4 = k4Var2.f4391b;
                aVar = aVar2;
            }
            if (str4 == null || str4.length() == 0) {
                return this.$url;
            }
            kotlin.text.y.i1(120, str4);
            try {
                o4 o4Var3 = o4.f4437a;
                try {
                    this.L$0 = str4;
                    this.label = 1;
                    objA = o4.a(o4Var3, str4, this);
                    kotlin.coroutines.intrinsics.a aVar3 = aVar;
                    if (objA == aVar3) {
                        return aVar3;
                    }
                    str5 = (String) objA;
                } catch (Exception unused15) {
                    str5 = null;
                }
            } catch (Exception unused16) {
                str5 = null;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) this.L$0;
            try {
                i2.f.m0(obj);
                objA = obj;
                str5 = (String) objA;
            } catch (Exception unused17) {
                str5 = null;
            }
        }
        if (str5 != null && str5.length() != 0) {
            str4 = str5;
        }
        kotlin.text.y.i1(120, str4);
        return str4;
    }

    @Override // k4.p
    public final Object invoke(kotlinx.coroutines.b0 b0Var, kotlin.coroutines.h hVar) {
        return ((l4) create(b0Var, hVar)).invokeSuspend(b4.m.f2622a);
    }
}
