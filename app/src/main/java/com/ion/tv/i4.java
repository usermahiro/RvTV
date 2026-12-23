package com.ion.tv;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f4373h;

    public i4(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        i4.b.p(str, "sourceName");
        i4.b.p(str3, "clearKeyKid");
        i4.b.p(str4, "clearKeyKey");
        i4.b.p(str5, "drmLicenseType");
        i4.b.p(str6, "drmLicenseUrl");
        i4.b.p(str7, "drmId");
        this.f4366a = str;
        this.f4367b = str2;
        this.f4368c = str3;
        this.f4369d = str4;
        this.f4370e = str5;
        this.f4371f = str6;
        this.f4372g = str7;
        this.f4373h = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return i4.b.b(this.f4366a, i4Var.f4366a) && i4.b.b(this.f4367b, i4Var.f4367b) && i4.b.b(this.f4368c, i4Var.f4368c) && i4.b.b(this.f4369d, i4Var.f4369d) && i4.b.b(this.f4370e, i4Var.f4370e) && i4.b.b(this.f4371f, i4Var.f4371f) && i4.b.b(this.f4372g, i4Var.f4372g) && i4.b.b(this.f4373h, i4Var.f4373h);
    }

    public final int hashCode() {
        return this.f4373h.hashCode() + android.support.v4.media.session.a.b(this.f4372g, android.support.v4.media.session.a.b(this.f4371f, android.support.v4.media.session.a.b(this.f4370e, android.support.v4.media.session.a.b(this.f4369d, android.support.v4.media.session.a.b(this.f4368c, android.support.v4.media.session.a.b(this.f4367b, this.f4366a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "StreamSource(sourceName=" + this.f4366a + ", url=" + this.f4367b + ", clearKeyKid=" + this.f4368c + ", clearKeyKey=" + this.f4369d + ", drmLicenseType=" + this.f4370e + ", drmLicenseUrl=" + this.f4371f + ", drmId=" + this.f4372g + ", headers=" + this.f4373h + ')';
    }
}
