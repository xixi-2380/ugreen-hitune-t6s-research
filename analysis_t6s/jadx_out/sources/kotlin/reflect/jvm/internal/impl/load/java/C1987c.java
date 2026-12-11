package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import p201pc.Q;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1987c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1987c f34152b = new C1987c(0);
    public static final C1987c c = new C1987c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1987c f34153d = new C1987c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1987c f34154e = new C1987c(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1987c f34155f = new C1987c(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1987c f34156g = new C1987c(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1987c f34157h = new C1987c(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34158a;

    public /* synthetic */ C1987c(int i3) {
        this.f34158a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1962c interfaceC1962cB;
        String strM;
        boolean z10 = false;
        switch (this.f34158a) {
            case 0:
                InterfaceC1962c it = (InterfaceC1962c) obj;
                int i3 = d.f34159l;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(kotlin.collections.s.x0(com.th3rdwave.safeareacontext.g.m(it), C.f34145f));
            case 1:
                InterfaceC1962c it2 = (InterfaceC1962c) obj;
                int i10 = d.f34159l;
                kotlin.jvm.internal.h.g(it2, "it");
                if (it2 instanceof InterfaceC1977s) {
                    if (kotlin.collections.s.x0(com.th3rdwave.safeareacontext.g.m(it2), C.f34145f)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                InterfaceC1962c it3 = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                return Boolean.valueOf(ve.a.H(it3));
            case 3:
                return ((Q) ((U) obj)).getType();
            case 4:
                InterfaceC1962c it4 = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                return Boolean.valueOf(ve.a.H(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(it4)));
            case 5:
                InterfaceC1962c it5 = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it5, "it");
                int i11 = AbstractC1986b.f34151l;
                L l3 = (L) it5;
                if (p152lc.i.y(l3) && kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(l3, new Gc.o(l3, 4)) != null) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            default:
                InterfaceC1962c it6 = (InterfaceC1962c) obj;
                kotlin.jvm.internal.h.g(it6, "it");
                if (p152lc.i.y(it6)) {
                    int i12 = d.f34159l;
                    SpecialGenericSignatures$SpecialSignatureInfo specialGenericSignatures$SpecialSignatureInfo = null;
                    if (C.f34144e.contains(it6.getName()) && (interfaceC1962cB = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(it6, c)) != null && (strM = com.th3rdwave.safeareacontext.g.m(interfaceC1962cB)) != null) {
                        if (C.f34142b.contains(strM)) {
                            specialGenericSignatures$SpecialSignatureInfo = SpecialGenericSignatures$SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
                        } else {
                            specialGenericSignatures$SpecialSignatureInfo = ((SpecialGenericSignatures$TypeSafeBarrierDescription) E.K(strM, C.f34143d)) == SpecialGenericSignatures$TypeSafeBarrierDescription.NULL ? SpecialGenericSignatures$SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialGenericSignatures$SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
                        }
                    }
                    if (specialGenericSignatures$SpecialSignatureInfo != null) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
