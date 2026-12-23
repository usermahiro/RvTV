package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4392c;

    public k4(String str, String str2, long j5) {
        i4.b.p(str2, "rawHlsUrl");
        this.f4390a = str;
        this.f4391b = str2;
        this.f4392c = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return i4.b.b(this.f4390a, k4Var.f4390a) && i4.b.b(this.f4391b, k4Var.f4391b) && this.f4392c == k4Var.f4392c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4392c) + android.support.v4.media.session.a.b(this.f4391b, this.f4390a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "HlsCacheEntry(videoId=" + this.f4390a + ", rawHlsUrl=" + this.f4391b + ", fetchedAt=" + this.f4392c + ')';
    }
}
