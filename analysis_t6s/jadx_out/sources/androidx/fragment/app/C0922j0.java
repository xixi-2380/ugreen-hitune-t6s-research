package androidx.fragment.app;

import android.util.Log;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: androidx.fragment.app.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0922j0 implements InterfaceC0918h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f13000a;

    public C0922j0(AbstractC0924k0 abstractC0924k0) {
        this.f13000a = abstractC0924k0;
    }

    @Override // androidx.fragment.app.InterfaceC0918h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean zW;
        AbstractC0924k0 abstractC0924k0 = this.f13000a;
        ArrayList<com.ugreen.mimi.presentation.b> arrayList5 = abstractC0924k0.f13030o;
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + abstractC0924k0.f13019a);
        }
        if (abstractC0924k0.f13021d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zW = false;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        } else {
            C0903a c0903a = (C0903a) AbstractC1141j.k(1, abstractC0924k0.f13021d);
            abstractC0924k0.f13025h = c0903a;
            Iterator it = c0903a.c.iterator();
            while (it.hasNext()) {
                H h10 = ((v0) it.next()).f13108b;
                if (h10 != null) {
                    h10.mTransitioning = true;
                }
            }
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            zW = abstractC0924k0.W(arrayList3, arrayList4, null, -1, 0);
        }
        if (!arrayList5.isEmpty() && arrayList3.size() > 0) {
            ((Boolean) arrayList4.get(arrayList3.size() - 1)).getClass();
            LinkedHashSet<H> linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(AbstractC0924k0.H((C0903a) it2.next()));
            }
            for (com.ugreen.mimi.presentation.b bVar : arrayList5) {
                for (H h11 : linkedHashSet) {
                    bVar.getClass();
                }
            }
        }
        return zW;
    }
}
