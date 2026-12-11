package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f33923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33924b;

    public B0(ClassLoader classLoader) {
        this.f33923a = new WeakReference(classLoader);
        this.f33924b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B0) && this.f33923a.get() == ((B0) obj).f33923a.get();
    }

    public final int hashCode() {
        return this.f33924b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f33923a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
