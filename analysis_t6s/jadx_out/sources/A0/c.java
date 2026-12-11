package A0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.Violation;
import java.util.Set;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45a = b.c;

    public static b a(H h10) {
        while (h10 != null) {
            if (h10.isAdded()) {
                h.f(h10.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            h10 = h10.getParentFragment();
        }
        return f45a;
    }

    public static void b(b bVar, Violation violation) {
        H fragment = violation.getFragment();
        String name = fragment.getClass().getName();
        Set set = bVar.f43a;
        if (set.contains(FragmentStrictMode$Flag.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), violation);
        }
        if (set.contains(FragmentStrictMode$Flag.PENALTY_DEATH)) {
            a aVar = new a(0, name, violation);
            if (!fragment.isAdded()) {
                aVar.run();
                throw null;
            }
            Handler handler = fragment.getParentFragmentManager().x.c;
            if (h.b(handler.getLooper(), Looper.myLooper())) {
                aVar.run();
                throw null;
            }
            handler.post(aVar);
        }
    }

    public static void c(Violation violation) {
        if (AbstractC0924k0.N(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(violation.getFragment().getClass().getName()), violation);
        }
    }

    public static final void d(H fragment, String previousFragmentId) {
        h.g(fragment, "fragment");
        h.g(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        c(fragmentReuseViolation);
        b bVarA = a(fragment);
        if (bVarA.f43a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE) && e(bVarA, fragment.getClass(), FragmentReuseViolation.class)) {
            b(bVarA, fragmentReuseViolation);
        }
    }

    public static boolean e(b bVar, Class cls, Class cls2) {
        Set set = (Set) bVar.f44b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (!h.b(cls2.getSuperclass(), Violation.class)) {
            if (s.x0(cls2.getSuperclass(), set)) {
                return false;
            }
        }
        return !set.contains(cls2);
    }
}
