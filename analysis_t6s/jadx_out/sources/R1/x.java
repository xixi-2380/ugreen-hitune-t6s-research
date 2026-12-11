package R1;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final B f4426e = new B(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C f4427f = new C(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.reflect.x f4430d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4428a = new ArrayList();
    public final HashSet c = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4429b = f4426e;

    public x(com.google.common.reflect.x xVar) {
        this.f4430d = xVar;
    }

    public final synchronized r a(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (w wVar : this.f4428a) {
                if (this.c.contains(wVar)) {
                    z10 = true;
                } else if (wVar.f4424a.isAssignableFrom(cls) && wVar.f4425b.isAssignableFrom(cls2)) {
                    this.c.add(wVar);
                    arrayList.add(wVar.c.C(this));
                    this.c.remove(wVar);
                }
            }
            if (arrayList.size() > 1) {
                B b10 = this.f4429b;
                com.google.common.reflect.x xVar = this.f4430d;
                b10.getClass();
                return new C0245b(2, arrayList, xVar);
            }
            if (arrayList.size() == 1) {
                return (r) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry$NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f4427f;
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList b(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (w wVar : this.f4428a) {
                if (!this.c.contains(wVar) && wVar.f4424a.isAssignableFrom(cls)) {
                    this.c.add(wVar);
                    arrayList.add(wVar.c.C(this));
                    this.c.remove(wVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (w wVar : this.f4428a) {
            if (!arrayList.contains(wVar.f4425b) && wVar.f4424a.isAssignableFrom(cls)) {
                arrayList.add(wVar.f4425b);
            }
        }
        return arrayList;
    }
}
