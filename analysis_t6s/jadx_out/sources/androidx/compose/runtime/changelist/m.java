package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0661b;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0671d;
import androidx.compose.runtime.v0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f10710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f10711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f10712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f10713g;
    public final /* synthetic */ int c;

    static {
        int i3 = 1;
        f10710d = new m(i3, 2, 0);
        int i10 = 1;
        f10711e = new m(i10, i10, 1);
        f10712f = new m(i3, 2, 2);
        int i11 = 1;
        f10713g = new m(i11, i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i3, int i10, int i11) {
        super(i3, i10);
        this.c = i11;
    }

    @Override // androidx.compose.runtime.changelist.C
    public final void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        int iC;
        int iO;
        switch (this.c) {
            case 0:
                Object objInvoke = ((p051dc.a) d10.e(0)).invoke();
                C0661b c0661b = (C0661b) d10.e(1);
                int iD = d10.d(0);
                c0661b.getClass();
                b10.K(b10.c(c0661b), objInvoke);
                interfaceC0671d.c(iD, objInvoke);
                interfaceC0671d.e(objInvoke);
                break;
            case 1:
                C0661b c0661b2 = (C0661b) d10.e(0);
                int iD2 = d10.d(0);
                interfaceC0671d.f();
                c0661b2.getClass();
                interfaceC0671d.d(iD2, b10.w(b10.c(c0661b2)));
                break;
            case 2:
                Object objE = d10.e(0);
                C0661b c0661b3 = (C0661b) d10.e(1);
                int iD3 = d10.d(0);
                if (objE instanceof v0) {
                    rVar.f10831b.add(((v0) objE).f10988a);
                }
                int iC2 = b10.c(c0661b3);
                int iG = b10.g(b10.E(iC2, iD3));
                Object[] objArr = b10.c;
                Object obj = objArr[iG];
                objArr[iG] = objE;
                if (obj instanceof v0) {
                    int iO2 = b10.o() - b10.E(iC2, iD3);
                    v0 v0Var = (v0) obj;
                    C0661b c0661b4 = v0Var.f10989b;
                    if (c0661b4 == null || !c0661b4.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = b10.c(c0661b4);
                        iO = b10.o() - b10.f(b10.p(b10.q(iC) + iC), b10.f10606b);
                    }
                    rVar.d(iO2, v0Var.f10988a, iC, iO);
                } else if (obj instanceof C0699r0) {
                    ((C0699r0) obj).d();
                }
                break;
            default:
                Object objE2 = d10.e(0);
                int iD4 = d10.d(0);
                if (objE2 instanceof v0) {
                    rVar.f10831b.add(((v0) objE2).f10988a);
                }
                int iG2 = b10.g(b10.E(b10.f10620s, iD4));
                Object[] objArr2 = b10.c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objE2;
                if (obj2 instanceof v0) {
                    rVar.d(b10.o() - b10.E(b10.f10620s, iD4), ((v0) obj2).f10988a, -1, -1);
                } else if (obj2 instanceof C0699r0) {
                    ((C0699r0) obj2).d();
                }
                break;
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String b(int i3) {
        switch (this.c) {
            case 0:
                return i3 == 0 ? "insertIndex" : super.b(i3);
            case 1:
                return i3 == 0 ? "insertIndex" : super.b(i3);
            case 2:
                return i3 == 0 ? "groupSlotIndex" : super.b(i3);
            default:
                return i3 == 0 ? "groupSlotIndex" : super.b(i3);
        }
    }

    @Override // androidx.compose.runtime.changelist.C
    public final String c(int i3) {
        switch (this.c) {
            case 0:
                if (i3 == 0) {
                    return "factory";
                }
                return i3 == 1 ? "groupAnchor" : super.c(i3);
            case 1:
                return i3 == 0 ? "groupAnchor" : super.c(i3);
            case 2:
                if (i3 == 0) {
                    return TmpConstant.PROPERTY_VALUE;
                }
                return i3 == 1 ? "anchor" : super.c(i3);
            default:
                return i3 == 0 ? TmpConstant.PROPERTY_VALUE : super.c(i3);
        }
    }
}
