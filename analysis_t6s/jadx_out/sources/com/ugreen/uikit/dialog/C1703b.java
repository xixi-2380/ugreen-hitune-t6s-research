package com.ugreen.uikit.dialog;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.x0;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1703b implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29724b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C1703b(int i3, Object obj, Object obj2) {
        this.f29723a = i3;
        this.f29724b = obj;
        this.c = obj2;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f29723a) {
            case 0:
                ((BaseDialogFragment) this.f29724b).l((BaseDialogFragment.DismissMode) this.c);
                return kotlin.m.f33901a;
            case 1:
                C1718q c1718q = (C1718q) this.f29724b;
                C1716o c1716o = (C1716o) this.c;
                ArrayList arrayList = c1718q.f29781e;
                kotlin.collections.y.o0(new C(c1716o, 2), arrayList);
                C1716o c1716o2 = c1718q.f29780d;
                if (kotlin.jvm.internal.h.b(c1716o2 != null ? c1716o2.f29769a : null, c1716o.f29769a)) {
                    x0 x0Var = c1718q.f29783g;
                    if (x0Var != null) {
                        x0Var.a(null);
                    }
                    c1718q.f29783g = null;
                    c1718q.f29782f = null;
                    c1716o2.f29771d.invoke();
                    c1718q.f29780d = null;
                }
                C1716o c1716o3 = c1718q.f29780d;
                if (c1716o3 == null) {
                    c1718q.f29780d = c1716o;
                    c1718q.e(c1716o);
                } else {
                    String str = c1716o3.f29769a;
                    if (c1716o.f29770b > c1716o3.f29770b) {
                        x0 x0Var2 = c1718q.f29783g;
                        if (x0Var2 != null) {
                            x0Var2.a(null);
                        }
                        c1718q.f29783g = null;
                        c1718q.f29782f = str;
                        c1716o3.f29771d.invoke();
                        kotlin.reflect.full.a.U(c1718q.f29779b, new DialogPriorityManager$scheduleClearManagerDismissIfUnused$1(c1718q, str, null));
                        arrayList.add(c1716o3);
                        c1718q.f29780d = c1716o;
                        c1718q.e(c1716o);
                    } else {
                        arrayList.add(c1716o);
                    }
                }
                return kotlin.m.f33901a;
            case 2:
                return Boolean.valueOf(((BaseDialogFragment) this.f29724b).getView() == ((View) this.c));
            default:
                C1718q c1718q2 = (C1718q) this.f29724b;
                String str2 = (String) this.c;
                ArrayList arrayList2 = c1718q2.f29781e;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (kotlin.jvm.internal.h.b(((C1716o) obj).f29769a, str2)) {
                        arrayList3.add(obj);
                    }
                }
                kotlin.collections.y.o0(new C(str2, 1), c1718q2.f29781e);
                if (kotlin.jvm.internal.h.b(c1718q2.f29782f, str2)) {
                    c1718q2.f29782f = null;
                }
                C1716o c1716o4 = c1718q2.f29780d;
                if (c1716o4 == null || !kotlin.jvm.internal.h.b(c1716o4.f29769a, str2)) {
                    c1716o4 = null;
                }
                if (c1716o4 != null || !arrayList3.isEmpty()) {
                    boolean z10 = true;
                    if (c1716o4 == null || !c1716o4.f29774g) {
                        if (arrayList3.isEmpty()) {
                            z10 = false;
                        } else {
                            Iterator it = arrayList3.iterator();
                            do {
                                if (!it.hasNext()) {
                                    z10 = false;
                                }
                            } while (!((C1716o) it.next()).f29774g);
                        }
                    }
                    if (c1716o4 == null) {
                        c1718q2.c(str2, z10);
                    } else {
                        x0 x0Var3 = c1718q2.f29783g;
                        if (x0Var3 != null) {
                            x0Var3.a(null);
                        }
                        c1718q2.f29783g = null;
                        c1718q2.f29780d = null;
                        try {
                            c1716o4.f29771d.invoke();
                        } finally {
                            c1718q2.c(str2, z10);
                            c1718q2.b();
                        }
                    }
                }
                return kotlin.m.f33901a;
        }
    }
}
