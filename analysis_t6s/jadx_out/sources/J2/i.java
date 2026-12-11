package J2;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2899a = new ArrayList(2);

    public final synchronized void a(h hVar) {
        this.f2899a.add(hVar);
    }

    public final synchronized void b(String str, Exception exc) {
        Log.e("FdingControllerListener", str, exc);
    }

    @Override // J2.h
    public final synchronized void onFailure(String str, Throwable th) {
        int size = this.f2899a.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) this.f2899a.get(i3);
                if (hVar != null) {
                    hVar.onFailure(str, th);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onFailure", e10);
            }
        }
    }

    @Override // J2.h
    public final synchronized void onFinalImageSet(String str, Object obj, Animatable animatable) {
        int size = this.f2899a.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) this.f2899a.get(i3);
                if (hVar != null) {
                    hVar.onFinalImageSet(str, obj, animatable);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onFinalImageSet", e10);
            }
        }
    }

    @Override // J2.h
    public final void onIntermediateImageFailed(String str, Throwable th) {
        ArrayList arrayList = this.f2899a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) arrayList.get(i3);
                if (hVar != null) {
                    hVar.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onIntermediateImageFailed", e10);
            }
        }
    }

    @Override // J2.h
    public final void onIntermediateImageSet(String str, Object obj) {
        ArrayList arrayList = this.f2899a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) arrayList.get(i3);
                if (hVar != null) {
                    hVar.onIntermediateImageSet(str, obj);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onIntermediateImageSet", e10);
            }
        }
    }

    @Override // J2.h
    public final synchronized void onRelease(String str) {
        int size = this.f2899a.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) this.f2899a.get(i3);
                if (hVar != null) {
                    hVar.onRelease(str);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onRelease", e10);
            }
        }
    }

    @Override // J2.h
    public final synchronized void onSubmit(String str, Object obj) {
        int size = this.f2899a.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                h hVar = (h) this.f2899a.get(i3);
                if (hVar != null) {
                    hVar.onSubmit(str, obj);
                }
            } catch (Exception e10) {
                b("InternalListener exception in onSubmit", e10);
            }
        }
    }
}
