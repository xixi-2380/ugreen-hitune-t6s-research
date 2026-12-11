package kotlin.reflect.jvm.internal.impl.protobuf;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f34540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34541b;
    public final y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f34542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f34543e;

    public p(y yVar, Object obj, y yVar2, o oVar, Class cls) {
        if (yVar == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (oVar.c == WireFormat$FieldType.MESSAGE && yVar2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f34540a = yVar;
        this.f34541b = obj;
        this.c = yVar2;
        this.f34542d = oVar;
        if (q.class.isAssignableFrom(cls)) {
            this.f34543e = GeneratedMessageLite.getMethodOrDie(cls, "valueOf", Integer.TYPE);
        } else {
            this.f34543e = null;
        }
    }

    public final Object a(Object obj) {
        if (this.f34542d.c.getJavaType() != WireFormat$JavaType.ENUM) {
            return obj;
        }
        return GeneratedMessageLite.invokeOrDie(this.f34543e, null, (Integer) obj);
    }

    public final Object b(Object obj) {
        return this.f34542d.c.getJavaType() == WireFormat$JavaType.ENUM ? Integer.valueOf(((q) obj).getNumber()) : obj;
    }
}
