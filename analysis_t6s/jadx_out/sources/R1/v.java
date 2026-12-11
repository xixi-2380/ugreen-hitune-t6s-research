package R1;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.util.d f4419b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Priority f4420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.d f4421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f4422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4423g;

    public v(ArrayList arrayList, androidx.core.util.d dVar) {
        this.f4419b = dVar;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f4418a = arrayList;
        this.c = 0;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        List list = this.f4422f;
        if (list != null) {
            this.f4419b.release(list);
        }
        this.f4422f = null;
        Iterator it = this.f4418a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return ((com.bumptech.glide.load.data.e) this.f4418a.get(0)).b();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        List list = this.f4422f;
        p071f2.f.c(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f4423g = true;
        Iterator it = this.f4418a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final DataSource d() {
        return ((com.bumptech.glide.load.data.e) this.f4418a.get(0)).d();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(Priority priority, com.bumptech.glide.load.data.d dVar) {
        this.f4420d = priority;
        this.f4421e = dVar;
        this.f4422f = (List) this.f4419b.acquire();
        ((com.bumptech.glide.load.data.e) this.f4418a.get(this.c)).e(priority, this);
        if (this.f4423g) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        if (obj != null) {
            this.f4421e.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.f4423g) {
            return;
        }
        if (this.c < this.f4418a.size() - 1) {
            this.c++;
            e(this.f4420d, this.f4421e);
        } else {
            p071f2.f.b(this.f4422f);
            this.f4421e.c(new GlideException("Fetch failed", new ArrayList(this.f4422f)));
        }
    }
}
