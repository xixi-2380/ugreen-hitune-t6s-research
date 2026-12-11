package Y1;

import I1.l;
import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import p287y1.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6055a;

    public c(int i3) {
        switch (i3) {
            case 1:
                this.f6055a = new ArrayList();
                break;
            default:
                this.f6055a = new ArrayList();
                break;
        }
    }

    public void a(Path path) {
        ArrayList arrayList = this.f6055a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v vVar = (v) arrayList.get(size);
            Matrix matrix = l.f2607a;
            if (vVar != null && !vVar.f39292a) {
                l.a(path, vVar.f39294d.m() / 100.0f, vVar.f39295e.m() / 100.0f, vVar.f39296f.m() / 360.0f);
            }
        }
    }

    public synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (b bVar : this.f6055a) {
            if ((bVar.f6053a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f6054b)) && !arrayList.contains(bVar.f6054b)) {
                arrayList.add(bVar.f6054b);
            }
        }
        return arrayList;
    }
}
