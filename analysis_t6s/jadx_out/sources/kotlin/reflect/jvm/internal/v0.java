package kotlin.reflect.jvm.internal;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class v0 extends kotlin.jvm.internal.l {
    public static D l(CallableReference callableReference) {
        InterfaceC1946f owner = callableReference.getOwner();
        return owner instanceof D ? (D) owner : C1954d.f33977b;
    }

    @Override // kotlin.jvm.internal.l
    public final InterfaceC1947g a(FunctionReference functionReference) {
        D dL = l(functionReference);
        String name = functionReference.getName();
        String signature = functionReference.getSignature();
        Object boundReceiver = functionReference.getBoundReceiver();
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(signature, "signature");
        return new F(dL, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.l
    public final InterfaceC1944d b(Class cls) {
        return AbstractC1953c.a(cls);
    }

    @Override // kotlin.jvm.internal.l
    public final InterfaceC1946f c(Class jClass, String str) {
        Object objPutIfAbsent;
        p095h3.c cVar = AbstractC1953c.f33975a;
        kotlin.jvm.internal.h.g(jClass, "jClass");
        p095h3.c cVar2 = AbstractC1953c.f33976b;
        cVar2.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVar2.c;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((Function1) cVar2.f30783b).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        return (InterfaceC1946f) objInvoke;
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.j d(MutablePropertyReference0 mutablePropertyReference0) {
        return new H(l(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.l e(MutablePropertyReference1 mutablePropertyReference1) {
        return new J(l(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.n f(MutablePropertyReference2 mutablePropertyReference2) {
        return new L(l(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.t g(PropertyReference0 propertyReference0) {
        return new X(l(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.v h(PropertyReference1 propertyReference1) {
        return new C1950a0(l(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.l
    public final kotlin.reflect.x i(PropertyReference2 propertyReference2) {
        return new d0(l(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.l
    public final String j(kotlin.jvm.internal.f fVar) throws IOException {
        F fB;
        F fG = kotlin.reflect.jvm.a.g(fVar);
        if (fG == null || (fB = A0.b(fG)) == null) {
            return super.j(fVar);
        }
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
        InterfaceC1977s interfaceC1977sM = fB.g();
        StringBuilder sb2 = new StringBuilder();
        x0.a(sb2, interfaceC1977sM);
        List listN = interfaceC1977sM.N();
        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
        kotlin.collections.s.H0(listN, sb2, ", ", "(", ")", C1951b.f33971i, 48);
        sb2.append(" -> ");
        AbstractC2037w returnType = interfaceC1977sM.getReturnType();
        kotlin.jvm.internal.h.d(returnType);
        sb2.append(x0.d(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    @Override // kotlin.jvm.internal.l
    public final String k(Lambda lambda) {
        return j(lambda);
    }
}
