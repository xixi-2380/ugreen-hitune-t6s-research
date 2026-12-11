package Z1;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.m f6454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G1.d f6455b;
    public final HashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.l f6456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f6457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f6458f;

    public k() {
        Qd.m mVar = new Qd.m();
        this.f6455b = new G1.d(this, 18);
        this.c = new HashSet();
        this.f6454a = mVar;
    }

    public final void a(Activity activity) {
        k kVar = this.f6457e;
        if (kVar != null) {
            kVar.c.remove(this);
            this.f6457e = null;
        }
        l lVar = com.bumptech.glide.b.a(activity).f19257e;
        lVar.getClass();
        k kVarI = lVar.i(activity.getFragmentManager(), null);
        this.f6457e = kVarI;
        if (equals(kVarI)) {
            return;
        }
        this.f6457e.c.add(this);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e10);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f6454a.h();
        k kVar = this.f6457e;
        if (kVar != null) {
            kVar.c.remove(this);
            this.f6457e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        k kVar = this.f6457e;
        if (kVar != null) {
            kVar.c.remove(this);
            this.f6457e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        Qd.m mVar = this.f6454a;
        mVar.f4347a = true;
        Iterator it = p071f2.n.e((Set) mVar.c).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        Qd.m mVar = this.f6454a;
        mVar.f4347a = false;
        Iterator it = p071f2.n.e((Set) mVar.c).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onStop();
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f6458f;
        }
        sb2.append(parentFragment);
        sb2.append("}");
        return sb2.toString();
    }
}
