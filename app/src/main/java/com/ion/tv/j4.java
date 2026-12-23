package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4385c;

    public j4(String str, String str2) {
        i4.b.p(str2, "name");
        this.f4383a = str;
        this.f4384b = str2;
        this.f4385c = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return i4.b.b(this.f4383a, j4Var.f4383a) && i4.b.b(this.f4384b, j4Var.f4384b) && this.f4385c == j4Var.f4385c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4385c) + android.support.v4.media.session.a.b(this.f4384b, this.f4383a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SubtitleOption(id=" + this.f4383a + ", name=" + this.f4384b + ", isSelected=" + this.f4385c + ')';
    }
}
