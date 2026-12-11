package p268w0;

import M5.e;
import android.os.Build;
import java.util.ArrayList;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.C1981w;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p078fc.b;
import p192p2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f38007d;

    public d(e eVar) {
        this.f38007d = eVar;
    }

    @Override // p078fc.b
    public final void O(Throwable th) {
        this.f38007d.f38008a.e(th);
    }

    @Override // p078fc.b
    public final void P(i iVar) {
        e eVar = this.f38007d;
        eVar.c = iVar;
        i iVar2 = eVar.c;
        i iVar3 = eVar.f38008a;
        c cVar = iVar3.f38015g;
        c cVar2 = iVar3.f38017i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? l.a() : p095h3.d.w();
        p082g1.c cVar3 = new p082g1.c();
        cVar3.f30464a = cVar;
        cVar3.f30465b = iVar2;
        cVar3.c = cVar2;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                cVar3.i(str, 0, str.length(), 1, true, new C1981w(str, 1));
            }
        }
        eVar.f38009b = cVar3;
        i iVar4 = eVar.f38008a;
        iVar4.getClass();
        ArrayList arrayList = new ArrayList();
        iVar4.f38010a.writeLock().lock();
        try {
            iVar4.c = 1;
            arrayList.addAll(iVar4.f38011b);
            iVar4.f38011b.clear();
            iVar4.f38010a.writeLock().unlock();
            iVar4.f38012d.post(new e(arrayList, iVar4.c, (Throwable) null));
        } catch (Throwable th) {
            iVar4.f38010a.writeLock().unlock();
            throw th;
        }
    }
}
