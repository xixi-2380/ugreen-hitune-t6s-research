package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements InterfaceC0386n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8230a;

    public d0(float f10, float f11, AbstractC0385m abstractC0385m) {
        p119ic.i iVarD0 = p000a.a.D0(0, abstractC0385m.b());
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iVarD0));
        Iterator it = iVarD0.iterator();
        while (((p119ic.h) it).c) {
            arrayList.add(new C0397z(f10, f11, abstractC0385m.a(((kotlin.collections.C) it).nextInt())));
        }
        this.f8230a = arrayList;
    }

    public void a(int i3) {
        ArrayList arrayList = this.f8230a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i3 || ((Number) AbstractC1141j.k(1, arrayList)).intValue() == i3)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i3));
            while (size > 0) {
                int i10 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i10)).intValue();
                if (i3 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i10;
            }
            arrayList.set(size, Integer.valueOf(i3));
        }
    }

    public synchronized N1.i b(Class cls) {
        int size = this.f8230a.size();
        for (int i3 = 0; i3 < size; i3++) {
            p016b2.e eVar = (p016b2.e) this.f8230a.get(i3);
            if (eVar.f13796a.isAssignableFrom(cls)) {
                return eVar.f13797b;
            }
        }
        return null;
    }

    public int c() {
        int iIntValue;
        ArrayList arrayList = this.f8230a;
        if (arrayList.size() <= 0) {
            C0663c.u("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            arrayList.set(0, kotlin.collections.s.K0(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i3 = 0;
            while (i3 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i3)).intValue();
                int i10 = (i3 + 1) * 2;
                int i11 = i10 - 1;
                int iIntValue4 = ((Number) arrayList.get(i11)).intValue();
                if (i10 < size && (iIntValue = ((Number) arrayList.get(i10)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i3, Integer.valueOf(iIntValue));
                    arrayList.set(i10, Integer.valueOf(iIntValue3));
                    i3 = i10;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i3, Integer.valueOf(iIntValue4));
                    arrayList.set(i11, Integer.valueOf(iIntValue3));
                    i3 = i11;
                }
            }
        }
        return iIntValue2;
    }

    @Override // androidx.compose.animation.core.InterfaceC0386n
    public InterfaceC0395x get(int i3) {
        return (C0397z) this.f8230a.get(i3);
    }

    public d0(int i3) {
        switch (i3) {
            case 2:
                this.f8230a = new ArrayList();
                break;
            default:
                this.f8230a = new ArrayList();
                break;
        }
    }
}
