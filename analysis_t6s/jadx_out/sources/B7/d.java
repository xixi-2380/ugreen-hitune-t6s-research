package B7;

import com.squareup.moshi.C;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements WildcardType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f344b;

    public d(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            e.b(typeArr[0]);
            this.f344b = null;
            this.f343a = e.a(typeArr[0]);
            return;
        }
        typeArr2[0].getClass();
        e.b(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.f344b = e.a(typeArr2[0]);
        this.f343a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && C.b(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f344b;
        return type != null ? new Type[]{type} : e.f346b;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f343a};
    }

    public final int hashCode() {
        Type type = this.f344b;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f343a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f344b;
        if (type != null) {
            return "? super " + e.j(type);
        }
        Type type2 = this.f343a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + e.j(type2);
    }
}
