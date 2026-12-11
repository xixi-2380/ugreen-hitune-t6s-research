package com.facebook.imagepipeline.producers;

import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1078b implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20139b;

    public /* synthetic */ C1078b(U u3, int i3) {
        this.f20138a = i3;
        this.f20139b = u3;
    }

    @Override // com.facebook.imagepipeline.producers.U
    public final void b(InterfaceC1088l consumer, V context) {
        switch (this.f20138a) {
            case 0:
                ((U) this.f20139b).b(new C1077a(consumer, 0), context);
                break;
            case 1:
                kotlin.jvm.internal.h.g(consumer, "consumer");
                kotlin.jvm.internal.h.g(context, "context");
                ((U) this.f20139b).b(new C1077a(consumer, 2), context);
                break;
            case 2:
                ((U) this.f20139b).b(new C1077a(consumer, 3), context);
                break;
            default:
                if (((C1081e) context).f20151a.getResizeOptions() == null) {
                    ((AbstractC1079c) consumer).g(1, null);
                } else if (!c(0, consumer, context)) {
                    ((AbstractC1079c) consumer).g(1, null);
                }
                break;
        }
    }

    public boolean c(int i3, InterfaceC1088l interfaceC1088l, V v3) {
        h0[] h0VarArr = (h0[]) this.f20139b;
        T2.d resizeOptions = ((C1081e) v3).f20151a.getResizeOptions();
        while (true) {
            if (i3 >= h0VarArr.length) {
                i3 = -1;
                break;
            }
            if (h0VarArr[i3].a(resizeOptions)) {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            return false;
        }
        h0VarArr[i3].b(new g0(this, interfaceC1088l, v3, i3), v3);
        return true;
    }

    public C1078b(h0[] h0VarArr) {
        this.f20138a = 3;
        h0[] h0VarArr2 = h0VarArr;
        this.f20139b = h0VarArr2;
        int length = h0VarArr2.length;
        if (length <= 0) {
            if (length < 0) {
                throw new IllegalArgumentException(p167n.B.b(length, "negative size: "));
            }
            throw new IndexOutOfBoundsException(p242t2.g.g("%s (%s) must be less than size (%s)", MapBundleKey.MapObjKey.OBJ_SL_INDEX, 0, Integer.valueOf(length)));
        }
    }
}
