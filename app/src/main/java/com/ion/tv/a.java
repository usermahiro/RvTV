package com.ion.tv;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4315c;

    public a(String str, String str2) {
        i4.b.p(str2, "name");
        this.f4313a = str;
        this.f4314b = str2;
        this.f4315c = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i4.b.b(this.f4313a, aVar.f4313a) && i4.b.b(this.f4314b, aVar.f4314b) && this.f4315c == aVar.f4315c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4315c) + android.support.v4.media.session.a.b(this.f4314b, this.f4313a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AudioOption(id=" + this.f4313a + ", name=" + this.f4314b + ", isSelected=" + this.f4315c + ')';
    }
}
