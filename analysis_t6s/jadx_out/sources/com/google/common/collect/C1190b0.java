package com.google.common.collect;

import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.google.common.collect.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1190b0 implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21799a;

    public /* synthetic */ C1190b0(int i3) {
        this.f21799a = i3;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f21799a) {
            case 0:
                ((C1196c1) obj).d(obj2);
                break;
            case 1:
                ((C1290v1) obj).a(obj2);
                break;
            case 2:
                C1285u1 c1285u1 = (C1285u1) obj;
                Range range = (Range) obj2;
                c1285u1.getClass();
                com.google.common.base.y.i(!range.isEmpty(), "range must not be empty, but was %s", range);
                c1285u1.f21967a.add(range);
                break;
            default:
                ((C1) obj).j(obj2);
                break;
        }
    }
}
