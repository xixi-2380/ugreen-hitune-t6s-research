package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f34640b = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34641a;

    public /* synthetic */ b(int i3) {
        this.f34641a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f34641a) {
            case 0:
                InterfaceC1969j it = (InterfaceC1969j) obj;
                int i3 = c.f34642a;
                h.g(it, "it");
                return it.g();
            default:
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) obj;
                h.d(interfaceC1962c);
                return c.l(interfaceC1962c);
        }
    }
}
