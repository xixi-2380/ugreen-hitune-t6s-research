package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends r implements yc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Constructor f34114a;

    public m(Constructor constructor) {
        this.f34114a = constructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r
    public final Member b() {
        return this.f34114a;
    }

    @Override // yc.e
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f34114a.getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new x(typeVariable));
        }
        return arrayList;
    }
}
