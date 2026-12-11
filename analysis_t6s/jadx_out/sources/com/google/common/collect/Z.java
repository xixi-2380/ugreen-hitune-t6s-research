package com.google.common.collect;

import java.util.Arrays;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Z implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21787a;

    public /* synthetic */ Z(int i3) {
        this.f21787a = i3;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f21787a) {
            case 0:
                V0 v1 = (V0) obj;
                v1.k((V0) obj2);
                return v1;
            case 1:
                C1285u1 c1285u1 = (C1285u1) obj;
                c1285u1.getClass();
                for (Range range : ((C1285u1) obj2).f21967a) {
                    com.google.common.base.y.i(!range.isEmpty(), "range must not be empty, but was %s", range);
                    c1285u1.f21967a.add(range);
                }
                return c1285u1;
            case 2:
                C1196c1 c1196c1 = (C1196c1) obj;
                C1196c1 c1196c2 = (C1196c1) obj2;
                c1196c1.getClass();
                c1196c1.e(c1196c2.f21782a, c1196c2.f21783b);
                return c1196c1;
            case 3:
                return ((C1290v1) obj).i((C1290v1) obj2);
            case 4:
                C1270r1 c1270r1 = (C1270r1) obj;
                c1270r1.f21951a.addAll(((C1270r1) obj2).f21951a);
                return c1270r1;
            case 5:
                InterfaceC1208e3 interfaceC1208e3 = (InterfaceC1208e3) obj;
                interfaceC1208e3.addAll((InterfaceC1208e3) obj2);
                return interfaceC1208e3;
            case 6:
                return ((C1216g1) obj).e((C1216g1) obj2);
            case 7:
                C1 c10 = (C1) obj;
                c10.l((C1) obj2);
                return c10;
            case 8:
                C1201d1 c1201d1 = (C1201d1) obj;
                c1201d1.a((C1201d1) obj2);
                return c1201d1;
            case 9:
                C1295w1 c1295w1 = (C1295w1) obj;
                c1295w1.a((C1295w1) obj2);
                return c1295w1;
            case 10:
                T2 t3 = (T2) obj;
                t3.putAll((T2) obj2);
                return t3;
            case 11:
                C1310z1 c1310z1 = (C1310z1) obj;
                C1310z1 c1310z2 = (C1310z1) obj2;
                int i3 = c1310z1.f21856b + c1310z2.f21856b;
                Object[] objArr = c1310z1.f21992d;
                if (i3 > objArr.length) {
                    int iC = Z0.c(objArr.length, i3);
                    c1310z1.f21992d = Arrays.copyOf(c1310z1.f21992d, iC);
                    c1310z1.f21993e = Arrays.copyOf(c1310z1.f21993e, iC);
                }
                System.arraycopy(c1310z2.f21992d, 0, c1310z1.f21992d, c1310z1.f21856b, c1310z2.f21856b);
                System.arraycopy(c1310z2.f21993e, 0, c1310z1.f21993e, c1310z1.f21856b, c1310z2.f21856b);
                c1310z1.f21856b += c1310z2.f21856b;
                return c1310z1;
            case 12:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$3((InterfaceC1208e3) obj, (InterfaceC1208e3) obj2);
            default:
                D1 d10 = (D1) obj;
                d10.f21654a.addAll(((D1) obj2).f21654a);
                return d10;
        }
    }
}
