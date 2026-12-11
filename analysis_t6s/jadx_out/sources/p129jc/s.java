package p129jc;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends p implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f33607g;

    /* JADX WARN: Illegal instructions before constructor call */
    public s(Method method, Object obj) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        h.f(genericParameterTypes, "getGenericParameterTypes(...)");
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : p.n0(genericParameterTypes, 1, genericParameterTypes.length)));
        this.f33607g = obj;
    }

    @Override // p129jc.p, p129jc.f
    public final Object call(Object[] args) {
        h.g(args, "args");
        b.q(this, args);
        p016b2.b bVar = new p016b2.b(2);
        bVar.b(this.f33607g);
        bVar.c(args);
        ArrayList arrayList = bVar.f13791a;
        return e(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
