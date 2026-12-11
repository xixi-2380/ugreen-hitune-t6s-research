package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1975p implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1975p f34087b = new C1975p(0);
    public static final C1975p c = new C1975p(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1975p f34088d = new C1975p(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1975p f34089e = new C1975p(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1975p f34090f = new C1975p(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34091a;

    public /* synthetic */ C1975p(int i3) {
        this.f34091a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34091a) {
            case 0:
                kotlin.jvm.internal.h.g((kotlin.reflect.jvm.internal.impl.name.b) obj, "it");
                return 0;
            case 1:
                C it = (C) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return ((p201pc.B) it).f37178f;
            case 2:
                InterfaceC1969j it2 = (InterfaceC1969j) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return Boolean.valueOf(it2 instanceof InterfaceC1961b);
            case 3:
                InterfaceC1969j it3 = (InterfaceC1969j) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                return Boolean.valueOf(!(it3 instanceof InterfaceC1968i));
            default:
                InterfaceC1969j it4 = (InterfaceC1969j) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                List typeParameters = ((InterfaceC1961b) it4).getTypeParameters();
                kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
                return kotlin.collections.s.u0(typeParameters);
        }
    }
}
