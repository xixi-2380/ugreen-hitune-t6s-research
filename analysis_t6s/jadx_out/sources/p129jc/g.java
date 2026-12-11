package p129jc;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends v implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f33598f;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Constructor constructor, Object obj, int i3) {
        this.f33597e = i3;
        switch (i3) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                h.f(declaringClass, "getDeclaringClass(...)");
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                h.f(genericParameterTypes, "getGenericParameterTypes(...)");
                super(constructor, declaringClass, null, genericParameterTypes);
                this.f33598f = obj;
                break;
            default:
                Class declaringClass2 = constructor.getDeclaringClass();
                h.f(declaringClass2, "getDeclaringClass(...)");
                Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                h.f(genericParameterTypes2, "getGenericParameterTypes(...)");
                super(constructor, declaringClass2, null, (Type[]) (genericParameterTypes2.length <= 2 ? new Type[0] : p.n0(genericParameterTypes2, 1, genericParameterTypes2.length - 1)));
                this.f33598f = obj;
                break;
        }
    }

    @Override // p129jc.f
    public final Object call(Object[] args) {
        switch (this.f33597e) {
            case 0:
                h.g(args, "args");
                b.q(this, args);
                Constructor constructor = (Constructor) this.f33610a;
                p016b2.b bVar = new p016b2.b(3);
                bVar.b(this.f33598f);
                bVar.c(args);
                bVar.b(null);
                ArrayList arrayList = bVar.f13791a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                h.g(args, "args");
                b.q(this, args);
                Constructor constructor2 = (Constructor) this.f33610a;
                p016b2.b bVar2 = new p016b2.b(2);
                bVar2.b(this.f33598f);
                bVar2.c(args);
                ArrayList arrayList2 = bVar2.f13791a;
                return constructor2.newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
