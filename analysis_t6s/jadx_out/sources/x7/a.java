package x7;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.unisdk.h6magic.utlis.g;
import p234s7.k;
import p245t7.c;
import p245t7.d;
import p255u7.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends RelativeLayout implements p245t7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f38429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f38430b;
    public final p245t7.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(View view) {
        super(view.getContext(), null, 0);
        p245t7.a aVar = view instanceof p245t7.a ? (p245t7.a) view : null;
        this.f38429a = view;
        this.c = aVar;
        boolean z10 = this instanceof p245t7.b;
        b bVar = b.f37820g;
        if (z10 && (aVar instanceof c)) {
            a aVar2 = (a) aVar;
            if (aVar2.getSpinnerStyle() == bVar) {
                aVar2.getView().setScaleY(-1.0f);
                return;
            }
        }
        if ((this instanceof c) && (aVar instanceof p245t7.b) && aVar.getSpinnerStyle() == bVar) {
            aVar.getView().setScaleY(-1.0f);
        }
    }

    public void a(d dVar, int i3, int i10) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.a(dVar, i3, i10);
    }

    public void b(SmartRefreshLayout smartRefreshLayout, int i3, int i10) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.b(smartRefreshLayout, i3, i10);
    }

    public boolean c(boolean z10) {
        p245t7.a aVar = this.c;
        return (aVar instanceof p245t7.b) && ((p245t7.b) aVar).c(z10);
    }

    public int d(d dVar, boolean z10) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return 0;
        }
        return aVar.d(dVar, z10);
    }

    public void e(g gVar, int i3, int i10) {
        p245t7.a aVar = this.c;
        if (aVar != null && aVar != this) {
            aVar.e(gVar, i3, i10);
            return;
        }
        View view = this.f38429a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof k) {
                gVar.f(this, ((k) layoutParams).f37635a);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof p245t7.a) && getView() == ((p245t7.a) obj).getView();
    }

    public void f(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        if ((this instanceof p245t7.b) && (aVar instanceof c)) {
            if (refreshState.isFooter) {
                refreshState = refreshState.toHeader();
            }
            if (refreshState2.isFooter) {
                refreshState2 = refreshState2.toHeader();
            }
        } else if ((this instanceof c) && (aVar instanceof p245t7.b)) {
            if (refreshState.isHeader) {
                refreshState = refreshState.toFooter();
            }
            if (refreshState2.isHeader) {
                refreshState2 = refreshState2.toFooter();
            }
        }
        aVar.f(smartRefreshLayout, refreshState, refreshState2);
    }

    public final boolean g() {
        p245t7.a aVar = this.c;
        return (aVar == null || aVar == this || !((a) aVar).g()) ? false : true;
    }

    @Override // p245t7.a
    public b getSpinnerStyle() {
        int i3;
        b bVar = this.f38430b;
        if (bVar != null) {
            return bVar;
        }
        p245t7.a aVar = this.c;
        if (aVar != null && aVar != this) {
            return aVar.getSpinnerStyle();
        }
        View view = this.f38429a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof k) {
                b bVar2 = ((k) layoutParams).f37636b;
                this.f38430b = bVar2;
                if (bVar2 != null) {
                    return bVar2;
                }
            }
            if (layoutParams != null && ((i3 = layoutParams.height) == 0 || i3 == -1)) {
                for (int i10 = 0; i10 < 5; i10++) {
                    b bVar3 = b.f37821h[i10];
                    if (bVar3.c) {
                        this.f38430b = bVar3;
                        return bVar3;
                    }
                }
            }
        }
        b bVar4 = b.f37817d;
        this.f38430b = bVar4;
        return bVar4;
    }

    @Override // p245t7.a
    public View getView() {
        View view = this.f38429a;
        return view == null ? this : view;
    }

    public final void h(int i3, float f10, int i10) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        ((a) aVar).h(i3, f10, i10);
    }

    public final void i(boolean z10, float f10, int i3, int i10, int i11) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        ((a) aVar).i(z10, f10, i3, i10, i11);
    }

    public void setPrimaryColors(int... iArr) {
        p245t7.a aVar = this.c;
        if (aVar == null || aVar == this) {
            return;
        }
        aVar.setPrimaryColors(iArr);
    }
}
