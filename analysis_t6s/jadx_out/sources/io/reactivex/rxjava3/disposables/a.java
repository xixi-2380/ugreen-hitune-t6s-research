package io.reactivex.rxjava3.disposables;

import androidx.compose.runtime.changelist.D;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D f32725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f32726b;

    public static void f(D d10) {
        if (d10 == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : (Object[]) d10.f10690d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw io.reactivex.rxjava3.internal.util.d.f((Throwable) arrayList.get(0));
        }
    }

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
        Objects.requireNonNull(bVar, "disposable is null");
        if (!this.f32726b) {
            synchronized (this) {
                try {
                    if (!this.f32726b) {
                        D d10 = this.f32725a;
                        if (d10 == null) {
                            d10 = new D();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            d10.f10688a = iNumberOfLeadingZeros - 1;
                            d10.c = (int) (0.75f * iNumberOfLeadingZeros);
                            d10.f10690d = new Object[iNumberOfLeadingZeros];
                            this.f32725a = d10;
                        }
                        d10.c(bVar);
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
        Object obj;
        Objects.requireNonNull(bVar, "disposable is null");
        if (this.f32726b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f32726b) {
                    return false;
                }
                D d10 = this.f32725a;
                if (d10 != null) {
                    Object[] objArr = (Object[]) d10.f10690d;
                    int i3 = d10.f10688a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i10 = (iHashCode ^ (iHashCode >>> 16)) & i3;
                    Object obj2 = objArr[i10];
                    if (obj2 != null) {
                        if (obj2.equals(bVar)) {
                            d10.f(objArr, i10, i3);
                        } else {
                            do {
                                i10 = (i10 + 1) & i3;
                                obj = objArr[i10];
                                if (obj == null) {
                                }
                            } while (!obj.equals(bVar));
                            d10.f(objArr, i10, i3);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f32726b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f32726b) {
                    return;
                }
                this.f32726b = true;
                D d10 = this.f32725a;
                this.f32725a = null;
                f(d10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int g() {
        if (this.f32726b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f32726b) {
                    return 0;
                }
                D d10 = this.f32725a;
                return d10 != null ? d10.f10689b : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32726b;
    }
}
