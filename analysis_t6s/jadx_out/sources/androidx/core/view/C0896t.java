package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC1936f;

/* JADX INFO: renamed from: androidx.core.view.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0896t implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12790b;
    public final Object c;

    public /* synthetic */ C0896t(Object obj, int i3) {
        this.f12789a = i3;
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f12789a) {
            case 0:
                return this.f12790b < ((Menu) this.c).size();
            case 1:
                return this.f12790b < ((ViewGroup) this.c).getChildCount();
            case 2:
                return this.f12790b < ((AbstractC1936f) this.c).size();
            case 3:
                return this.f12790b < ((double[]) this.c).length;
            case 4:
                return this.f12790b < ((float[]) this.c).length;
            default:
                return this.f12790b < ((Object[]) this.c).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f12789a) {
            case 0:
                Menu menu = (Menu) this.c;
                int i3 = this.f12790b;
                this.f12790b = i3 + 1;
                MenuItem item = menu.getItem(i3);
                if (item != null) {
                    return item;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                ViewGroup viewGroup = (ViewGroup) this.c;
                int i10 = this.f12790b;
                this.f12790b = i10 + 1;
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC1936f abstractC1936f = (AbstractC1936f) this.c;
                int i11 = this.f12790b;
                this.f12790b = i11 + 1;
                return abstractC1936f.get(i11);
            case 3:
                try {
                    double[] dArr = (double[]) this.c;
                    int i12 = this.f12790b;
                    this.f12790b = i12 + 1;
                    return Double.valueOf(dArr[i12]);
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.f12790b--;
                    throw new NoSuchElementException(e10.getMessage());
                }
            case 4:
                try {
                    float[] fArr = (float[]) this.c;
                    int i13 = this.f12790b;
                    this.f12790b = i13 + 1;
                    return Float.valueOf(fArr[i13]);
                } catch (ArrayIndexOutOfBoundsException e11) {
                    this.f12790b--;
                    throw new NoSuchElementException(e11.getMessage());
                }
            default:
                try {
                    Object[] objArr = (Object[]) this.c;
                    int i14 = this.f12790b;
                    this.f12790b = i14 + 1;
                    return objArr[i14];
                } catch (ArrayIndexOutOfBoundsException e12) {
                    this.f12790b--;
                    throw new NoSuchElementException(e12.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        kotlin.m mVar;
        switch (this.f12789a) {
            case 0:
                Menu menu = (Menu) this.c;
                int i3 = this.f12790b - 1;
                this.f12790b = i3;
                MenuItem item = menu.getItem(i3);
                if (item != null) {
                    menu.removeItem(item.getItemId());
                    mVar = kotlin.m.f33901a;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    throw new IndexOutOfBoundsException();
                }
                return;
            case 1:
                ViewGroup viewGroup = (ViewGroup) this.c;
                int i10 = this.f12790b - 1;
                this.f12790b = i10;
                viewGroup.removeViewAt(i10);
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0896t(Object[] array) {
        this.f12789a = 5;
        kotlin.jvm.internal.h.g(array, "array");
        this.c = array;
    }

    public C0896t(float[] array) {
        this.f12789a = 4;
        kotlin.jvm.internal.h.g(array, "array");
        this.c = array;
    }

    public C0896t(double[] array) {
        this.f12789a = 3;
        kotlin.jvm.internal.h.g(array, "array");
        this.c = array;
    }
}
