package androidx.core.view;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12730b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12731d;

    public T() {
        if (w2.c.c == null) {
            w2.c.c = new w2.c(10);
        }
    }

    public int a(int i3) {
        if (i3 < this.c) {
            return ((ByteBuffer) this.f12731d).getShort(this.f12730b + i3);
        }
        return 0;
    }

    public void b() {
        if (((MapBuilder) this.f12731d).modCount != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object d(View view);

    public abstract void e(View view, Object obj);

    public void f() {
        MapBuilder mapBuilder = (MapBuilder) this.f12731d;
        while (this.f12729a < mapBuilder.length) {
            int[] iArr = mapBuilder.presenceArray;
            int i3 = this.f12729a;
            if (iArr[i3] >= 0) {
                return;
            } else {
                this.f12729a = i3 + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f12730b) {
            e(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f12730b) {
            tag = d(view);
        } else {
            tag = view.getTag(this.f12729a);
            if (!((Class) this.f12731d).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            C0863b c0863bD = AbstractC0872f0.d(view);
            if (c0863bD == null) {
                c0863bD = new C0863b();
            }
            AbstractC0872f0.o(view, c0863bD);
            view.setTag(this.f12729a, obj);
            AbstractC0872f0.i(this.c, view);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f12729a < ((MapBuilder) this.f12731d).length;
    }

    public void remove() {
        MapBuilder mapBuilder = (MapBuilder) this.f12731d;
        b();
        if (this.f12730b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        mapBuilder.checkIsMutable$kotlin_stdlib();
        mapBuilder.removeEntryAt(this.f12730b);
        this.f12730b = -1;
        this.c = mapBuilder.modCount;
    }

    public T(MapBuilder mapBuilder) {
        this.f12731d = mapBuilder;
        this.f12730b = -1;
        this.c = mapBuilder.modCount;
        f();
    }
}
