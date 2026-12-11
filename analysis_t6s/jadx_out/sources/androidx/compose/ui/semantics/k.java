package androidx.compose.ui.semantics;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.platform.F;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements v, Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f12126a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12127b;
    public boolean c;

    public final Object a(u uVar) {
        Object obj = this.f12126a.get(uVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + uVar + " - consider getOrElse or getOrNull");
    }

    public final Object b(u uVar, p051dc.a aVar) {
        Object obj = this.f12126a.get(uVar);
        return obj == null ? aVar.invoke() : obj;
    }

    public final void d(u uVar, Object obj) {
        boolean z10 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f12126a;
        if (!z10 || !linkedHashMap.containsKey(uVar)) {
            linkedHashMap.put(uVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(uVar);
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f12090a;
        if (str == null) {
            str = aVar.f12090a;
        }
        kotlin.a aVar3 = aVar2.f12091b;
        if (aVar3 == null) {
            aVar3 = aVar.f12091b;
        }
        linkedHashMap.put(uVar, new a(str, aVar3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f12126a, kVar.f12126a) && this.f12127b == kVar.f12127b && this.c == kVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f12126a.hashCode() * 31, 31, this.f12127b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f12126a.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f12127b) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.c) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f12126a.entrySet()) {
            u uVar = (u) entry.getKey();
            Object value = entry.getValue();
            sb2.append(str);
            sb2.append(uVar.f12165a);
            sb2.append(" : ");
            sb2.append(value);
            str = ", ";
        }
        return F.m(this) + "{ " + ((Object) sb2) + " }";
    }
}
