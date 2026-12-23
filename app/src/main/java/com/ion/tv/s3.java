package com.ion.tv;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.media3.common.C;
import androidx.media3.exoplayer.dash.DashMediaSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class s3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f4460f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f4462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f4463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.activity.d f4464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4465e;

    public s3(Context context) {
        i4.b.p(context, "context");
        this.f4461a = context;
        this.f4462b = context.getSharedPreferences("ui_prefs", 0);
        this.f4463c = new Handler(Looper.getMainLooper());
        this.f4465e = "";
    }

    public final String a() {
        Signature[] apkContentsSigners;
        try {
            int i5 = Build.VERSION.SDK_INT;
            Signature signature = null;
            Context context = this.f4461a;
            if (i5 >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null && apkContentsSigners.length != 0) {
                    signature = apkContentsSigners[0];
                }
            } else {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0) {
                    signature = signatureArr[0];
                }
            }
            if (signature == null) {
                return "unknown";
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
            i4.b.m(bArrDigest);
            return kotlin.text.y.i1(16, kotlin.collections.k.C0(bArrDigest, "", o3.INSTANCE));
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!h() && System.currentTimeMillis() - jCurrentTimeMillis < 5000) {
            try {
                Thread.sleep(300L);
            } catch (InterruptedException unused) {
            }
        }
        System.currentTimeMillis();
        h();
        h();
    }

    public final String c() {
        if (f().length() > 0) {
            return f();
        }
        String string = this.f4461a.getSharedPreferences("playlist_cache", 0).getString("cached_drm_base", "");
        if (string == null) {
            string = "";
        }
        return string.length() > 0 ? kotlin.text.x.e1(string).concat("/view.php") : "";
    }

    public final String d() {
        SharedPreferences sharedPreferences = this.f4462b;
        String string = sharedPreferences.getString("vid", null);
        long j5 = sharedPreferences.getLong("vx", 0L);
        if (string == null || System.currentTimeMillis() >= j5) {
            return null;
        }
        return string;
    }

    public final String e() throws NoSuchAlgorithmException {
        String string;
        SharedPreferences sharedPreferences = this.f4462b;
        String string2 = sharedPreferences.getString("rid", "");
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() != 0) {
            return string2;
        }
        Context context = this.f4461a;
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                string = "";
            }
        } catch (Exception unused) {
        }
        String string3 = UUID.randomUUID().toString();
        i4.b.o(string3, "toString(...)");
        String str = string + '_' + kotlin.text.y.i1(8, kotlin.text.x.Q0(string3, "-", "", false)) + '_' + context.getPackageName();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(kotlin.text.a.f5945a);
        i4.b.o(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        i4.b.m(bArrDigest);
        String strI1 = kotlin.text.y.i1(32, kotlin.collections.k.C0(bArrDigest, "", p3.INSTANCE));
        sharedPreferences.edit().putString("rid", strI1).apply();
        return strI1;
    }

    public final String f() {
        if (this.f4465e.length() == 0) {
            String string = this.f4462b.getString("lu", "");
            this.f4465e = string != null ? string : "";
        }
        if (kotlin.text.x.w0(this.f4465e, "session.php", false)) {
            this.f4465e = kotlin.text.x.Q0(this.f4465e, "session.php", "view.php", false);
        }
        return this.f4465e;
    }

    public final void g() {
        androidx.activity.d dVar = this.f4464d;
        if (dVar != null) {
            this.f4463c.removeCallbacks(dVar);
        }
        this.f4462b.edit().remove("vid").remove("vx").remove("sk").apply();
    }

    public final boolean h() {
        if (d() != null) {
            byte[] bytes = null;
            String string = this.f4462b.getString("sk", null);
            if (string != null) {
                bytes = string.getBytes(kotlin.text.a.f5945a);
                i4.b.o(bytes, "getBytes(...)");
            }
            if (bytes != null) {
                return true;
            }
        }
        return false;
    }

    public final void i(k4.p pVar) {
        new Thread(new androidx.emoji2.text.m(this, 16, pVar, this.f4462b.getString("vid", null))).start();
    }

    public final void j(k4.p pVar) {
        i4.b.p(pVar, "callback");
        new Thread(new l3(this, pVar, 0)).start();
    }

    public final void k(long j5) {
        androidx.activity.d dVar = this.f4464d;
        Handler handler = this.f4463c;
        if (dVar != null) {
            handler.removeCallbacks(dVar);
        }
        androidx.activity.d dVar2 = new androidx.activity.d(this, 20);
        this.f4464d = dVar2;
        handler.postDelayed(dVar2, Math.max(j5, DashMediaSource.DEFAULT_FALLBACK_TARGET_LIVE_OFFSET_MS));
        long jMax = Math.max(j5, DashMediaSource.DEFAULT_FALLBACK_TARGET_LIVE_OFFSET_MS) / ((long) 1000);
    }

    public final void l(String str) {
        i4.b.p(str, FirebaseAnalytics.Param.VALUE);
        if (kotlin.text.x.w0(str, "session.php", false)) {
            str = kotlin.text.x.Q0(str, "session.php", "view.php", false);
        }
        this.f4465e = str;
        if (str.length() > 0) {
            this.f4462b.edit().putString("lu", this.f4465e).apply();
        }
    }

    public final LinkedHashMap m(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strD = d();
        if (strD == null) {
            return linkedHashMap;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        linkedHashMap.put("View-State", strD);
        linkedHashMap.put("Render-Seq", strValueOf);
        try {
            byte[] bytes = null;
            String string = this.f4462b.getString("sk", null);
            if (string != null) {
                bytes = string.getBytes(kotlin.text.a.f5945a);
                i4.b.o(bytes, "getBytes(...)");
            }
            if (bytes == null) {
                return linkedHashMap;
            }
            Mac mac = Mac.getInstance(l2.b.a());
            mac.init(new SecretKeySpec(bytes, l2.b.a()));
            byte[] bytes2 = (strD + strValueOf + str).getBytes(kotlin.text.a.f5945a);
            i4.b.o(bytes2, "getBytes(...)");
            byte[] bArrDoFinal = mac.doFinal(bytes2);
            i4.b.m(bArrDoFinal);
            linkedHashMap.put("Paint-Layer", kotlin.collections.k.C0(bArrDoFinal, "", q3.INSTANCE));
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public final String n(String str) {
        Signature signature;
        Signature[] apkContentsSigners;
        byte[] bArrDigest = null;
        try {
            int i5 = Build.VERSION.SDK_INT;
            Context context = this.f4461a;
            if (i5 >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null || apkContentsSigners.length == 0) {
                    signature = null;
                } else {
                    signature = apkContentsSigners[0];
                }
            } else {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr == null || signatureArr.length == 0) {
                    signature = null;
                } else {
                    signature = signatureArr[0];
                }
            }
            if (signature != null) {
                bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
            }
        } catch (Exception unused) {
        }
        if (bArrDigest == null) {
            return "";
        }
        Mac mac = Mac.getInstance(l2.b.a());
        mac.init(new SecretKeySpec(bArrDigest, l2.b.a()));
        byte[] bytes = str.getBytes(kotlin.text.a.f5945a);
        i4.b.o(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        i4.b.o(bArrDoFinal, "doFinal(...)");
        return kotlin.collections.k.C0(bArrDoFinal, "", r3.INSTANCE);
    }
}
