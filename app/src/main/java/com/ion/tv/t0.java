package com.ion.tv;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4471c;

    public t0(byte[] bArr, String str, boolean z5) {
        this.f4469a = bArr;
        this.f4470b = str;
        this.f4471c = z5;
    }

    public final byte[] a() {
        return this.f4469a;
    }

    public final boolean b() {
        return this.f4471c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return i4.b.b(this.f4469a, t0Var.f4469a) && i4.b.b(this.f4470b, t0Var.f4470b) && this.f4471c == t0Var.f4471c;
    }

    public final int hashCode() {
        byte[] bArr = this.f4469a;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        String str = this.f4470b;
        return Boolean.hashCode(this.f4471c) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PlaylistDownloadResult(bytes=" + Arrays.toString(this.f4469a) + ", etag=" + this.f4470b + ", notModified=" + this.f4471c + ')';
    }
}
