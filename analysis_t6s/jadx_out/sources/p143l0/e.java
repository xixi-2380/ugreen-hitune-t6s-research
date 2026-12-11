package p143l0;

import androidx.collection.D;
import androidx.core.util.a;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35434b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f35433a = i3;
        this.f35434b = obj;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        switch (this.f35433a) {
            case 0:
                f fVar = (f) obj;
                if (fVar == null) {
                    fVar = new f(-3);
                }
                ((z) this.f35434b).j0(fVar);
                return;
            default:
                f fVar2 = (f) obj;
                synchronized (g.c) {
                    try {
                        D d10 = g.f35439d;
                        ArrayList arrayList = (ArrayList) d10.get((String) this.f35434b);
                        if (arrayList == null) {
                            return;
                        }
                        d10.remove((String) this.f35434b);
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ((a) arrayList.get(i3)).accept(fVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
