package com.ugreen.iot.adapter;

import F9.b0;
import F9.d0;
import F9.l0;
import F9.n0;
import F9.o0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ugreen.data.DeviceBean;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1538b implements com.ugreen.common.base.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.o f28278b;
    public final /* synthetic */ p051dc.p c;

    public /* synthetic */ C1538b(p051dc.o oVar, p051dc.p pVar, int i3) {
        this.f28277a = i3;
        this.f28278b = oVar;
        this.c = pVar;
    }

    @Override // com.ugreen.common.base.g
    public final boolean a(int i3, Object obj) {
        switch (this.f28277a) {
            case 0:
                return obj instanceof C1540d;
            case 1:
                return obj instanceof DMFile;
            case 2:
                return obj instanceof C1558w;
            case 3:
                return obj instanceof p048d9.a;
            case 4:
                return obj instanceof DeviceBean;
            case 5:
                return obj instanceof H;
            case 6:
                return obj instanceof I;
            case 7:
                return obj instanceof p022b9.f;
            case 8:
                return obj instanceof p022b9.h;
            case 9:
                return obj instanceof p022b9.h;
            case 10:
                return obj instanceof p022b9.g;
            case 11:
                return obj instanceof String;
            case 12:
                return obj instanceof p008a9.c;
            default:
                return obj instanceof p022b9.j;
        }
    }

    @Override // com.ugreen.common.base.g
    public final void b(p015b1.a aVar, Object obj, int i3, List list, com.ugreen.common.base.a aVar2) {
        switch (this.f28277a) {
            case 0:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 1:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 2:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 3:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 4:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 5:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 6:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 7:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 8:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 9:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 10:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 11:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            case 12:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
            default:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
        }
    }

    @Override // com.ugreen.common.base.g
    public final void c(p015b1.a binding, Object item, int i3, com.ugreen.common.base.a holder) {
        switch (this.f28277a) {
            case 0:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.c).invoke(holder, (d0) binding, (C1540d) item, Integer.valueOf(i3));
                break;
            case 1:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.c).invoke(holder, (F9.K) binding, (DMFile) item, Integer.valueOf(i3));
                break;
            case 2:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.c).invoke(holder, (l0) binding, (C1558w) item, Integer.valueOf(i3));
                break;
            case 3:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.c).invoke(holder, (F9.O) binding, (p048d9.a) item, Integer.valueOf(i3));
                break;
            case 4:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.c).invoke(holder, (F9.N) binding, (DeviceBean) item, Integer.valueOf(i3));
                break;
            case 5:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.c).invoke(holder, (n0) binding, (H) item, Integer.valueOf(i3));
                break;
            case 6:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.c).invoke(holder, (o0) binding, (I) item, Integer.valueOf(i3));
                break;
            case 7:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.c).invoke(holder, (F9.Q) binding, (p022b9.f) item, Integer.valueOf(i3));
                break;
            case 8:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((K) this.c).invoke(holder, (F9.V) binding, (p022b9.h) item, Integer.valueOf(i3));
                break;
            case 9:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((L) this.c).invoke(holder, (F9.W) binding, (p022b9.h) item, Integer.valueOf(i3));
                break;
            case 10:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((L) this.c).invoke(holder, (F9.U) binding, (p022b9.g) item, Integer.valueOf(i3));
                break;
            case 11:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.c).invoke(holder, (F9.T) binding, (String) item, Integer.valueOf(i3));
                break;
            case 12:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.c).invoke(holder, (F9.Z) binding, (p008a9.c) item, Integer.valueOf(i3));
                break;
            default:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((Y) this.c).invoke(holder, (b0) binding, (p022b9.j) item, Integer.valueOf(i3));
                break;
        }
    }

    @Override // com.ugreen.common.base.g
    public final p015b1.a d(LayoutInflater layoutInflater, ViewGroup parent) {
        switch (this.f28277a) {
            case 0:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it, "it");
                return it;
            case 1:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it2 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it2, "it");
                return it2;
            case 2:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it3 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it3, "it");
                return it3;
            case 3:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it4 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it4, "it");
                return it4;
            case 4:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it5 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it5, "it");
                return it5;
            case 5:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it6 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it6, "it");
                return it6;
            case 6:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it7 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it7, "it");
                return it7;
            case 7:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it8 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it8, "it");
                return it8;
            case 8:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it9 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it9, "it");
                return it9;
            case 9:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it10 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it10, "it");
                return it10;
            case 10:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it11 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it11, "it");
                return it11;
            case 11:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it12 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it12, "it");
                return it12;
            case 12:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it13 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it13, "it");
                return it13;
            default:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a it14 = (p015b1.a) this.f28278b.invoke(layoutInflater, parent, Boolean.FALSE);
                kotlin.jvm.internal.h.g(it14, "it");
                return it14;
        }
    }
}
