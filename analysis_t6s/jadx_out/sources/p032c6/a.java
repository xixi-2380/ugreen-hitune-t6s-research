package p032c6;

import Z5.j;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f14141b;

    public a(String str, d dVar) {
        this.f14140a = str;
        this.f14141b = dVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14140a.equals(aVar.f14140a) && this.f14141b.equals(aVar.f14141b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f14140a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map.Entry
    public final Object getValue() {
        return (j) this.f14141b.get();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f14141b.hashCode() + (this.f14140a.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
