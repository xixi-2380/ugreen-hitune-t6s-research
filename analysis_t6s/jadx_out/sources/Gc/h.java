package Gc;

import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f2329b = new h(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2330a;

    public /* synthetic */ h(int i3) {
        this.f2330a = i3;
    }

    public static int a(InterfaceC1969j interfaceC1969j) {
        if (e.m(interfaceC1969j)) {
            return 8;
        }
        if (interfaceC1969j instanceof InterfaceC1968i) {
            return 7;
        }
        if (interfaceC1969j instanceof J) {
            return ((J) interfaceC1969j).V() == null ? 6 : 5;
        }
        if (interfaceC1969j instanceof InterfaceC1977s) {
            return ((InterfaceC1977s) interfaceC1969j).V() == null ? 4 : 3;
        }
        if (interfaceC1969j instanceof InterfaceC1964e) {
            return 2;
        }
        return interfaceC1969j instanceof P ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        switch (this.f2330a) {
            case 0:
                InterfaceC1969j interfaceC1969j = (InterfaceC1969j) obj;
                InterfaceC1969j interfaceC1969j2 = (InterfaceC1969j) obj2;
                int iA = a(interfaceC1969j2) - a(interfaceC1969j);
                if (iA != 0) {
                    numValueOf = Integer.valueOf(iA);
                } else if (e.m(interfaceC1969j) && e.m(interfaceC1969j2)) {
                    numValueOf = 0;
                } else {
                    int iCompareTo = interfaceC1969j.getName().f34452a.compareTo(interfaceC1969j2.getName().f34452a);
                    numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            default:
                return R5.a.l(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) obj).b(), kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) obj2).b());
        }
    }
}
