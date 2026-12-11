package B7;

import com.squareup.moshi.C;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f342b;
    public final Type[] c;

    public c(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            Class<?> enclosingClass = ((Class) type2).getEnclosingClass();
            if (type != null) {
                if (enclosingClass == null || C.d(type) != enclosingClass) {
                    throw new IllegalArgumentException("unexpected owner type for " + type2 + ": " + type);
                }
            } else if (enclosingClass != null) {
                throw new IllegalArgumentException("unexpected owner type for " + type2 + ": null");
            }
        }
        this.f341a = type == null ? null : e.a(type);
        this.f342b = e.a(type2);
        this.c = (Type[]) typeArr.clone();
        int i3 = 0;
        while (true) {
            Type[] typeArr2 = this.c;
            if (i3 >= typeArr2.length) {
                return;
            }
            typeArr2[i3].getClass();
            e.b(this.c[i3]);
            Type[] typeArr3 = this.c;
            typeArr3[i3] = e.a(typeArr3[i3]);
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && C.b(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f341a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f342b;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.c) ^ this.f342b.hashCode();
        Set set = e.f345a;
        Type type = this.f341a;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.c;
        StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
        sb2.append(e.j(this.f342b));
        if (typeArr.length == 0) {
            return sb2.toString();
        }
        sb2.append("<");
        sb2.append(e.j(typeArr[0]));
        for (int i3 = 1; i3 < typeArr.length; i3++) {
            sb2.append(", ");
            sb2.append(e.j(typeArr[i3]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
