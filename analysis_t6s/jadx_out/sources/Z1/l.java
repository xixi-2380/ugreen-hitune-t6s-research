package Z1;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.bumptech.glide.load.resource.bitmap.u;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Handler.Callback {
    public static final w2.c k = new w2.c(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.l f6459a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f6461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w2.c f6462e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f6466i;
    public final X1.b j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6460b = new HashMap();
    public final HashMap c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.f f6463f = new androidx.collection.f(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.f f6464g = new androidx.collection.f(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f6465h = new Bundle();

    public l(G1.d dVar) {
        w2.c cVar = k;
        this.f6462e = cVar;
        this.f6461d = new Handler(Looper.getMainLooper(), this);
        this.j = new X1.b(cVar);
        this.f6466i = (u.f19554h && u.f19553g) ? ((Map) dVar.f2105b).containsKey(com.bumptech.glide.e.class) ? new d() : new p192p2.d(7) : new p183o6.a(7);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void c(List list, Map map) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            H h10 = (H) it.next();
            if (h10 != null && h10.getView() != null) {
                map.put(h10.getView(), h10);
                c(h10.getChildFragmentManager().c.f(), map);
            }
        }
    }

    public final void b(FragmentManager fragmentManager, androidx.collection.f fVar) {
        Fragment fragment;
        if (Build.VERSION.SDK_INT >= 26) {
            for (Fragment fragment2 : fragmentManager.getFragments()) {
                if (fragment2.getView() != null) {
                    fVar.put(fragment2.getView(), fragment2);
                    b(fragment2.getChildFragmentManager(), fVar);
                }
            }
            return;
        }
        int i3 = 0;
        while (true) {
            int i10 = i3 + 1;
            Bundle bundle = this.f6465h;
            bundle.putInt("key", i3);
            try {
                fragment = fragmentManager.getFragment(bundle, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                fVar.put(fragment.getView(), fragment);
                b(fragment.getChildFragmentManager(), fVar);
            }
            i3 = i10;
        }
    }

    public final com.bumptech.glide.l d(Activity activity, FragmentManager fragmentManager, Fragment fragment, boolean z10) {
        k kVarI = i(fragmentManager, fragment);
        com.bumptech.glide.l lVar = kVarI.f6456d;
        if (lVar != null) {
            return lVar;
        }
        com.bumptech.glide.b bVarA = com.bumptech.glide.b.a(activity);
        Qd.m mVar = kVarI.f6454a;
        G1.d dVar = kVarI.f6455b;
        this.f6462e.getClass();
        com.bumptech.glide.l lVar2 = new com.bumptech.glide.l(bVarA, mVar, dVar, activity);
        if (z10) {
            lVar2.onStart();
        }
        kVarI.f6456d = lVar2;
        return lVar2;
    }

    public final com.bumptech.glide.l e(Activity activity) {
        if (p071f2.n.i()) {
            return f(activity.getApplicationContext());
        }
        if (activity instanceof M) {
            return h((M) activity);
        }
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f6466i.getClass();
        FragmentManager fragmentManager = activity.getFragmentManager();
        Activity activityA = a(activity);
        return d(activity, fragmentManager, null, activityA == null || !activityA.isFinishing());
    }

    public final com.bumptech.glide.l f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = p071f2.n.f30308a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof M) {
                return h((M) context);
            }
            if (context instanceof Activity) {
                return e((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f6459a == null) {
            synchronized (this) {
                try {
                    if (this.f6459a == null) {
                        com.bumptech.glide.b bVarA = com.bumptech.glide.b.a(context.getApplicationContext());
                        w2.c cVar = this.f6462e;
                        com.facebook.imagepipeline.cache.g gVar = new com.facebook.imagepipeline.cache.g(7);
                        p192p2.c cVar2 = new p192p2.c();
                        Context applicationContext = context.getApplicationContext();
                        cVar.getClass();
                        this.f6459a = new com.bumptech.glide.l(bVarA, gVar, cVar2, applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f6459a;
    }

    public final com.bumptech.glide.l g(H h10) {
        p071f2.f.c(h10.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (p071f2.n.i()) {
            return f(h10.getContext().getApplicationContext());
        }
        if (h10.getActivity() != null) {
            h10.getActivity();
            this.f6466i.getClass();
        }
        AbstractC0924k0 childFragmentManager = h10.getChildFragmentManager();
        Context context = h10.getContext();
        return this.j.A(context, com.bumptech.glide.b.a(context.getApplicationContext()), h10.getLifecycle(), childFragmentManager, h10.isVisible());
    }

    public final com.bumptech.glide.l h(M m2) {
        if (p071f2.n.i()) {
            return f(m2.getApplicationContext());
        }
        if (m2.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f6466i.getClass();
        Activity activityA = a(m2);
        return this.j.A(m2, com.bumptech.glide.b.a(m2.getApplicationContext()), m2.getLifecycle(), m2.getSupportFragmentManager(), activityA == null || !activityA.isFinishing());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = message.arg1 == 1;
        int i3 = message.what;
        Handler handler = this.f6461d;
        Object objRemove = null;
        if (i3 != 1) {
            if (i3 != 2) {
                z10 = false;
            } else {
                AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) message.obj;
                HashMap map = this.c;
                q qVar = (q) map.get(abstractC0924k0);
                q qVar2 = (q) abstractC0924k0.E("com.bumptech.glide.manager");
                if (qVar2 != qVar) {
                    if (z12 || abstractC0924k0.f13012K) {
                        if (abstractC0924k0.f13012K) {
                            if (Log.isLoggable("RMRetriever", 5)) {
                                Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                            }
                        } else if (Log.isLoggable("RMRetriever", 6)) {
                            Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
                        }
                        qVar.f6474b.h();
                    } else {
                        C0903a c0903a = new C0903a(abstractC0924k0);
                        c0903a.d(0, qVar, "com.bumptech.glide.manager", 1);
                        if (qVar2 != null) {
                            c0903a.o(qVar2);
                        }
                        c0903a.k();
                        handler.obtainMessage(2, 1, 0, abstractC0924k0).sendToTarget();
                        if (Log.isLoggable("RMRetriever", 3)) {
                            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                        }
                        z11 = true;
                        z10 = false;
                    }
                }
                objRemove = map.remove(abstractC0924k0);
                obj = abstractC0924k0;
                z11 = true;
                obj2 = obj;
            }
            obj2 = null;
        } else {
            FragmentManager fragmentManager = (FragmentManager) message.obj;
            HashMap map2 = this.f6460b;
            k kVar = (k) map2.get(fragmentManager);
            k kVar2 = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
            if (kVar2 != kVar) {
                if (kVar2 != null && kVar2.f6456d != null) {
                    throw new IllegalStateException("We've added two fragments with requests! Old: " + kVar2 + " New: " + kVar);
                }
                if (z12 || fragmentManager.isDestroyed()) {
                    if (Log.isLoggable("RMRetriever", 5)) {
                        if (fragmentManager.isDestroyed()) {
                            Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                        } else {
                            Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                        }
                    }
                    kVar.f6454a.h();
                } else {
                    FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager");
                    if (kVar2 != null) {
                        fragmentTransactionAdd.remove(kVar2);
                    }
                    fragmentTransactionAdd.commitAllowingStateLoss();
                    handler.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
                    if (Log.isLoggable("RMRetriever", 3)) {
                        Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                    }
                    z11 = true;
                    z10 = false;
                    obj2 = null;
                }
            }
            objRemove = map2.remove(fragmentManager);
            obj = fragmentManager;
            z11 = true;
            obj2 = obj;
        }
        if (Log.isLoggable("RMRetriever", 5) && z10 && objRemove == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z11;
    }

    public final k i(FragmentManager fragmentManager, Fragment fragment) {
        HashMap map = this.f6460b;
        k kVar = (k) map.get(fragmentManager);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar2 == null) {
            kVar2 = new k();
            kVar2.f6458f = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                kVar2.a(fragment.getActivity());
            }
            map.put(fragmentManager, kVar2);
            fragmentManager.beginTransaction().add(kVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f6461d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar2;
    }
}
