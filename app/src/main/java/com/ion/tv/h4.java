package com.ion.tv;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f4365d;

    public h4(String str, byte[] bArr, long j5, Uri uri) {
        this.f4362a = str;
        this.f4363b = bArr;
        this.f4364c = j5;
        this.f4365d = uri;
    }

    public final byte[] a() {
        return this.f4363b;
    }

    public final long b() {
        return this.f4364c;
    }

    public final Uri c() {
        return this.f4365d;
    }

    public final String d() {
        return this.f4362a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return i4.b.b(this.f4362a, h4Var.f4362a) && i4.b.b(this.f4363b, h4Var.f4363b) && this.f4364c == h4Var.f4364c && i4.b.b(this.f4365d, h4Var.f4365d);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.f4364c) + ((Arrays.hashCode(this.f4363b) + (this.f4362a.hashCode() * 31)) * 31)) * 31;
        Uri uri = this.f4365d;
        return iHashCode + (uri == null ? 0 : uri.hashCode());
    }

    public final String toString() {
        return "Entry(url=" + this.f4362a + ", bytes=" + Arrays.toString(this.f4363b) + ", fetchedAt=" + this.f4364c + ", redirectedUri=" + this.f4365d + ')';
    }
}
