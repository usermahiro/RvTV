package com.ion.tv;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/usr/tmp/opencode/iontv/raw/classes.dex */
public final class w0 implements okhttp3.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f4496a;

    public w0(MainActivity mainActivity) {
        this.f4496a = mainActivity;
    }

    @Override // okhttp3.y
    public final okhttp3.i0 a(y4.f fVar) {
        Object next;
        String str;
        String strG1;
        String strA;
        String strA2;
        okhttp3.f0 f0Var = fVar.f8676e;
        okhttp3.e0 e0VarA = f0Var.a();
        String str2 = f0Var.f6729a.f6937h;
        okhttp3.u uVar = f0Var.f6731c;
        String strA3 = uVar.a("User-Agent");
        if (strA3 == null || strA3.length() == 0) {
            e0VarA.c("User-Agent", MainActivity.activeUserAgent.length() > 0 ? MainActivity.activeUserAgent : MainActivity.BROWSER_USER_AGENT);
        }
        if (kotlin.text.x.w0(str2, "googlevideo.com", false) || kotlin.text.x.w0(str2, "manifest.googlevideo", false)) {
            e0VarA.c("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");
            e0VarA.c("Referer", "https://www.youtube.com/");
            e0VarA.c("Origin", "https://www.youtube.com");
            e0VarA.f6726c.c("Sec-Fetch-Dest");
            e0VarA.f6726c.c("Sec-Fetch-Mode");
            e0VarA.f6726c.c("Sec-Fetch-Site");
        } else {
            MainActivity mainActivity = this.f4496a;
            Iterator it = mainActivity.refererMap.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.text.x.w0(str2, (CharSequence) ((Map.Entry) next).getKey(), true));
            Map.Entry entry = (Map.Entry) next;
            String str3 = entry != null ? (String) entry.getValue() : null;
            if (str3 == null) {
                str = (String) mainActivity.currentHeaders.get("Referer");
                if (str == null) {
                    str = (String) mainActivity.currentHeaders.get("referer");
                }
            } else {
                str = str3;
            }
            if (str != null && str.length() != 0 && ((strA2 = uVar.a("Referer")) == null || strA2.length() == 0)) {
                e0VarA.c("Referer", str);
            }
            if (!kotlin.text.x.w0(str2, "cloudfront.net", true) || kotlin.text.x.w0(str2, ".mpd", true)) {
                if ((str3 == null || (strG1 = kotlin.text.x.g1(str3, '/')) == null) && (strG1 = (String) mainActivity.currentHeaders.get("Origin")) == null) {
                    strG1 = (String) mainActivity.currentHeaders.get("origin");
                }
                if (strG1 != null && strG1.length() != 0 && ((strA = uVar.a("Origin")) == null || strA.length() == 0)) {
                    e0VarA.c("Origin", strG1);
                }
            }
        }
        return fVar.b(e0VarA.b());
    }
}
