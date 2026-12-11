package Z1;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class q extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.m f6474b;
    public final HashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f6475d;

    public q() {
        Qd.m mVar = new Qd.m();
        this.c = new HashSet();
        this.f6474b = mVar;
    }

    public final void i(Context context, AbstractC0924k0 abstractC0924k0) {
        q qVar = this.f6475d;
        if (qVar != null) {
            qVar.c.remove(this);
            this.f6475d = null;
        }
        l lVar = com.bumptech.glide.b.a(context).f19257e;
        HashMap map = lVar.c;
        q qVar2 = (q) map.get(abstractC0924k0);
        if (qVar2 == null) {
            q qVar3 = (q) abstractC0924k0.E("com.bumptech.glide.manager");
            if (qVar3 == null) {
                qVar3 = new q();
                map.put(abstractC0924k0, qVar3);
                C0903a c0903a = new C0903a(abstractC0924k0);
                c0903a.d(0, qVar3, "com.bumptech.glide.manager", 1);
                c0903a.j(true, true);
                lVar.f6461d.obtainMessage(2, abstractC0924k0).sendToTarget();
            }
            qVar2 = qVar3;
        }
        this.f6475d = qVar2;
        if (equals(qVar2)) {
            return;
        }
        this.f6475d.c.add(this);
    }

    @Override // androidx.fragment.app.H
    public final void onAttach(Context context) {
        super.onAttach(context);
        H parentFragment = this;
        while (parentFragment.getParentFragment() != null) {
            parentFragment = parentFragment.getParentFragment();
        }
        AbstractC0924k0 fragmentManager = parentFragment.getFragmentManager();
        if (fragmentManager == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                i(getContext(), fragmentManager);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e10);
                }
            }
        }
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        this.f6474b.h();
        q qVar = this.f6475d;
        if (qVar != null) {
            qVar.c.remove(this);
            this.f6475d = null;
        }
    }

    @Override // androidx.fragment.app.H
    public final void onDetach() {
        super.onDetach();
        q qVar = this.f6475d;
        if (qVar != null) {
            qVar.c.remove(this);
            this.f6475d = null;
        }
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        Qd.m mVar = this.f6474b;
        mVar.f4347a = true;
        Iterator it = p071f2.n.e((Set) mVar.c).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        super.onStop();
        Qd.m mVar = this.f6474b;
        mVar.f4347a = false;
        Iterator it = p071f2.n.e((Set) mVar.c).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStop();
        }
    }

    @Override // androidx.fragment.app.H
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        H parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = null;
        }
        sb2.append(parentFragment);
        sb2.append("}");
        return sb2.toString();
    }
}
