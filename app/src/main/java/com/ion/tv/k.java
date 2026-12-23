package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4388c;

    public k(String str, long j5, long j6) {
        this.f4386a = str;
        this.f4387b = j5;
        this.f4388c = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return i4.b.b(this.f4386a, kVar.f4386a) && this.f4387b == kVar.f4387b && this.f4388c == kVar.f4388c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4388c) + ((Long.hashCode(this.f4387b) + (this.f4386a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EpgProgram(title=" + this.f4386a + ", start=" + this.f4387b + ", stop=" + this.f4388c + ')';
    }
}
