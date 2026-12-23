package com.ion.tv;

import android.content.Context;
import android.webkit.WebView;
import androidx.media3.common.PlaybackException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f4438b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile String f4439c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f4440d = "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Context f4442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile k4 f4443g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o4 f4437a = new o4();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f4441e = Pattern.compile("(?:youtube\\.com\\/(?:[^\\/]+\\/.+\\/|(?:v|e(?:mbed)?|live)\\/|.*[?&]v=)|youtu\\.be\\/)([a-zA-Z0-9_-]{11})", 2);

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlin.coroutines.intrinsics.a] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v8 */
    public static final Object a(o4 o4Var, String str, kotlin.coroutines.h hVar) throws Throwable {
        n4 n4Var;
        String strGroup;
        String str2;
        o4Var.getClass();
        if (hVar instanceof n4) {
            n4Var = (n4) hVar;
            int i5 = n4Var.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                n4Var.label = i5 - Integer.MIN_VALUE;
            } else {
                n4Var = new n4(o4Var, hVar);
            }
        } else {
            n4Var = new n4(o4Var, hVar);
        }
        Object obj = n4Var.result;
        Object r14 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i6 = n4Var.label;
        if (i6 == 0) {
            i2.f.m0(obj);
            try {
                Pattern patternCompile = Pattern.compile("/n/([^/]+)");
                Pattern patternCompile2 = Pattern.compile("[?&]n=([^&]+)");
                Matcher matcher = patternCompile.matcher(str);
                if (!matcher.find()) {
                    matcher = patternCompile2.matcher(str);
                    strGroup = matcher.find() ? matcher.group(1) : null;
                }
                if (strGroup != null && strGroup.length() != 0) {
                    String str3 = f4439c;
                    if (str3 == null) {
                        String strD = f4438b;
                        if (strD == null) {
                            strD = d();
                        }
                        if (strD != null) {
                            String strG = g();
                            if (strG != null) {
                                f4439c = strG;
                            } else {
                                strG = b(strD);
                                if (strG != null) {
                                    f4439c = strG;
                                    Context context = f4442f;
                                    if (context != null) {
                                        try {
                                            File file = new File(context.getCacheDir(), "yt_basejs_url.txt");
                                            Charset charset = kotlin.text.a.f5945a;
                                            i4.b.p(charset, "charset");
                                            byte[] bytes = strD.getBytes(charset);
                                            i4.b.o(bytes, "getBytes(...)");
                                            i4.b.u0(file, bytes);
                                            File file2 = new File(context.getCacheDir(), "yt_basejs_cache.js");
                                            byte[] bytes2 = strG.getBytes(charset);
                                            i4.b.o(bytes2, "getBytes(...)");
                                            i4.b.u0(file2, bytes2);
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                            }
                            str3 = strG;
                        } else {
                            str3 = null;
                        }
                    }
                    if (str3 != null && str3.length() != 0) {
                        WebView webView = v4.f4488a;
                        n4Var.L$0 = str;
                        n4Var.L$1 = strGroup;
                        n4Var.label = 1;
                        s4.f fVar = kotlinx.coroutines.n0.f6143a;
                        Object objU = kotlinx.coroutines.f0.u(n4Var, kotlinx.coroutines.internal.q.f6122a, new u4(strGroup, null));
                        if (objU != r14) {
                            r14 = str;
                            str2 = strGroup;
                            obj = objU;
                        }
                        return r14;
                    }
                    return str;
                }
                return str;
            } catch (Exception unused2) {
                return str;
            }
        }
        if (i6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = (String) n4Var.L$1;
        r14 = (String) n4Var.L$0;
        try {
            i2.f.m0(obj);
            r14 = r14;
        } catch (Exception unused3) {
        }
        String str4 = (String) obj;
        v4.b(300000L);
        if (str4 != null && str4.length() != 0 && !i4.b.b(str4, str2)) {
            return kotlin.text.x.Q0(kotlin.text.x.Q0(r14, "/n/" + str2, "/n/".concat(str4), false), "n=" + str2, "n=".concat(str4), false);
        }
        return r14;
    }

    public static String b(String str) {
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
            i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setConnectTimeout(12000);
            httpURLConnection.setReadTimeout(12000);
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            i4.b.o(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, kotlin.text.a.f5945a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String strZ = i4.b.Z(bufferedReader);
                i2.f.m(bufferedReader, null);
                return strZ;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    i2.f.m(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(String str) {
        String strGroup;
        try {
            Iterator it = i2.f.Q(Pattern.compile("\"jsUrl\"\\s*:\\s*\"([^\"]+)\""), Pattern.compile("(\\/s\\/player\\/[^\"\\\\\\s]+\\/base\\.js)"), Pattern.compile("(\\/s\\/player\\/[^\"\\\\\\s]+\\.js)")).iterator();
            while (it.hasNext()) {
                Matcher matcher = ((Pattern) it.next()).matcher(str);
                if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                    String strQ0 = kotlin.text.x.Q0(kotlin.text.x.Q0(strGroup, "\\/", RemoteSettings.FORWARD_SLASH_STRING, false), "\\u0026", "&", false);
                    if (!kotlin.text.x.X0(strQ0, "http", false)) {
                        strQ0 = "https://www.youtube.com" + strQ0;
                    }
                    if (f4438b == null) {
                        f4438b = strQ0;
                        return;
                    }
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static String d() {
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL("https://www.youtube.com/watch?v=dQw4w9WgXcQ").openConnection());
            i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setConnectTimeout(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
            httpURLConnection.setReadTimeout(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
            httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
            httpURLConnection.setInstanceFollowRedirects(true);
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            i4.b.o(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, kotlin.text.a.f5945a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String strZ = i4.b.Z(bufferedReader);
                i2.f.m(bufferedReader, null);
                c(strZ);
                return f4438b;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    i2.f.m(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e() {
        return f4440d;
    }

    public static boolean f(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return f4441e.matcher(str).find();
    }

    public static String g() {
        Context context = f4442f;
        if (context == null) {
            return null;
        }
        try {
            File file = new File(context.getCacheDir(), "yt_basejs_url.txt");
            File file2 = new File(context.getCacheDir(), "yt_basejs_cache.js");
            if (file.exists() && file2.exists()) {
                Charset charset = kotlin.text.a.f5945a;
                String string = kotlin.text.x.f1(i4.b.Y(file, charset)).toString();
                String str = f4438b;
                if (str == null || !i4.b.b(string, str)) {
                    return null;
                }
                String strY = i4.b.Y(file2, charset);
                if (strY.length() < 100000) {
                    return null;
                }
                return strY;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Object h(String str, boolean z5, kotlin.coroutines.h hVar) {
        return kotlinx.coroutines.f0.u(hVar, kotlinx.coroutines.n0.f6144b, new m4(str, z5, null));
    }
}
