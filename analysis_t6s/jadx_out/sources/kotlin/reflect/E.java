package kotlin.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.reflect.jvm.internal.q0;
import kotlin.reflect.jvm.internal.t0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E implements TypeVariable, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f33911a;

    public E(A a2) {
        this.f33911a = a2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        t0 t0Var = ((q0) this.f33911a).f34940b;
        y yVar = q0.f34938d[0];
        Object objInvoke = t0Var.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(G.c((z) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError(D0.c.k("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f33911a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return ((q0) this.f33911a).a();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return getName();
    }

    public final int hashCode() {
        getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return getName();
    }
}
