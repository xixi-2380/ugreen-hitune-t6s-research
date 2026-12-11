package com.ugreen.uikit.dialog;

import androidx.recyclerview.widget.AbstractC0974d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends AbstractC0974d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F f29669e = new F(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F f29670f = new F(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29671d;

    public /* synthetic */ F(int i3) {
        this.f29671d = i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean b(Object obj, Object obj2) {
        switch (this.f29671d) {
            case 0:
                return ((I) obj).equals((I) obj2);
            default:
                return ((a0) obj).equals((a0) obj2);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean d(Object obj, Object obj2) {
        switch (this.f29671d) {
            case 0:
                I i3 = (I) obj;
                I i10 = (I) obj2;
                if ((i3 instanceof G) && (i10 instanceof G)) {
                    return true;
                }
                if ((i3 instanceof H) && (i10 instanceof H)) {
                    return kotlin.jvm.internal.h.b(((H) i3).f29673a.f29651a, ((H) i10).f29673a.f29651a);
                }
                return false;
            default:
                return kotlin.jvm.internal.h.b(((a0) obj).f29720a, ((a0) obj2).f29720a);
        }
    }
}
