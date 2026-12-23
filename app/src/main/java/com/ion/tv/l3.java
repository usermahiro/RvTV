package com.ion.tv;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.Renderer;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final /* synthetic */ class l3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4398c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ s3 f4399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k4.p f4400n;

    public /* synthetic */ l3(s3 s3Var, k4.p pVar, int i5) {
        this.f4398c = i5;
        this.f4399m = s3Var;
        this.f4400n = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        m3 m3Var;
        int i5 = this.f4398c;
        k4.p pVar = this.f4400n;
        s3 s3Var = this.f4399m;
        switch (i5) {
            case 0:
                i4.b.p(s3Var, "this$0");
                i4.b.p(pVar, "$callback");
                int i6 = 0;
                try {
                    String strC = s3Var.c();
                    int length = strC.length();
                    Handler handler2 = s3Var.f4463c;
                    int i7 = 1;
                    if (length == 0) {
                        handler2.postDelayed(new l3(s3Var, pVar, i7), 5000L);
                        return;
                    }
                    kotlin.text.y.i1(8, s3Var.e());
                    kotlin.text.y.j1(30, strC);
                    s3Var.a();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("render_id", s3Var.e());
                    jSONObject.put("theme_id", s3Var.a());
                    String string = jSONObject.toString();
                    i4.b.o(string, "toString(...)");
                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(strC).openConnection());
                    i4.b.n(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    String strN = s3Var.n(string);
                    if (strN.length() > 0) {
                        httpURLConnection.setRequestProperty("Theme-Tag", strN);
                    }
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        Charset charset = kotlin.text.a.f5945a;
                        byte[] bytes = string.getBytes(charset);
                        i4.b.o(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        String str = null;
                        i2.f.m(outputStream, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200) {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            i4.b.o(inputStream, "getInputStream(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStream, charset);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                String strZ = i4.b.Z(bufferedReader);
                                i2.f.m(bufferedReader, null);
                                JSONObject jSONObject2 = new JSONObject(strZ);
                                String string2 = jSONObject2.getString("vid");
                                long j5 = 1000;
                                long jOptLong = jSONObject2.optLong("dur", 300L) * j5;
                                String strOptString = jSONObject2.optString("sk", "");
                                SharedPreferences.Editor editorPutLong = s3Var.f4462b.edit().putString("vid", string2).putLong("vx", System.currentTimeMillis() + jOptLong);
                                i4.b.m(strOptString);
                                if (strOptString.length() > 0) {
                                    editorPutLong.putString("sk", strOptString);
                                }
                                editorPutLong.apply();
                                long j6 = jOptLong / j5;
                                s3Var.k(jOptLong - 60000);
                                handler = new Handler(Looper.getMainLooper());
                                m3Var = new m3(pVar, string2, i6);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    i2.f.m(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } else {
                            if (responseCode == 429) {
                                handler2.postDelayed(new l3(s3Var, pVar, 2), Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                                return;
                            }
                            try {
                                InputStream errorStream = httpURLConnection.getErrorStream();
                                if (errorStream != null) {
                                    Reader inputStreamReader2 = new InputStreamReader(errorStream, charset);
                                    BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                                    try {
                                        String strZ2 = i4.b.Z(bufferedReader2);
                                        i2.f.m(bufferedReader2, null);
                                        str = strZ2;
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            i2.f.m(bufferedReader2, th3);
                                            throw th4;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            httpURLConnection.getResponseCode();
                            handler = new Handler(Looper.getMainLooper());
                            m3Var = new m3(pVar, str, i7);
                        }
                        handler.post(m3Var);
                        return;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            i2.f.m(outputStream, th5);
                            throw th6;
                        }
                    }
                } catch (Exception e6) {
                    new Handler(Looper.getMainLooper()).post(new n3(pVar, e6, i6));
                    return;
                }
            case 1:
                i4.b.p(s3Var, "this$0");
                i4.b.p(pVar, "$callback");
                s3Var.j(pVar);
                return;
            default:
                i4.b.p(s3Var, "this$0");
                i4.b.p(pVar, "$callback");
                s3Var.j(pVar);
                return;
        }
    }
}
