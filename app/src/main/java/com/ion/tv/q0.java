package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4451c;

    public q0(String str, String str2, int i5) {
        this.f4449a = str;
        this.f4450b = str2;
        this.f4451c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return i4.b.b(this.f4449a, q0Var.f4449a) && i4.b.b(this.f4450b, q0Var.f4450b) && this.f4451c == q0Var.f4451c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4451c) + android.support.v4.media.session.a.b(this.f4450b, this.f4449a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BannerItem(imageUrl=" + this.f4449a + ", clickUrl=" + this.f4450b + ", durationSec=" + this.f4451c + ')';
    }
}
