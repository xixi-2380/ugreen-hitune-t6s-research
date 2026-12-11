package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cloneable f12938b;

    public N(AbstractC0924k0 abstractC0924k0) {
        this.f12937a = abstractC0924k0;
        this.f12938b = new CopyOnWriteArrayList();
    }

    public void a(H f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.a(f10, bundle, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentActivityCreated(abstractC0924k0, f10, bundle);
            }
        }
    }

    public void b(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        M m2 = abstractC0924k0.x.f12946b;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.b(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentAttached(abstractC0924k0, f10, m2);
            }
        }
    }

    public void c(H f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.c(f10, bundle, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentCreated(abstractC0924k0, f10, bundle);
            }
        }
    }

    public void d(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.d(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentDestroyed(abstractC0924k0, f10);
            }
        }
    }

    public void e(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.e(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentDetached(abstractC0924k0, f10);
            }
        }
    }

    public void f(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.f(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentPaused(abstractC0924k0, f10);
            }
        }
    }

    public void g(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        M m2 = abstractC0924k0.x.f12946b;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.g(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentPreAttached(abstractC0924k0, f10, m2);
            }
        }
    }

    public void h(H f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.h(f10, bundle, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentPreCreated(abstractC0924k0, f10, bundle);
            }
        }
    }

    public void i(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.i(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentResumed(abstractC0924k0, f10);
            }
        }
    }

    public void j(H f10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.j(f10, bundle, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentSaveInstanceState(abstractC0924k0, f10, bundle);
            }
        }
    }

    public void k(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.k(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentStarted(abstractC0924k0, f10);
            }
        }
    }

    public void l(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.l(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentStopped(abstractC0924k0, f10);
            }
        }
    }

    public void m(H f10, View v3, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        kotlin.jvm.internal.h.g(v3, "v");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.m(f10, v3, bundle, true);
        }
        for (V v8 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v8.getClass();
            } else {
                v8.f12951a.onFragmentViewCreated(abstractC0924k0, f10, v3, bundle);
            }
        }
    }

    public void n(H f10, boolean z10) {
        kotlin.jvm.internal.h.g(f10, "f");
        AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) this.f12937a;
        H h10 = abstractC0924k0.f13039z;
        if (h10 != null) {
            AbstractC0924k0 parentFragmentManager = h10.getParentFragmentManager();
            kotlin.jvm.internal.h.f(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f13031p.n(f10, true);
        }
        for (V v3 : (CopyOnWriteArrayList) this.f12938b) {
            if (z10) {
                v3.getClass();
            } else {
                v3.f12951a.onFragmentViewDestroyed(abstractC0924k0, f10);
            }
        }
    }

    public N(Animation animation) {
        this.f12937a = animation;
        this.f12938b = null;
    }

    public N(Animator animator) {
        this.f12937a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f12938b = animatorSet;
        animatorSet.play(animator);
    }
}
