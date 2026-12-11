package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Nc.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f34658m;

    static {
        C2002h c2002h = new C2002h();
        Cc.b.a(c2002h);
        p packageFqName = Cc.b.f721a;
        h.f(packageFqName, "packageFqName");
        p constructorAnnotation = Cc.b.c;
        h.f(constructorAnnotation, "constructorAnnotation");
        p classAnnotation = Cc.b.f722b;
        h.f(classAnnotation, "classAnnotation");
        p functionAnnotation = Cc.b.f723d;
        h.f(functionAnnotation, "functionAnnotation");
        p propertyAnnotation = Cc.b.f724e;
        h.f(propertyAnnotation, "propertyAnnotation");
        p propertyGetterAnnotation = Cc.b.f725f;
        h.f(propertyGetterAnnotation, "propertyGetterAnnotation");
        p propertySetterAnnotation = Cc.b.f726g;
        h.f(propertySetterAnnotation, "propertySetterAnnotation");
        p enumEntryAnnotation = Cc.b.f728i;
        h.f(enumEntryAnnotation, "enumEntryAnnotation");
        p compileTimeValue = Cc.b.f727h;
        h.f(compileTimeValue, "compileTimeValue");
        p parameterAnnotation = Cc.b.j;
        h.f(parameterAnnotation, "parameterAnnotation");
        p typeAnnotation = Cc.b.k;
        h.f(typeAnnotation, "typeAnnotation");
        p typeParameterAnnotation = Cc.b.f729l;
        h.f(typeParameterAnnotation, "typeParameterAnnotation");
        f34658m = new a(c2002h, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public static String a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        String strB;
        h.g(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(x.r0('.', fqName.b(), '/'));
        sb2.append('/');
        if (fqName.d()) {
            strB = "default-package";
        } else {
            strB = fqName.f().b();
            h.f(strB, "asString(...)");
        }
        sb2.append(strB.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}
