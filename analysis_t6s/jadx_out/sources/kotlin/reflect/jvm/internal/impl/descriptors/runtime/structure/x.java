package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends n implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable f34123a;

    public x(TypeVariable typeVariable) {
        kotlin.jvm.internal.h.g(typeVariable, "typeVariable");
        this.f34123a = typeVariable;
    }

    @Override // yc.b
    public final e a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.h.g(fqName, "fqName");
        TypeVariable typeVariable = this.f34123a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return p195p6.a.p(declaredAnnotations, fqName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return kotlin.jvm.internal.h.b(this.f34123a, ((x) obj).f34123a);
        }
        return false;
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f34123a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? EmptyList.INSTANCE : p195p6.a.s(declaredAnnotations);
    }

    public final int hashCode() {
        return this.f34123a.hashCode();
    }

    public final String toString() {
        return x.class.getName() + ": " + this.f34123a;
    }
}
