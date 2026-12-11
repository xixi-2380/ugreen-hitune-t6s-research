package com.gyf.immersionbar;

import B4.z;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22292a = g.class.getName().concat(".");
    public final HashMap c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f22294d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f22295e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f22296f = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f22293b = new Handler(Looper.getMainLooper(), this);

    public final g a(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("activity is null");
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(this.f22292a);
        sbW.append(activity.getClass().getName());
        StringBuilder sbW2 = androidx.compose.foundation.text.o.w(sbW.toString());
        sbW2.append(System.identityHashCode(activity));
        sbW2.append(".tag.notOnly.");
        String string = sbW2.toString();
        boolean z10 = activity instanceof M;
        Handler handler = this.f22293b;
        if (!z10) {
            FragmentManager fragmentManager = activity.getFragmentManager();
            l lVar = (l) fragmentManager.findFragmentByTag(string);
            if (lVar == null) {
                HashMap map = this.c;
                l lVar2 = (l) map.get(fragmentManager);
                if (lVar2 == null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        for (Fragment fragment : fragmentManager.getFragments()) {
                            if (fragment instanceof l) {
                                String tag = fragment.getTag();
                                if (tag == null) {
                                    fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                                } else if (tag.contains(".tag.notOnly.")) {
                                    fragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss();
                                }
                            }
                        }
                    }
                    l lVar3 = new l();
                    map.put(fragmentManager, lVar3);
                    fragmentManager.beginTransaction().add(lVar3, string).commitAllowingStateLoss();
                    handler.obtainMessage(1, fragmentManager).sendToTarget();
                    lVar = lVar3;
                } else {
                    lVar = lVar2;
                }
            }
            if (lVar.f22290a == null) {
                lVar.f22290a = new z(activity);
            }
            return (g) lVar.f22290a.f314b;
        }
        AbstractC0924k0 supportFragmentManager = ((M) activity).getSupportFragmentManager();
        o oVar = (o) supportFragmentManager.E(string);
        if (oVar == null) {
            HashMap map2 = this.f22294d;
            o oVar2 = (o) map2.get(supportFragmentManager);
            if (oVar2 == null) {
                for (H h10 : supportFragmentManager.c.f()) {
                    if (h10 instanceof o) {
                        String tag2 = h10.getTag();
                        if (tag2 == null) {
                            C0903a c0903a = new C0903a(supportFragmentManager);
                            c0903a.o(h10);
                            c0903a.j(true, true);
                        } else if (tag2.contains(".tag.notOnly.")) {
                            C0903a c0903a2 = new C0903a(supportFragmentManager);
                            c0903a2.o(h10);
                            c0903a2.j(true, true);
                        }
                    }
                }
                o oVar3 = new o();
                map2.put(supportFragmentManager, oVar3);
                C0903a c0903a3 = new C0903a(supportFragmentManager);
                c0903a3.d(0, oVar3, string, 1);
                c0903a3.j(true, true);
                handler.obtainMessage(2, supportFragmentManager).sendToTarget();
                oVar = oVar3;
            } else {
                oVar = oVar2;
            }
        }
        if (oVar.f22297b == null) {
            oVar.f22297b = new z(activity);
        }
        return (g) oVar.f22297b.f314b;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        if (i3 == 1) {
            this.c.remove((FragmentManager) message.obj);
            return true;
        }
        if (i3 == 2) {
            this.f22294d.remove((AbstractC0924k0) message.obj);
            return true;
        }
        if (i3 == 3) {
            this.f22295e.remove((String) message.obj);
            return true;
        }
        if (i3 != 4) {
            return false;
        }
        this.f22296f.remove((String) message.obj);
        return true;
    }
}
