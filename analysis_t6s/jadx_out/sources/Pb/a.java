package Pb;

import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.disposables.c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f4111b;

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean a(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean b(b bVar) {
        if (!this.f4111b) {
            synchronized (this) {
                try {
                    if (!this.f4111b) {
                        LinkedList linkedList = this.f4110a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f4110a = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // io.reactivex.rxjava3.disposables.c
    public final boolean c(b bVar) {
        if (this.f4111b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f4111b) {
                    return false;
                }
                LinkedList linkedList = this.f4110a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f4111b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f4111b) {
                    return;
                }
                this.f4111b = true;
                LinkedList linkedList = this.f4110a;
                ArrayList arrayList = null;
                this.f4110a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((b) it.next()).dispose();
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new CompositeException(arrayList);
                    }
                    throw d.f((Throwable) arrayList.get(0));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f4111b;
    }
}
