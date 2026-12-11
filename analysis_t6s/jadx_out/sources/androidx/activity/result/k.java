package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7495a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7496b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7497d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f7498e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f7499f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f7500g = new Bundle();

    public final boolean a(int i3, int i10, Intent intent) {
        String str = (String) this.f7495a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        h hVar = (h) this.f7498e.get(str);
        if ((hVar != null ? hVar.f7488a : null) != null) {
            ArrayList arrayList = this.f7497d;
            if (arrayList.contains(str)) {
                hVar.f7488a.onActivityResult(hVar.f7489b.parseResult(i10, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f7499f.remove(str);
        this.f7500g.putParcelable(str, new b(i10, intent));
        return true;
    }

    public abstract void b(int i3, p068f.b bVar, Object obj);

    public final j c(final String key, C c, final p068f.b contract, final c callback) {
        kotlin.jvm.internal.h.g(key, "key");
        kotlin.jvm.internal.h.g(contract, "contract");
        kotlin.jvm.internal.h.g(callback, "callback");
        AbstractC0960s lifecycle = c.getLifecycle();
        if (lifecycle.b().isAtLeast(Lifecycle$State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + c + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        e(key);
        LinkedHashMap linkedHashMap = this.c;
        i iVar = (i) linkedHashMap.get(key);
        if (iVar == null) {
            iVar = new i(lifecycle);
        }
        InterfaceC0966y interfaceC0966y = new InterfaceC0966y() { // from class: androidx.activity.result.g
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(C c10, Lifecycle$Event lifecycle$Event) {
                k kVar = this.f7485a;
                LinkedHashMap linkedHashMap2 = kVar.f7498e;
                Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_START;
                String str = key;
                if (lifecycle$Event2 != lifecycle$Event) {
                    if (Lifecycle$Event.ON_STOP == lifecycle$Event) {
                        linkedHashMap2.remove(str);
                        return;
                    } else {
                        if (Lifecycle$Event.ON_DESTROY == lifecycle$Event) {
                            kVar.f(str);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = kVar.f7500g;
                LinkedHashMap linkedHashMap3 = kVar.f7499f;
                p068f.b bVar = contract;
                c cVar = callback;
                linkedHashMap2.put(str, new h(bVar, cVar));
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    cVar.onActivityResult(obj);
                }
                b bVar2 = (b) p000a.b.G(bundle, str, b.class);
                if (bVar2 != null) {
                    bundle.remove(str);
                    cVar.onActivityResult(bVar.parseResult(bVar2.f7483a, bVar2.f7484b));
                }
            }
        };
        iVar.f7490a.a(interfaceC0966y);
        iVar.f7491b.add(interfaceC0966y);
        linkedHashMap.put(key, iVar);
        return new j(this, key, contract, 0);
    }

    public final j d(String key, p068f.b contract, c cVar) {
        kotlin.jvm.internal.h.g(key, "key");
        kotlin.jvm.internal.h.g(contract, "contract");
        e(key);
        this.f7498e.put(key, new h(contract, cVar));
        LinkedHashMap linkedHashMap = this.f7499f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            cVar.onActivityResult(obj);
        }
        Bundle bundle = this.f7500g;
        b bVar = (b) p000a.b.G(bundle, key, b.class);
        if (bVar != null) {
            bundle.remove(key);
            cVar.onActivityResult(contract.parseResult(bVar.f7483a, bVar.f7484b));
        }
        return new j(this, key, contract, 1);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f7496b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (kotlin.sequences.a) kotlin.sequences.m.Y(new p051dc.a() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            @Override // p051dc.a
            public final Integer invoke() {
                return Integer.valueOf(kotlin.random.e.Default.nextInt(2147418112) + DataUtil.SIZE_64K);
            }
        })) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f7495a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void f(String key) {
        Integer num;
        kotlin.jvm.internal.h.g(key, "key");
        if (!this.f7497d.contains(key) && (num = (Integer) this.f7496b.remove(key)) != null) {
            this.f7495a.remove(num);
        }
        this.f7498e.remove(key);
        LinkedHashMap linkedHashMap = this.f7499f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder sbS = D0.c.s("Dropping pending result for request ", key, ": ");
            sbS.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", sbS.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f7500g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((b) p000a.b.G(bundle, key, b.class)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        i iVar = (i) linkedHashMap2.get(key);
        if (iVar != null) {
            ArrayList arrayList = iVar.f7491b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                iVar.f7490a.c((InterfaceC0966y) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
