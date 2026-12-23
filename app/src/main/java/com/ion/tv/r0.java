package com.ion.tv;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class r0 {
    public static String a(String str) {
        i4.b.p(str, "rawUrl");
        return str.length() == 0 ? "" : kotlin.text.x.f1(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(kotlin.text.x.Q0(str, "[titik]", ".", true), "(titik)", ".", true), "{titik}", ".", true), "[dot]", ".", true), "(dot)", ".", true), "{dot}", ".", true), "[slash]", RemoteSettings.FORWARD_SLASH_STRING, true), "(slash)", RemoteSettings.FORWARD_SLASH_STRING, true), "{slash}", RemoteSettings.FORWARD_SLASH_STRING, true), "[titikdua]", ":", true), "(titikdua)", ":", true), "{titikdua}", ":", true), "[colon]", ":", true), "(colon)", ":", true), "{colon}", ":", true), "[tanya]", "?", true), "(tanya)", "?", true), "{tanya}", "?", true), "[dan]", "&", true), "(dan)", "&", true), "{dan}", "&", true), "[sama]", "=", true), "(sama)", "=", true), "{sama}", "=", true)).toString();
    }

    public static b4.f b(String str) {
        i4.b.p(str, "url");
        String strA = a(str);
        b4.f fVar = (b4.f) MainActivity.dynamicClearKeyMap.get(strA);
        if (fVar == null) {
            fVar = (b4.f) MainActivity.dynamicClearKeyMap.get(str);
        }
        if (fVar != null) {
            return fVar;
        }
        String str2 = MainActivity.activeUrl;
        b4.f fVar2 = MainActivity.activeClearKey;
        if (str2 != null && fVar2 != null) {
            String string = kotlin.text.x.f1(kotlin.text.x.d1(a(str2), "?")).toString();
            String string2 = kotlin.text.x.f1(kotlin.text.x.d1(strA, "?")).toString();
            if (kotlin.text.x.w0(string, kotlin.text.x.O0(RemoteSettings.FORWARD_SLASH_STRING, string2), true) || kotlin.text.x.w0(kotlin.text.x.O0(RemoteSettings.FORWARD_SLASH_STRING, string2), kotlin.text.x.a1(kotlin.text.x.a1(string, "://"), RemoteSettings.FORWARD_SLASH_STRING), true)) {
                return fVar2;
            }
        }
        String strO0 = kotlin.text.x.O0(RemoteSettings.FORWARD_SLASH_STRING, kotlin.text.x.f1(kotlin.text.x.d1(strA, "?")).toString());
        if (strO0.length() < 8) {
            return null;
        }
        for (Map.Entry entry : MainActivity.dynamicClearKeyMap.entrySet()) {
            String str3 = (String) entry.getKey();
            b4.f fVar3 = (b4.f) entry.getValue();
            String strA1 = kotlin.text.x.a1(kotlin.text.x.a1(kotlin.text.x.f1(kotlin.text.x.d1(a(str3), "?")).toString(), "://"), RemoteSettings.FORWARD_SLASH_STRING);
            if (strA1.length() > 0 && (kotlin.text.x.w0(strA1, strO0, true) || kotlin.text.x.w0(strO0, strA1, true))) {
                return fVar3;
            }
        }
        return null;
    }

    public static ConcurrentHashMap.KeySetView c() {
        return MainActivity.activeActualKids;
    }

    public static b4.f d() {
        return MainActivity.activeClearKey;
    }

    public static String e() {
        return MainActivity.activeDrmLicenseUrl;
    }

    public static String f() {
        return MainActivity.activeDrmType;
    }

    public static String g() {
        return MainActivity.activeUserAgent;
    }

    public static List h() {
        return MainActivity.clearKeyPatterns;
    }

    public static Map i() {
        return MainActivity.drmLicenseHeaders;
    }

    public static ConcurrentHashMap j() {
        return MainActivity.dynamicClearKeyMap;
    }

    public static boolean k(String str) {
        i4.b.p(str, "url");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        i4.b.o(lowerCase, "toLowerCase(...)");
        return kotlin.text.x.w0(lowerCase, "/play/live.php?mac=", false) || kotlin.text.x.w0(lowerCase, "/play/timeshift.php?mac=", false) || (kotlin.text.x.w0(lowerCase, "/streaming/channels/", false) && kotlin.text.x.w0(lowerCase, "mac=", false)) || kotlin.text.x.w0(lowerCase, "/stalker_portal/", false) || kotlin.text.x.w0(lowerCase, "/portal.php", false);
    }

    public static void l() {
        MainActivity.isActiveCbcs = false;
    }

    public static void m(b4.f fVar) {
        MainActivity.activeClearKey = fVar;
    }

    public static void n(String str) {
        i4.b.p(str, "<set-?>");
        MainActivity.activeDrmLicenseUrl = str;
    }

    public static void o(String str) {
        i4.b.p(str, "<set-?>");
        MainActivity.activeDrmType = str;
    }

    public static void p(String str) {
        MainActivity.activeUrl = str;
    }

    public static void q(String str) {
        i4.b.p(str, "<set-?>");
        MainActivity.activeUserAgent = str;
    }

    public static void r(LinkedHashMap linkedHashMap) {
        MainActivity.drmLicenseHeaders = linkedHashMap;
    }
}
