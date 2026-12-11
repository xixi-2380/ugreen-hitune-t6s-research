package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f34255b;

    public /* synthetic */ p(r rVar, int i3) {
        this.f34254a = i3;
        this.f34255b = rVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34254a) {
            case 0:
                r rVar = this.f34255b;
                U2.a aVar = rVar.f34259i;
                kotlin.reflect.jvm.internal.impl.load.kotlin.j jVar = ((p266vc.a) aVar.f5075b).f37976l;
                rVar.f37178f.b();
                jVar.getClass();
                EmptyList<String> emptyList = EmptyList.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (String str : emptyList) {
                    kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(Jc.b.c(str).f2994a.replace('/', '.'));
                    kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
                    kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
                    kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                    p224rc.b bVarA = com.bumptech.glide.d.A(((p266vc.a) aVar.f5075b).c, new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), rVar.j);
                    Pair pair = bVarA != null ? new Pair(str, bVarA) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return kotlin.collections.E.S(arrayList);
            case 1:
                this.f34255b.f34258h.getClass();
                EmptyList emptyList2 = EmptyList.INSTANCE;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(emptyList2));
                Iterator<E> it = emptyList2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t) it.next()).f34119a);
                }
                return arrayList2;
            default:
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) ve.a.G(this.f34255b.k, r.f34257o[0])).entrySet()) {
                    String str2 = (String) entry.getKey();
                    p224rc.b bVar = (p224rc.b) entry.getValue();
                    Jc.b bVarC = Jc.b.c(str2);
                    Ac.b bVar2 = bVar.f37534b;
                    KotlinClassHeader$Kind kotlinClassHeader$Kind = bVar2.f151a;
                    int i3 = q.f34256a[kotlinClassHeader$Kind.ordinal()];
                    if (i3 == 1) {
                        String str3 = bVar2.f155f;
                        if (kotlinClassHeader$Kind != KotlinClassHeader$Kind.MULTIFILE_CLASS_PART) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            map.put(bVarC, Jc.b.c(str3));
                        }
                    } else if (i3 == 2) {
                        map.put(bVarC, bVarC);
                    }
                }
                return map;
        }
    }
}
