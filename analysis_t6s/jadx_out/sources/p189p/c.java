package p189p;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36942b;
    public c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f36943d;

    public c(Object obj, Object obj2) {
        this.f36941a = obj;
        this.f36942b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f36941a.equals(cVar.f36941a) && this.f36942b.equals(cVar.f36942b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f36941a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f36942b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f36941a.hashCode() ^ this.f36942b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f36941a + "=" + this.f36942b;
    }
}
