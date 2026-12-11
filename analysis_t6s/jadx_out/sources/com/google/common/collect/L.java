package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L extends a4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21695b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(Iterator it, int i3) {
        super(it);
        this.f21695b = i3;
    }

    @Override // com.google.common.collect.a4
    public final Object a(Object obj) {
        switch (this.f21695b) {
            case 0:
                return ((S3) obj).getValue();
            case 1:
                return ((Map.Entry) obj).getValue();
            case 2:
                return new Y2((Map.Entry) obj);
            case 3:
                return ((InterfaceC1203d3) obj).getElement();
            default:
                return MutableClassToInstanceMap.checkedEntry((Map.Entry) obj);
        }
    }
}
