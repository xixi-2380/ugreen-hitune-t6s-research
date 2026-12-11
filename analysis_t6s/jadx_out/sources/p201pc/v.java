package p201pc;

import Lc.m;
import com.th3rdwave.safeareacontext.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.y;
import p051dc.a;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f37302b;

    public /* synthetic */ v(w wVar, int i3) {
        this.f37301a = i3;
        this.f37302b = wVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f37301a) {
            case 0:
                w wVar = this.f37302b;
                z zVar = wVar.f37304d;
                zVar.F1();
                return AbstractC1976q.i((C2179l) zVar.f37320l.getValue(), wVar.f37305e);
            case 1:
                w wVar2 = this.f37302b;
                z zVar2 = wVar2.f37304d;
                zVar2.F1();
                return Boolean.valueOf(AbstractC1976q.h((C2179l) zVar2.f37320l.getValue(), wVar2.f37305e));
            default:
                w wVar3 = this.f37302b;
                i iVar = wVar3.f37307g;
                y[] yVarArr = w.f37303i;
                boolean zBooleanValue = ((Boolean) ve.a.G(iVar, yVarArr[1])).booleanValue();
                c cVar = wVar3.f37305e;
                z zVar3 = wVar3.f37304d;
                if (zBooleanValue) {
                    return m.f3262b;
                }
                List list = (List) ve.a.G(wVar3.f37306f, yVarArr[0]);
                ArrayList arrayList = new ArrayList(u.h0(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C) it.next()).M());
                }
                return g.r("package view scope for " + cVar + " in " + zVar3.getName(), s.R0(arrayList, new K(zVar3, cVar)));
        }
    }
}
