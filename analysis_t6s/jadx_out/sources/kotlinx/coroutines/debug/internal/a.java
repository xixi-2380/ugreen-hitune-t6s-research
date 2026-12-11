package kotlinx.coroutines.debug.internal;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f35126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35127b = -1;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f35128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f35129e;

    public a(b bVar, Function2 function2) {
        this.f35129e = bVar;
        this.f35126a = function2;
        a();
    }

    public final void a() {
        T t3;
        while (true) {
            int i3 = this.f35127b + 1;
            this.f35127b = i3;
            b bVar = this.f35129e;
            if (i3 >= bVar.f35131a) {
                return;
            }
            k kVar = (k) bVar.f35133d.get(i3);
            if (kVar != null && (t3 = kVar.get()) != 0) {
                this.c = t3;
                Object obj = bVar.f35134e.get(this.f35127b);
                if (obj instanceof l) {
                    obj = ((l) obj).f35147a;
                }
                if (obj != null) {
                    this.f35128d = obj;
                    return;
                }
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35127b < this.f35129e.f35131a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f35127b >= this.f35129e.f35131a) {
            throw new NoSuchElementException();
        }
        Object obj = this.c;
        if (obj == null) {
            kotlin.jvm.internal.h.n("key");
            throw null;
        }
        Object obj2 = this.f35128d;
        if (obj2 == null) {
            kotlin.jvm.internal.h.n(TmpConstant.PROPERTY_VALUE);
            throw null;
        }
        Object objInvoke = this.f35126a.invoke(obj, obj2);
        a();
        return objInvoke;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("not implemented");
    }
}
