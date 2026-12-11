package androidx.compose.runtime.internal;

import A.o;
import androidx.compose.runtime.AbstractC0696p0;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends A.c implements InterfaceC0688l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f10763f = new f(o.f33e, 0);

    @Override // A.c, p296z.d
    public final p296z.c builder() {
        e eVar = new e(this);
        eVar.f10762g = this;
        return eVar;
    }

    @Override // A.c, kotlin.collections.AbstractC1938h, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0696p0) {
            return super.containsKey((AbstractC0696p0) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC1938h, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof T0) {
            return super.containsValue((T0) obj);
        }
        return false;
    }

    @Override // A.c
    /* JADX INFO: renamed from: f */
    public final A.e builder() {
        e eVar = new e(this);
        eVar.f10762g = this;
        return eVar;
    }

    @Override // A.c, java.util.Map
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
}
