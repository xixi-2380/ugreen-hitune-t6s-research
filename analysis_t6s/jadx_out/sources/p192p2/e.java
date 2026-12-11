package p192p2;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36973a;

    public e(String str) {
        str.getClass();
        this.f36973a = str;
    }

    @Override // p192p2.a
    public final String a() {
        return this.f36973a;
    }

    @Override // p192p2.a
    public final boolean b(Uri uri) {
        return this.f36973a.contains(uri.toString());
    }

    @Override // p192p2.a
    public final boolean c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f36973a.equals(((e) obj).f36973a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36973a.hashCode();
    }

    public final String toString() {
        return this.f36973a;
    }
}
