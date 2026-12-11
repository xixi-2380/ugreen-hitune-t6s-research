package p224rc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f37539a;

    public f(n javaElement) {
        h.g(javaElement, "javaElement");
        this.f37539a = javaElement;
    }

    public final String toString() {
        return f.class.getName() + ": " + this.f37539a;
    }
}
