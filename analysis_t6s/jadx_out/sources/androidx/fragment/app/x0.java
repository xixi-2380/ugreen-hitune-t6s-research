package androidx.fragment.app;

import Y0.C0288n;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f13132a = new C0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E0 f13133b;

    static {
        E0 e10 = null;
        try {
            e10 = (E0) C0288n.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f13133b = e10;
    }

    public static final void a(int i3, ArrayList views) {
        kotlin.jvm.internal.h.g(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i3);
        }
    }
}
