package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.t;
import kotlin.reflect.v;
import kotlin.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class l {
    public InterfaceC1944d b(Class cls) {
        return new d(cls);
    }

    public InterfaceC1946f c(Class cls, String str) {
        return new j(cls, str);
    }

    public String j(f fVar) {
        String string = fVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(Lambda lambda) {
        return j(lambda);
    }

    public InterfaceC1947g a(FunctionReference functionReference) {
        return functionReference;
    }

    public kotlin.reflect.j d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public kotlin.reflect.l e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public kotlin.reflect.n f(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    public t g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public v h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public x i(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }
}
