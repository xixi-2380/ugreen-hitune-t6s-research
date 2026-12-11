package com.ugreen.iot.adapter;

import F9.a0;
import F9.c0;
import F9.j0;
import F9.k0;
import F9.m0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ugreen.iot.data.FeedbackData;
import com.ugreen.iot.data.ItemData;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1554s implements com.ugreen.common.base.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p051dc.o f28321b;
    public final /* synthetic */ Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p051dc.p f28322d;

    public /* synthetic */ C1554s(p051dc.o oVar, Function1 function1, p051dc.p pVar, int i3) {
        this.f28320a = i3;
        this.f28321b = oVar;
        this.c = function1;
        this.f28322d = pVar;
    }

    @Override // com.ugreen.common.base.g
    public final boolean a(int i3, Object obj) {
        switch (this.f28320a) {
            case 0:
                return obj instanceof FeedbackData;
            case 1:
                return obj instanceof String;
            case 2:
                return obj instanceof p022b9.f;
            case 3:
                return obj instanceof ItemData;
            case 4:
                return obj instanceof p022b9.g;
            case 5:
                return obj instanceof p008a9.c;
            case 6:
                return obj instanceof p008a9.c;
            case 7:
                return obj instanceof p022b9.i;
            default:
                return obj instanceof X;
        }
    }

    @Override // com.ugreen.common.base.g
    public final void b(p015b1.a aVar, Object obj, int i3, List list, com.ugreen.common.base.a aVar2) {
        switch (this.f28320a) {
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
            default:
                R5.a.K(this, aVar, obj, i3, list, aVar2);
                break;
        }
    }

    @Override // com.ugreen.common.base.g
    public final void c(p015b1.a binding, Object item, int i3, com.ugreen.common.base.a holder) {
        switch (this.f28320a) {
            case 0:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.f28322d).invoke(holder, (k0) binding, (FeedbackData) item, Integer.valueOf(i3));
                break;
            case 1:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.f28322d).invoke(holder, (j0) binding, (String) item, Integer.valueOf(i3));
                break;
            case 2:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.f28322d).invoke(holder, (F9.M) binding, (p022b9.f) item, Integer.valueOf(i3));
                break;
            case 3:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1537a) this.f28322d).invoke(holder, (m0) binding, (ItemData) item, Integer.valueOf(i3));
                break;
            case 4:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((K) this.f28322d).invoke(holder, (F9.S) binding, (p022b9.g) item, Integer.valueOf(i3));
                break;
            case 5:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.f28322d).invoke(holder, (F9.Y) binding, (p008a9.c) item, Integer.valueOf(i3));
                break;
            case 6:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((C1541e) this.f28322d).invoke(holder, (F9.X) binding, (p008a9.c) item, Integer.valueOf(i3));
                break;
            case 7:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((Q) this.f28322d).invoke(holder, (a0) binding, (p022b9.i) item, Integer.valueOf(i3));
                break;
            default:
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                kotlin.jvm.internal.h.g(holder, "holder");
                ((Y) this.f28322d).invoke(holder, (c0) binding, (X) item, Integer.valueOf(i3));
                break;
        }
    }

    @Override // com.ugreen.common.base.g
    public final p015b1.a d(LayoutInflater layoutInflater, ViewGroup parent) {
        switch (this.f28320a) {
            case 0:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar);
                return aVar;
            case 1:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar2 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar2);
                return aVar2;
            case 2:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar3 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar3);
                return aVar3;
            case 3:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar4 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar4);
                return aVar4;
            case 4:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar5 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((K5.d) this.c).invoke(aVar5);
                return aVar5;
            case 5:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar6 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar6);
                return aVar6;
            case 6:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar7 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar7);
                return aVar7;
            case 7:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar8 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((K5.d) this.c).invoke(aVar8);
                return aVar8;
            default:
                kotlin.jvm.internal.h.g(parent, "parent");
                p015b1.a aVar9 = (p015b1.a) this.f28321b.invoke(layoutInflater, parent, Boolean.FALSE);
                ((com.ugreen.common.dbmigr.e) this.c).invoke(aVar9);
                return aVar9;
        }
    }
}
