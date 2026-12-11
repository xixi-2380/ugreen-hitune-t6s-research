package p129jc;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.collections.p;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l extends v {
    /* JADX WARN: Illegal instructions before constructor call */
    public l(Field field, boolean z10) {
        Type genericType = field.getGenericType();
        h.f(genericType, "getGenericType(...)");
        super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0]);
    }

    @Override // p129jc.f
    public Object call(Object[] args) {
        h.g(args, "args");
        c(args);
        return ((Field) this.f33610a).get(this.c != null ? p.u0(args) : null);
    }
}
