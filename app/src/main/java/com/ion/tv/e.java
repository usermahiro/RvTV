package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4343c;

    public e(String str, String str2, String str3) {
        this.f4341a = str;
        this.f4342b = str2;
        this.f4343c = str3;
    }

    public final String a() {
        return this.f4341a;
    }

    public final String b() {
        return this.f4343c;
    }

    public final String c() {
        return this.f4342b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i4.b.b(this.f4341a, eVar.f4341a) && i4.b.b(this.f4342b, eVar.f4342b) && i4.b.b(this.f4343c, eVar.f4343c);
    }

    public final int hashCode() {
        return this.f4343c.hashCode() + android.support.v4.media.session.a.b(this.f4342b, this.f4341a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ClearKeyPattern(match=" + this.f4341a + ", replacePlay=" + this.f4342b + ", replaceKey=" + this.f4343c + ')';
    }
}
