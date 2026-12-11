package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.AbstractC0748e;
import androidx.compose.ui.layout.InterfaceC0747d;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements androidx.compose.ui.modifier.f, InterfaceC0747d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f8952f = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f8953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f8954b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutDirection f8955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Orientation f8956e;

    public o(p pVar, k kVar, boolean z10, LayoutDirection layoutDirection, Orientation orientation) {
        this.f8953a = pVar;
        this.f8954b = kVar;
        this.c = z10;
        this.f8955d = layoutDirection;
        this.f8956e = orientation;
    }

    public final boolean a(j jVar, int i3) {
        Orientation orientation = this.f8956e;
        if (i3 == 5 || i3 == 6) {
            if (orientation == Orientation.Horizontal) {
                return false;
            }
        } else if (i3 == 3 || i3 == 4) {
            if (orientation == Orientation.Vertical) {
                return false;
            }
        } else if (i3 != 1 && i3 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (b(i3)) {
            if (jVar.f8947b >= this.f8953a.a() - 1) {
                return false;
            }
        } else if (jVar.f8946a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean b(int i3) {
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            boolean z10 = this.c;
            if (i3 != 5) {
                if (i3 != 6) {
                    LayoutDirection layoutDirection = this.f8955d;
                    if (i3 == 3) {
                        int i10 = m.f8949a[layoutDirection.ordinal()];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (z10) {
                                return false;
                            }
                        }
                    } else {
                        if (i3 != 4) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int i11 = m.f8949a[layoutDirection.ordinal()];
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (z10) {
                            return false;
                        }
                    }
                } else if (z10) {
                    return false;
                }
            }
            return z10;
        }
        return true;
    }

    @Override // androidx.compose.ui.modifier.f
    public final androidx.compose.ui.modifier.h getKey() {
        return AbstractC0748e.f11500a;
    }

    @Override // androidx.compose.ui.modifier.f
    public final Object getValue() {
        return this;
    }
}
