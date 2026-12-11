package B4;

import C4.G;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.InterfaceC0391t;
import androidx.compose.animation.core.e0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.C1155y;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements k, Y3.d, e0, androidx.compose.ui.text.input.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f287b;
    public final Object c;

    public /* synthetic */ r(int i3, int i10, Object obj) {
        this.f286a = i3;
        this.f287b = i10;
        this.c = obj;
    }

    @Override // B4.k
    public l E() {
        return new s(this.f286a, this.f287b, (A3.a) this.c);
    }

    @Override // Y3.d
    public int c() {
        int i3 = this.f286a;
        return i3 == -1 ? ((C4.w) this.c).t() : i3;
    }

    @Override // Y3.d
    public int d() {
        return this.f286a;
    }

    @Override // androidx.compose.ui.text.input.q
    public int e(int i3) {
        int iE = ((androidx.compose.ui.text.input.q) this.c).e(i3);
        if (i3 < 0 || i3 > this.f287b) {
            return iE;
        }
        int i10 = this.f286a;
        if (iE < 0 || iE > i10) {
            throw new IllegalStateException(D0.c.m(androidx.media3.common.d.l(i3, iE, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, "), i10, ']').toString());
        }
        return iE;
    }

    @Override // Y3.d
    public int f() {
        return this.f287b;
    }

    @Override // androidx.compose.ui.text.input.q
    public int g(int i3) {
        int iG = ((androidx.compose.ui.text.input.q) this.c).g(i3);
        if (i3 < 0 || i3 > this.f286a) {
            return iG;
        }
        int i10 = this.f287b;
        if (iG < 0 || iG > i10) {
            throw new IllegalStateException(D0.c.m(androidx.media3.common.d.l(i3, iG, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, "), i10, ']').toString());
        }
        return iG;
    }

    @Override // androidx.compose.animation.core.e0
    public int i() {
        return this.f287b;
    }

    @Override // androidx.compose.animation.core.e0
    public int n() {
        return this.f286a;
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.c).r(j, abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.c).w(j, abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    public r(androidx.compose.ui.text.input.q qVar, int i3, int i10) {
        this.c = qVar;
        this.f286a = i3;
        this.f287b = i10;
    }

    public r() {
        this.c = new A3.a(5);
        this.f286a = 8000;
        this.f287b = 8000;
    }

    public r(Context context, XmlResourceParser xmlResourceParser) {
        this.c = new ArrayList();
        this.f287b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), p001a0.q.f7097i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 0) {
                this.f286a = typedArrayObtainStyledAttributes.getResourceId(index, this.f286a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f287b);
                this.f287b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new p001a0.n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public r(int i3, int i10, InterfaceC0391t interfaceC0391t) {
        this.f286a = i3;
        this.f287b = i10;
        this.c = new D1.e(new androidx.compose.animation.core.A(i3, i10, interfaceC0391t));
    }

    public r(Y3.b bVar, C1155y c1155y) {
        C4.w wVar = bVar.c;
        this.c = wVar;
        wVar.A(12);
        int iT = wVar.t();
        if ("audio/raw".equals(c1155y.f20969l)) {
            int iM = G.m(c1155y.f20955A, c1155y.f20980y);
            if (iT == 0 || iT % iM != 0) {
                StringBuilder sb2 = new StringBuilder(88);
                sb2.append("Audio sample size mismatch. stsd sample size: ");
                sb2.append(iM);
                sb2.append(", stsz sample size: ");
                sb2.append(iT);
                Log.w("AtomParsers", sb2.toString());
                iT = iM;
            }
        }
        this.f286a = iT == 0 ? -1 : iT;
        this.f287b = wVar.t();
    }
}
