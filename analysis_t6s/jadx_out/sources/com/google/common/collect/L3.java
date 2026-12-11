package com.google.common.collect;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L3 implements com.google.common.base.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21699b;

    public /* synthetic */ L3(Object obj, int i3) {
        this.f21698a = i3;
        this.f21699b = obj;
    }

    public void a(Serializable serializable, Object obj) {
        try {
            ((Field) this.f21699b).set(serializable, obj);
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        switch (this.f21698a) {
            case 0:
                return ((M3) ((K3) this.f21699b).c).f21702d.column(obj);
            case 1:
                return ((StandardTable) ((O3) ((K3) this.f21699b).c).f21716e).row(obj);
            default:
                Map.Entry entry = (Map.Entry) obj;
                L3 l3 = (L3) this.f21699b;
                l3.getClass();
                entry.getClass();
                return new G2(entry, l3);
        }
    }

    public L3(Field field) {
        this.f21698a = 4;
        this.f21699b = field;
        field.setAccessible(true);
    }
}
