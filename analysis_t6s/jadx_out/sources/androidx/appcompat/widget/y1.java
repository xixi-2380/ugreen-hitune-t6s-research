package androidx.appcompat.widget;

import android.bluetooth.BluetoothManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import p045d6.C1745a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements bleshadow.dagger.internal.b, kotlin.reflect.jvm.internal.impl.load.kotlin.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8008b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8012g;

    public y1(int i3) {
        switch (i3) {
            case 3:
                long[] jArr = androidx.collection.A.f8026a;
                this.f8007a = new androidx.collection.t();
                this.f8008b = androidx.compose.foundation.lazy.layout.v.f8963a;
                int i10 = androidx.collection.C.f8030a;
                this.c = new androidx.collection.w();
                this.f8009d = new ArrayList();
                this.f8010e = new ArrayList();
                this.f8011f = new ArrayList();
                this.f8012g = new ArrayList();
                break;
            default:
                this.f8007a = new LinkedHashMap();
                this.c = new LinkedHashSet();
                this.f8009d = new ArrayList();
                this.f8010e = new ArrayList();
                this.f8011f = new ArrayList();
                this.f8012g = new ArrayList();
                break;
        }
    }

    public void a(int i3, int i10, int i11, ArrayList arrayList, androidx.compose.foundation.lazy.l lVar, boolean z10, boolean z11, boolean z12) {
        ArrayList arrayList2;
        int i12;
        ArrayList arrayList3 = (ArrayList) this.f8010e;
        ArrayList arrayList4 = (ArrayList) this.f8009d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
        ArrayList arrayList5 = (ArrayList) this.f8012g;
        ArrayList arrayList6 = (ArrayList) this.f8011f;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8007a;
        androidx.compose.foundation.lazy.layout.w wVar = (androidx.compose.foundation.lazy.layout.w) this.f8008b;
        androidx.compose.foundation.lazy.layout.I i13 = lVar.f8903a.f8902d;
        this.f8008b = i13;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = size;
            androidx.compose.foundation.lazy.n nVar = (androidx.compose.foundation.lazy.n) arrayList.get(i14);
            int i16 = i14;
            ArrayList arrayList7 = arrayList5;
            int i17 = 0;
            for (int size2 = nVar.f8982b.size(); i17 < size2; size2 = size2) {
                ((androidx.compose.ui.layout.V) nVar.f8982b.get(i17)).q();
                i17++;
            }
            i14 = i16 + 1;
            size = i15;
            arrayList5 = arrayList7;
        }
        ArrayList arrayList8 = arrayList5;
        if (linkedHashMap.isEmpty()) {
            linkedHashMap.clear();
            this.f8008b = androidx.compose.foundation.lazy.layout.v.f8963a;
            return;
        }
        int i18 = z10 ? i11 : i10;
        if (z10) {
            ve.a.k(0, i3);
        } else {
            ve.a.k(i3, 0);
        }
        boolean z13 = z11 || !z12;
        linkedHashSet.addAll(linkedHashMap.keySet());
        int size3 = arrayList.size();
        int i19 = 0;
        while (i19 < size3) {
            boolean z14 = z13;
            androidx.compose.foundation.lazy.n nVar2 = (androidx.compose.foundation.lazy.n) arrayList.get(i19);
            int i20 = i19;
            Object obj = nVar2.j;
            int i21 = size3;
            List list = nVar2.f8982b;
            linkedHashSet.remove(obj);
            int size4 = list.size();
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            for (int i22 = 0; i22 < size4; i22++) {
                ((androidx.compose.ui.layout.V) list.get(i22)).q();
            }
            linkedHashMap.remove(nVar2.j);
            i19 = i20 + 1;
            z13 = z14;
            size3 = i21;
            linkedHashSet = linkedHashSet2;
        }
        boolean z15 = z13;
        LinkedHashSet linkedHashSet3 = linkedHashSet;
        if (z15 && wVar != null) {
            if (arrayList4.size() > 1) {
                kotlin.collections.x.k0(arrayList4, new androidx.compose.foundation.lazy.i(wVar, 1));
            }
            if (arrayList4.size() > 0) {
                androidx.compose.foundation.lazy.n nVar3 = (androidx.compose.foundation.lazy.n) arrayList4.get(0);
                int i23 = 0 - nVar3.f8992o;
                androidx.compose.foundation.lazy.h hVar = (androidx.compose.foundation.lazy.h) kotlin.collections.E.K(nVar3.j, linkedHashMap);
                long jA = nVar3.a(0);
                if (nVar3.c) {
                    T.i.a(0, i23, 1, jA);
                } else {
                    T.i.a(i23, 0, 2, jA);
                }
                hVar.getClass();
                throw null;
            }
            if (arrayList3.size() > 1) {
                kotlin.collections.x.k0(arrayList3, new androidx.compose.foundation.lazy.i(wVar, 0));
            }
            if (arrayList3.size() > 0) {
                androidx.compose.foundation.lazy.n nVar4 = (androidx.compose.foundation.lazy.n) arrayList3.get(0);
                int i24 = nVar4.f8992o;
                androidx.compose.foundation.lazy.h hVar2 = (androidx.compose.foundation.lazy.h) kotlin.collections.E.K(nVar4.j, linkedHashMap);
                long jA2 = nVar4.a(0);
                if (nVar4.c) {
                    T.i.a(0, i18, 1, jA2);
                } else {
                    T.i.a(i18, 0, 2, jA2);
                }
                hVar2.getClass();
                throw null;
            }
        }
        for (Object obj2 : linkedHashSet3) {
            int iB = i13.b(obj2);
            if (iB != -1) {
                lVar.a(iB).f8994q = true;
                ((androidx.compose.foundation.lazy.h) kotlin.collections.E.K(obj2, linkedHashMap)).getClass();
                throw null;
            }
            linkedHashMap.remove(obj2);
        }
        if (arrayList6.size() > 1) {
            kotlin.collections.x.k0(arrayList6, new androidx.compose.foundation.lazy.j(i13, 1));
        }
        int size5 = arrayList6.size();
        int i25 = 0;
        for (int i26 = 0; i26 < size5; i26++) {
            androidx.compose.foundation.lazy.n nVar5 = (androidx.compose.foundation.lazy.n) arrayList6.get(i26);
            i25 += nVar5.f8992o;
            nVar5.c(z11 ? ((androidx.compose.foundation.lazy.n) kotlin.collections.s.C0(arrayList)).f8990m - i25 : 0 - i25, i10, i11);
            if (z15) {
                b(nVar5);
                throw null;
            }
        }
        if (arrayList8.size() > 1) {
            arrayList2 = arrayList8;
            kotlin.collections.x.k0(arrayList2, new androidx.compose.foundation.lazy.j(i13, 0));
        } else {
            arrayList2 = arrayList8;
        }
        int size6 = arrayList2.size();
        int i27 = 0;
        for (int i28 = 0; i28 < size6; i28++) {
            androidx.compose.foundation.lazy.n nVar6 = (androidx.compose.foundation.lazy.n) arrayList2.get(i28);
            if (z11) {
                androidx.compose.foundation.lazy.n nVar7 = (androidx.compose.foundation.lazy.n) kotlin.collections.s.K0(arrayList);
                i12 = nVar7.f8990m + nVar7.f8992o + i27;
            } else {
                i12 = i18 + i27;
            }
            i27 += nVar6.f8992o;
            nVar6.c(i12, i10, i11);
            if (z15) {
                b(nVar6);
                throw null;
            }
        }
        kotlin.jvm.internal.h.g(arrayList6, "<this>");
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList2);
        arrayList4.clear();
        arrayList3.clear();
        arrayList6.clear();
        arrayList2.clear();
        linkedHashSet3.clear();
    }

    public void b(androidx.compose.foundation.lazy.n nVar) {
        ((androidx.compose.foundation.lazy.h) kotlin.collections.E.K(nVar.j, (LinkedHashMap) this.f8007a)).getClass();
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public kotlin.reflect.jvm.internal.impl.load.kotlin.q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        ArrayList arrayList = new ArrayList();
        y1 y1VarE = ((kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.f8007a).e(bVar, kotlin.reflect.jvm.internal.impl.descriptors.M.f34062q1, arrayList);
        I2.b bVar2 = new I2.b();
        bVar2.f2614b = y1VarE;
        bVar2.f2615d = this;
        bVar2.f2616e = hVar;
        bVar2.c = arrayList;
        bVar2.f2613a = y1VarE;
        return bVar2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
        ((HashMap) this.f8008b).put(hVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.i(bVar, hVar2));
    }

    @Override // p123j1.a
    public Object get() {
        return new p074f6.h((p045d6.A) ((p123j1.a) this.f8007a).get(), (C1745a) ((p123j1.a) this.f8008b).get(), (String) ((p123j1.a) this.c).get(), (BluetoothManager) ((p123j1.a) this.f8009d).get(), (Nb.x) ((p123j1.a) this.f8010e).get(), (p074f6.o) ((p123j1.a) this.f8011f).get(), (p019b6.a) ((p123j1.a) this.f8012g).get());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        ((HashMap) this.f8008b).put(hVar, new kotlin.reflect.jvm.internal.impl.resolve.constants.u(new kotlin.reflect.jvm.internal.impl.resolve.constants.s(fVar)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        ((HashMap) this.f8008b).put(hVar, kotlin.reflect.jvm.internal.impl.load.kotlin.g.h((kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.f8007a, hVar, obj));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
        kotlin.reflect.jvm.internal.impl.load.kotlin.g gVar = (kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.c;
        kotlin.reflect.jvm.internal.impl.name.b bVar = (kotlin.reflect.jvm.internal.impl.name.b) this.f8010e;
        HashMap arguments = (HashMap) this.f8008b;
        kotlin.jvm.internal.h.g(arguments, "arguments");
        boolean zD = false;
        if (bVar.equals(kc.a.f33817b)) {
            Object obj = arguments.get(kotlin.reflect.jvm.internal.impl.name.h.e(TmpConstant.PROPERTY_VALUE));
            kotlin.reflect.jvm.internal.impl.resolve.constants.u uVar = obj instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.u ? (kotlin.reflect.jvm.internal.impl.resolve.constants.u) obj : null;
            if (uVar != null) {
                Object obj2 = uVar.f34629a;
                kotlin.reflect.jvm.internal.impl.resolve.constants.s sVar = obj2 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.s ? (kotlin.reflect.jvm.internal.impl.resolve.constants.s) obj2 : null;
                if (sVar != null) {
                    zD = gVar.d(sVar.f34637a.f34627a);
                }
            }
        }
        if (zD || gVar.d(bVar)) {
            return;
        }
        ((List) this.f8011f).add(new p177nc.c(((InterfaceC1964e) this.f8009d).l(), arguments, (kotlin.reflect.jvm.internal.impl.descriptors.M) this.f8012g));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public kotlin.reflect.jvm.internal.impl.load.kotlin.r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return new D1.e((kotlin.reflect.jvm.internal.impl.load.kotlin.g) this.f8007a, hVar, this);
    }
}
