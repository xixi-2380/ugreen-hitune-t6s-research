package p129jc;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.p;
import kotlin.collections.t;
import p016b2.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Member f33610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f33611b;
    public final Class c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33612d;

    /* JADX WARN: Code duplicated, block: B:6:0x0029  */
    public v(Member member, Type type, Class cls, Type[] typeArr) {
        List listQ0;
        this.f33610a = member;
        this.f33611b = type;
        this.c = cls;
        if (cls != null) {
            b bVar = new b(2);
            bVar.b(cls);
            bVar.c(typeArr);
            ArrayList arrayList = bVar.f13791a;
            listQ0 = t.b0(arrayList.toArray(new Type[arrayList.size()]));
            listQ0 = listQ0 == null ? p.Q0(typeArr) : listQ0;
        }
        this.f33612d = listQ0;
    }

    @Override // p129jc.f
    public final List a() {
        return this.f33612d;
    }

    @Override // p129jc.f
    public final Member b() {
        return this.f33610a;
    }

    public void c(Object[] objArr) {
        p000a.b.q(this, objArr);
    }

    public final void d(Object obj) {
        if (obj == null || !this.f33610a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        return this.f33611b;
    }
}
