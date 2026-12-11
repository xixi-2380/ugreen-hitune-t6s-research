package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends f implements yc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f34107b;

    public h(kotlin.reflect.jvm.internal.impl.name.h hVar, Object[] objArr) {
        super(hVar);
        this.f34107b = objArr;
    }

    public final ArrayList a() {
        f kVar;
        Object[] objArr = this.f34107b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            kotlin.jvm.internal.h.d(obj);
            Class<?> cls = obj.getClass();
            List list = d.f34101a;
            if (Enum.class.isAssignableFrom(cls)) {
                kVar = new o(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                kVar = new g(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                kVar = new h(null, (Object[]) obj);
            } else {
                kVar = obj instanceof Class ? new k(null, (Class) obj) : new q(null, obj);
            }
            arrayList.add(kVar);
        }
        return arrayList;
    }
}
