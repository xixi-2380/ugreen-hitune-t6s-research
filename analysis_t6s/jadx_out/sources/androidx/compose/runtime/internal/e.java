package androidx.compose.runtime.internal;

import A.o;
import androidx.compose.runtime.AbstractC0696p0;
import androidx.compose.runtime.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends A.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f10762g;

    @Override // A.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0696p0) {
            return super.containsKey((AbstractC0696p0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof T0) {
            return super.containsValue((T0) obj);
        }
        return false;
    }

    @Override // A.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0696p0) {
            return (T0) super.get((AbstractC0696p0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0696p0) ? obj2 : (T0) super.getOrDefault((AbstractC0696p0) obj, (T0) obj2);
    }

    @Override // A.e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final f build() {
        o oVar = this.c;
        f fVar = this.f10762g;
        if (oVar != fVar.c) {
            this.f14b = new D.b();
            fVar = new f(this.c, d());
        }
        this.f10762g = fVar;
        return fVar;
    }

    @Override // A.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0696p0) {
            return (T0) super.remove((AbstractC0696p0) obj);
        }
        return null;
    }
}
