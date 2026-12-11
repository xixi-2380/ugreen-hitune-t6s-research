package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0661b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.v0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: renamed from: androidx.compose.runtime.changelist.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0669e extends C {
    public static final C0669e c = new C0669e(0, 2, 1);

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        C0661b c0661b = (C0661b) d10.e(0);
        Object objE = d10.e(1);
        if (objE instanceof v0) {
            rVar.f10831b.add(((v0) objE).f10988a);
        }
        if (b10.f10615n != 0) {
            C0663c.u("Can only append a slot if not current inserting");
            throw null;
        }
        int i3 = b10.f10612i;
        int i10 = b10.j;
        int iC = b10.c(c0661b);
        int iF = b10.f(b10.p(iC + 1), b10.f10606b);
        b10.f10612i = iF;
        b10.j = iF;
        b10.s(1, iC);
        if (i3 >= iF) {
            i3++;
            i10++;
        }
        b10.c[iF] = objE;
        b10.f10612i = i3;
        b10.j = i10;
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        if (i3 == 0) {
            return "anchor";
        }
        return i3 == 1 ? TmpConstant.PROPERTY_VALUE : super.c(i3);
    }
}
