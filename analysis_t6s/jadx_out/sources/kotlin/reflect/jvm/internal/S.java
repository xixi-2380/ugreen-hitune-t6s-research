package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: loaded from: classes5.dex */
public final class S implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f33948b;

    public /* synthetic */ S(U u3, int i3) {
        this.f33947a = i3;
        this.f33948b = u3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        T t3;
        List listW0;
        switch (this.f33947a) {
            case 0:
                return A0.d(this.f33948b.a());
            default:
                U u3 = this.f33948b;
                kotlin.reflect.jvm.internal.impl.descriptors.H hA = u3.a();
                int i3 = u3.f33953b;
                r rVar = u3.f33952a;
                if ((hA instanceof p201pc.u) && kotlin.jvm.internal.h.b(A0.g(rVar.g()), hA) && rVar.g().getKind() == CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
                    InterfaceC1969j interfaceC1969jG = rVar.g().g();
                    kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class clsK = A0.k((InterfaceC1964e) interfaceC1969jG);
                    if (clsK != null) {
                        return clsK;
                    }
                    throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + hA);
                }
                p129jc.f fVarC = rVar.c();
                if (fVarC instanceof p129jc.B) {
                    if (rVar.j()) {
                        p129jc.B b10 = (p129jc.B) fVarC;
                        p119ic.i iVarC = b10.c(i3 + 1);
                        int i10 = b10.c(0).f31154b + 1;
                        listW0 = kotlin.collections.s.W0(new p119ic.i(iVarC.f31153a - i10, iVarC.f31154b - i10, 1), b10.f33580b.a());
                    } else {
                        p129jc.B b11 = (p129jc.B) fVarC;
                        listW0 = kotlin.collections.s.W0(b11.c(i3), b11.f33580b.a());
                    }
                    Type[] typeArr = (Type[]) listW0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) kotlin.collections.p.K0(typeArr2);
                    }
                    t3 = new T(typeArr2);
                } else {
                    if (!(fVarC instanceof p129jc.A)) {
                        return (Type) fVarC.a().get(i3);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((p129jc.A) fVarC).f33577d.get(i3)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) kotlin.collections.p.K0(typeArr3);
                    }
                    t3 = new T(typeArr3);
                }
                return t3;
        }
    }
}
