package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.Q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f9176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.text.selection.N f9177b;
    public final androidx.compose.ui.text.input.w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f9180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.input.q f9181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L f9182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0505l f9183i;
    public final s j;
    public final Function1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9184l;

    public D(I i3, androidx.compose.foundation.text.selection.N n6, androidx.compose.ui.text.input.w wVar, boolean z10, boolean z11, Q q3, androidx.compose.ui.text.input.q qVar, L l3, C0505l c0505l, Function1 function1, int i10) {
        s sVar = AbstractC0498e.f9233a;
        this.f9176a = i3;
        this.f9177b = n6;
        this.c = wVar;
        this.f9178d = z10;
        this.f9179e = z11;
        this.f9180f = q3;
        this.f9181g = qVar;
        this.f9182h = l3;
        this.f9183i = c0505l;
        this.j = sVar;
        this.k = function1;
        this.f9184l = i10;
    }

    public final void a(List list) {
        androidx.compose.ui.text.input.i iVar = this.f9176a.f9200d;
        ArrayList arrayListG1 = kotlin.collections.s.g1(list);
        arrayListG1.add(0, new androidx.compose.ui.text.input.j());
        this.k.invoke(iVar.a(arrayListG1));
    }
}
