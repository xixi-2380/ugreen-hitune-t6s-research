package l9;

import androidx.fragment.app.H;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ll9/a;", "Landroidx/fragment/app/H;", "<init>", "()V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35656b;
    public final ArrayList c = new ArrayList();

    public abstract void i(d dVar);

    public final void k() {
        this.f35656b = true;
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p051dc.a) it.next()).invoke();
        }
        arrayList.clear();
    }

    public abstract void l(d dVar);
}
