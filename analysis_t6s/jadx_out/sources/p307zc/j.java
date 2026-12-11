package p307zc;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f39627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f39628b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f39629d;

    public j(m mVar, ArrayList arrayList, String str) {
        this.f39627a = mVar;
        this.f39628b = arrayList;
        this.c = str;
        j jVar = null;
        if (str != null) {
            m mVarA = mVar != null ? mVar.a() : null;
            ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m mVar2 = (m) it.next();
                arrayList2.add(mVar2 != null ? mVar2.a() : null);
            }
            jVar = new j(mVarA, arrayList2, null);
        }
        this.f39629d = jVar;
    }
}
