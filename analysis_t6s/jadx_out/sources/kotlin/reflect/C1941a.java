package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: renamed from: kotlin.reflect.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1941a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f33915a;

    public C1941a(Type elementType) {
        kotlin.jvm.internal.h.g(elementType, "elementType");
        this.f33915a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return kotlin.jvm.internal.h.b(this.f33915a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f33915a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return G.a(this.f33915a) + CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public final int hashCode() {
        return this.f33915a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
