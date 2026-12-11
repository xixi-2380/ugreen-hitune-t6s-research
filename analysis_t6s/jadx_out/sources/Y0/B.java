package Y0;

import android.view.ViewGroup;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0275a f5946a = new C0275a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f5947b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, x xVar) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (xVar == null) {
            xVar = f5946a;
        }
        x xVarClone = xVar.clone();
        c(viewGroup, xVarClone);
        viewGroup.setTag(R.id.transition_current_scene, null);
        A a2 = new A();
        a2.f5944a = xVarClone;
        a2.f5945b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(a2);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(a2);
    }

    public static androidx.collection.f b() {
        androidx.collection.f fVar;
        ThreadLocal threadLocal = f5947b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (fVar = (androidx.collection.f) weakReference.get()) != null) {
            return fVar;
        }
        androidx.collection.f fVar2 = new androidx.collection.f(0);
        threadLocal.set(new WeakReference(fVar2));
        return fVar2;
    }

    public static void c(ViewGroup viewGroup, x xVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((x) it.next()).z(viewGroup);
            }
        }
        if (xVar != null) {
            xVar.i(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
    }
}
