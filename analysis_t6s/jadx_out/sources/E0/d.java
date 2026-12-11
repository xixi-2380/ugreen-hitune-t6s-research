package E0;

import androidx.collection.E;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.n0;
import com.google.common.reflect.x;
import java.io.PrintWriter;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1169b;

    public d(C c, n0 store) {
        this.f1168a = c;
        h.g(store, "store");
        C0.a defaultCreationExtras = C0.a.f521b;
        h.g(defaultCreationExtras, "defaultCreationExtras");
        x xVar = new x(store, c.c, defaultCreationExtras);
        InterfaceC1944d interfaceC1944dF = ve.a.F(c.class);
        String strV = interfaceC1944dF.v();
        if (strV == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f1169b = (c) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
    }

    public final void b(String str, PrintWriter printWriter) {
        E e10 = this.f1169b.f1167b;
        if (e10.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (e10.c <= 0) {
                return;
            }
            if (e10.f8034b[0] != null) {
                throw new ClassCastException();
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(e10.f8033a[0]);
            printWriter.print(": ");
            throw null;
        }
    }

    public final String toString() {
        int iLastIndexOf;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Object obj = this.f1168a;
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb2.append(simpleName);
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        sb2.append("}}");
        return sb2.toString();
    }
}
