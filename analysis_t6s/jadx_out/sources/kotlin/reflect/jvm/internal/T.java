package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class T implements Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type[] f33949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33950b;

    public T(Type[] types) {
        kotlin.jvm.internal.h.g(types, "types");
        this.f33949a = types;
        this.f33950b = Arrays.hashCode(types);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof T) {
            return Arrays.equals(this.f33949a, ((T) obj).f33949a);
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return kotlin.collections.p.E0(this.f33949a, ", ", "[", "]", null, 56);
    }

    public final int hashCode() {
        return this.f33950b;
    }

    public final String toString() {
        return getTypeName();
    }
}
