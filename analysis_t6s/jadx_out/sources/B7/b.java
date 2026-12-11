package B7;

import com.squareup.moshi.C;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements GenericArrayType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f340a;

    public b(Type type) {
        this.f340a = e.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && C.b(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f340a;
    }

    public final int hashCode() {
        return this.f340a.hashCode();
    }

    public final String toString() {
        return e.j(this.f340a) + CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }
}
