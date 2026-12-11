package androidx.constraintlayout.widget;

import Y.a;
import Y.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;
import p001a0.b;
import p001a0.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12628i;
    public a j;

    public Barrier(Context context) {
        super(context);
        this.f6908a = new int[32];
        this.f6913g = new HashMap();
        this.c = context;
        h(null);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.j.f5776t0;
    }

    public int getMargin() {
        return this.j.f5777u0;
    }

    public int getType() {
        return this.f12627h;
    }

    @Override // p001a0.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        a aVar = new a();
        aVar.f5775s0 = 0;
        aVar.f5776t0 = true;
        aVar.f5777u0 = 0;
        aVar.f5778v0 = false;
        this.j = aVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f7091b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.j.f5776t0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.j.f5777u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6910d = this.j;
        k();
    }

    @Override // p001a0.b
    public final void i(e eVar, boolean z10) {
        int i3 = this.f12627h;
        this.f12628i = i3;
        if (z10) {
            if (i3 == 5) {
                this.f12628i = 1;
            } else if (i3 == 6) {
                this.f12628i = 0;
            }
        } else if (i3 == 5) {
            this.f12628i = 0;
        } else if (i3 == 6) {
            this.f12628i = 1;
        }
        if (eVar instanceof a) {
            ((a) eVar).f5775s0 = this.f12628i;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.j.f5776t0 = z10;
    }

    public void setDpMargin(int i3) {
        this.j.f5777u0 = (int) ((i3 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i3) {
        this.j.f5777u0 = i3;
    }

    public void setType(int i3) {
        this.f12627h = i3;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
