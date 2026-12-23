package com.ion.tv;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f4425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f4429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f4430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Map f4431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f4432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4433r;

    public o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i5) {
        String str12 = (i5 & 16) != 0 ? "" : str5;
        String str13 = (i5 & 32) != 0 ? "" : str6;
        String str14 = (i5 & 64) != 0 ? "" : str7;
        String str15 = (i5 & 128) != 0 ? "" : str8;
        String str16 = (i5 & 256) != 0 ? "" : str9;
        String str17 = (i5 & 512) != 0 ? "" : str10;
        String str18 = (i5 & 1024) != 0 ? "" : null;
        String str19 = (i5 & 2048) != 0 ? "" : null;
        String str20 = (i5 & 4096) != 0 ? "" : null;
        String str21 = (i5 & 8192) != 0 ? "" : null;
        String str22 = (i5 & 16384) == 0 ? str11 : "";
        LinkedHashMap linkedHashMap = (32768 & i5) != 0 ? new LinkedHashMap() : null;
        ArrayList arrayList = (i5 & 65536) != 0 ? new ArrayList() : null;
        i4.b.p(str, "name");
        i4.b.p(str3, "logoUrl");
        i4.b.p(str12, "tvgId");
        i4.b.p(str13, "eventName");
        i4.b.p(str14, "eventTime");
        i4.b.p(str15, "eventDuration");
        i4.b.p(str16, "displayName");
        i4.b.p(str17, "serverName");
        i4.b.p(str18, "clearKeyKid");
        i4.b.p(str19, "clearKeyKey");
        i4.b.p(str20, "drmLicenseType");
        i4.b.p(str21, "drmLicenseUrl");
        i4.b.p(str22, "drmId");
        i4.b.p(linkedHashMap, "headers");
        i4.b.p(arrayList, "sources");
        this.f4416a = str;
        this.f4417b = str2;
        this.f4418c = str3;
        this.f4419d = str4;
        this.f4420e = str12;
        this.f4421f = str13;
        this.f4422g = str14;
        this.f4423h = str15;
        this.f4424i = str16;
        this.f4425j = str17;
        this.f4426k = str18;
        this.f4427l = str19;
        this.f4428m = str20;
        this.f4429n = str21;
        this.f4430o = str22;
        this.f4431p = linkedHashMap;
        this.f4432q = arrayList;
        this.f4433r = 0;
    }

    public final int a() {
        return this.f4433r;
    }

    public final String b() {
        return this.f4427l;
    }

    public final String c() {
        return this.f4426k;
    }

    public final String d() {
        return this.f4430o;
    }

    public final String e() {
        return this.f4428m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return i4.b.b(this.f4416a, oVar.f4416a) && i4.b.b(this.f4417b, oVar.f4417b) && i4.b.b(this.f4418c, oVar.f4418c) && i4.b.b(this.f4419d, oVar.f4419d) && i4.b.b(this.f4420e, oVar.f4420e) && i4.b.b(this.f4421f, oVar.f4421f) && i4.b.b(this.f4422g, oVar.f4422g) && i4.b.b(this.f4423h, oVar.f4423h) && i4.b.b(this.f4424i, oVar.f4424i) && i4.b.b(this.f4425j, oVar.f4425j) && i4.b.b(this.f4426k, oVar.f4426k) && i4.b.b(this.f4427l, oVar.f4427l) && i4.b.b(this.f4428m, oVar.f4428m) && i4.b.b(this.f4429n, oVar.f4429n) && i4.b.b(this.f4430o, oVar.f4430o) && i4.b.b(this.f4431p, oVar.f4431p) && i4.b.b(this.f4432q, oVar.f4432q) && this.f4433r == oVar.f4433r;
    }

    public final String f() {
        return this.f4429n;
    }

    public final String g() {
        return this.f4421f;
    }

    public final Map h() {
        return this.f4431p;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4433r) + ((this.f4432q.hashCode() + ((this.f4431p.hashCode() + android.support.v4.media.session.a.b(this.f4430o, android.support.v4.media.session.a.b(this.f4429n, android.support.v4.media.session.a.b(this.f4428m, android.support.v4.media.session.a.b(this.f4427l, android.support.v4.media.session.a.b(this.f4426k, android.support.v4.media.session.a.b(this.f4425j, android.support.v4.media.session.a.b(this.f4424i, android.support.v4.media.session.a.b(this.f4423h, android.support.v4.media.session.a.b(this.f4422g, android.support.v4.media.session.a.b(this.f4421f, android.support.v4.media.session.a.b(this.f4420e, android.support.v4.media.session.a.b(this.f4419d, android.support.v4.media.session.a.b(this.f4418c, android.support.v4.media.session.a.b(this.f4417b, this.f4416a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31);
    }

    public final String i() {
        return this.f4416a;
    }

    public final List j() {
        return this.f4432q;
    }

    public final String k() {
        return this.f4420e;
    }

    public final String l() {
        return this.f4417b;
    }

    public final void m(int i5) {
        if (i5 >= 0) {
            List list = this.f4432q;
            if (i5 < list.size()) {
                this.f4433r = i5;
                i4 i4Var = (i4) list.get(i5);
                this.f4417b = i4Var.f4367b;
                this.f4426k = i4Var.f4368c;
                this.f4427l = i4Var.f4369d;
                this.f4428m = i4Var.f4370e;
                this.f4429n = i4Var.f4371f;
                this.f4430o = i4Var.f4372g;
                Map map = this.f4431p;
                map.clear();
                map.putAll(i4Var.f4373h);
            }
        }
    }

    public final void n(int i5) {
        this.f4433r = i5;
    }

    public final void o(String str) {
        i4.b.p(str, "<set-?>");
        this.f4428m = str;
    }

    public final void p(String str) {
        i4.b.p(str, "<set-?>");
        this.f4429n = str;
    }

    public final void q(String str) {
        i4.b.p(str, "<set-?>");
        this.f4416a = str;
    }

    public final void r(String str) {
        i4.b.p(str, "<set-?>");
        this.f4417b = str;
    }

    public final String toString() {
        return "M3UChannel(name=" + this.f4416a + ", url=" + this.f4417b + ", logoUrl=" + this.f4418c + ", groupTitle=" + this.f4419d + ", tvgId=" + this.f4420e + ", eventName=" + this.f4421f + ", eventTime=" + this.f4422g + ", eventDuration=" + this.f4423h + ", displayName=" + this.f4424i + ", serverName=" + this.f4425j + ", clearKeyKid=" + this.f4426k + ", clearKeyKey=" + this.f4427l + ", drmLicenseType=" + this.f4428m + ", drmLicenseUrl=" + this.f4429n + ", drmId=" + this.f4430o + ", headers=" + this.f4431p + ", sources=" + this.f4432q + ", activeSourceIndex=" + this.f4433r + ')';
    }
}
