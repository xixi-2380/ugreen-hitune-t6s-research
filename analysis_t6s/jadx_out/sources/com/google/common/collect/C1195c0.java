package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: renamed from: com.google.common.collect.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1195c0 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f21814b;
    public final /* synthetic */ Function c;

    public /* synthetic */ C1195c0(Function function, Function function2, int i3) {
        this.f21813a = i3;
        this.f21814b = function;
        this.c = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f21813a) {
            case 0:
                ((C1270r1) obj).b((Range) this.f21814b.apply(obj2), this.c.apply(obj2));
                break;
            case 1:
                ((C1216g1) obj).g(this.f21814b.apply(obj2), this.c.apply(obj2));
                break;
            case 2:
                ((C1201d1) obj).h(this.f21814b.apply(obj2), this.c.apply(obj2));
                break;
            case 3:
                ((C1295w1) obj).h(this.f21814b.apply(obj2), this.c.apply(obj2));
                break;
            case 4:
                final Collection collection = ((T2) obj).get(this.f21814b.apply(obj2));
                Stream stream = (Stream) this.c.apply(obj2);
                Objects.requireNonNull(collection);
                stream.forEachOrdered(new Consumer() { // from class: com.google.common.collect.i0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        collection.add(obj3);
                    }
                });
                break;
            case 5:
                C1310z1 c1310z1 = (C1310z1) obj;
                Object objApply = this.f21814b.apply(obj2);
                Object objApply2 = this.c.apply(obj2);
                int i3 = c1310z1.f21856b + 1;
                Object[] objArr = c1310z1.f21992d;
                if (i3 > objArr.length) {
                    int iC = Z0.c(objArr.length, i3);
                    c1310z1.f21992d = Arrays.copyOf(c1310z1.f21992d, iC);
                    c1310z1.f21993e = Arrays.copyOf(c1310z1.f21993e, iC);
                }
                AbstractC1187a2.n(objApply, objApply2);
                Object[] objArr2 = c1310z1.f21992d;
                int i10 = c1310z1.f21856b;
                objArr2[i10] = objApply;
                c1310z1.f21993e[i10] = objApply2;
                c1310z1.f21856b = i10 + 1;
                break;
            default:
                ((V0) obj).l(this.f21814b.apply(obj2), this.c.apply(obj2));
                break;
        }
    }
}
