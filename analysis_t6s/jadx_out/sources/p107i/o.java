package p107i;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.C0366b;
import androidx.collection.g;
import androidx.core.os.c;
import androidx.core.os.d;
import com.facebook.hermes.intl.Constants;
import java.lang.ref.WeakReference;
import java.util.Objects;
import p071f2.e;
import p154m.a;
import p154m.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f30966a = new n(new e(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f30967b = -100;
    public static c c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f30968d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f30969e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30970f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f30971g = new g(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f30972h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f30973i = new Object();

    public static void a() throws IllegalAccessException {
        c cVar;
        g gVar = f30971g;
        gVar.getClass();
        C0366b c0366b = new C0366b(gVar);
        while (c0366b.hasNext()) {
            o oVar = (o) ((WeakReference) c0366b.next()).get();
            if (oVar != null) {
                y yVar = (y) oVar;
                Context context = yVar.k;
                if (f(context) && (cVar = c) != null && !cVar.equals(f30968d)) {
                    f30966a.execute(new androidx.profileinstaller.e(context, 3));
                }
                yVar.u(true, true);
            }
        }
    }

    public static c b() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objC = c();
            if (objC != null) {
                return new c(new d(AbstractC1760m.a(objC)));
            }
        } else {
            c cVar = c;
            if (cVar != null) {
                return cVar;
            }
        }
        return c.f12676b;
    }

    public static Object c() {
        Context context;
        g gVar = f30971g;
        gVar.getClass();
        C0366b c0366b = new C0366b(gVar);
        while (c0366b.hasNext()) {
            o oVar = (o) ((WeakReference) c0366b.next()).get();
            if (oVar != null && (context = ((y) oVar).k) != null) {
                return context.getSystemService(Constants.LOCALE);
            }
        }
        return null;
    }

    public static boolean f(Context context) {
        if (f30969e == null) {
            try {
                int i3 = F.f30865a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) F.class), E.a() | 128).metaData;
                if (bundle != null) {
                    f30969e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f30969e = Boolean.FALSE;
            }
        }
        return f30969e.booleanValue();
    }

    public static void j(y yVar) {
        synchronized (f30972h) {
            try {
                g gVar = f30971g;
                gVar.getClass();
                C0366b c0366b = new C0366b(gVar);
                while (c0366b.hasNext()) {
                    o oVar = (o) ((WeakReference) c0366b.next()).get();
                    if (oVar == yVar || oVar == null) {
                        c0366b.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void l(c cVar) {
        Objects.requireNonNull(cVar);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objC = c();
            if (objC != null) {
                AbstractC1760m.b(objC, AbstractC1759l.a(cVar.f12677a.f12678a.toLanguageTags()));
                return;
            }
            return;
        }
        if (cVar.equals(c)) {
            return;
        }
        synchronized (f30972h) {
            c = cVar;
            a();
        }
    }

    public static void p(int i3) {
        if (i3 != -1 && i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (f30967b != i3) {
            f30967b = i3;
            synchronized (f30972h) {
                try {
                    g gVar = f30971g;
                    gVar.getClass();
                    C0366b c0366b = new C0366b(gVar);
                    while (c0366b.hasNext()) {
                        o oVar = (o) ((WeakReference) c0366b.next()).get();
                        if (oVar != null) {
                            ((y) oVar).u(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void t(Context context) {
        if (f(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f30970f) {
                    return;
                }
                f30966a.execute(new androidx.profileinstaller.e(context, 2));
                return;
            }
            synchronized (f30973i) {
                try {
                    c cVar = c;
                    if (cVar == null) {
                        if (f30968d == null) {
                            f30968d = c.a(p055e0.e.e(context));
                        }
                        if (f30968d.f12677a.f12678a.isEmpty()) {
                        } else {
                            c = f30968d;
                        }
                    } else if (!cVar.equals(f30968d)) {
                        c cVar2 = c;
                        f30968d = cVar2;
                        p055e0.e.d(context, cVar2.f12677a.f12678a.toLanguageTags());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void d();

    public abstract void e();

    public abstract void g();

    public abstract void h();

    public abstract boolean k(int i3);

    public abstract void m(int i3);

    public abstract void n(View view);

    public abstract void o(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void q(CharSequence charSequence);

    public abstract b r(a aVar);
}
