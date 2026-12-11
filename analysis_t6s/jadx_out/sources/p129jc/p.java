package p129jc;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.h;
import kotlin.m;
import p000a.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33604e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33605f;

    public /* synthetic */ p(Method method, boolean z10, int i3) {
        this(method, (i3 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10, method.getGenericParameterTypes());
    }

    @Override // p129jc.v
    public void c(Object[] args) {
        switch (this.f33604e) {
            case 0:
                h.g(args, "args");
                b.q(this, args);
                if (this.f33605f && kotlin.collections.p.F0(args) == null) {
                    throw new IllegalArgumentException("null is not allowed as a value for this property.");
                }
                return;
            default:
                super.c(args);
                return;
        }
    }

    @Override // p129jc.f
    public Object call(Object[] args) throws IllegalAccessException {
        h.g(args, "args");
        c(args);
        ((Field) this.f33610a).set(this.c != null ? kotlin.collections.p.u0(args) : null, kotlin.collections.p.F0(args));
        return m.f33901a;
    }

    public Object e(Object obj, Object[] args) {
        h.g(args, "args");
        return this.f33605f ? m.f33901a : ((Method) this.f33610a).invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Method method, boolean z10, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        h.f(genericReturnType, "getGenericReturnType(...)");
        super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr);
        this.f33605f = genericReturnType.equals(Void.TYPE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Field field, boolean z10, boolean z11) {
        Class TYPE = Void.TYPE;
        h.f(TYPE, "TYPE");
        super(field, TYPE, z11 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
        this.f33605f = z10;
    }
}
