package androidx.p011lifecycle;

import C0.f;
import kotlin.reflect.InterfaceC1944d;
import ve.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface k0 {
    default i0 a(InterfaceC1944d interfaceC1944d, f fVar) {
        return c(a.C(interfaceC1944d), fVar);
    }

    default i0 b(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default i0 c(Class cls, f fVar) {
        return b(cls);
    }
}
