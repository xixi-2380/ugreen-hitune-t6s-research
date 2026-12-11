package androidx.compose.runtime.changelist;

import androidx.compose.runtime.B0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0671d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Arrays;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10692b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10693d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10697h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C[] f10691a = new C[16];
    public int[] c = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f10694e = new Object[16];

    public static final int b(E e10, int i3) {
        e10.getClass();
        if (i3 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i3);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011f A[LOOP:0: B:5:0x0015->B:44:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0122 A[EDGE_INSN: B:47:0x0122->B:45:0x0122 BREAK  A[LOOP:0: B:5:0x0015->B:44:0x011f], SYNTHETIC] */
    @Override // androidx.compose.runtime.changelist.F
    public final String a(String str) {
        int i3;
        int i10;
        char c;
        String string;
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        if (g()) {
            int i11 = 1;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                sb2.append(str);
                int i15 = i11 + 1;
                sb2.append(i11);
                sb2.append(". ");
                C c10 = this.f10691a[i12];
                kotlin.jvm.internal.h.d(c10);
                int i16 = c10.f10687b;
                int i17 = c10.f10686a;
                if (i17 == 0 && i16 == 0) {
                    String strW = kotlin.jvm.internal.k.f33897a.b(c10.getClass()).w();
                    string = strW != null ? strW : "";
                    i3 = i13;
                    i10 = i14;
                    c = '\n';
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    String strW2 = kotlin.jvm.internal.k.f33897a.b(c10.getClass()).w();
                    sb3.append(strW2 != null ? strW2 : "");
                    sb3.append('(');
                    String str2 = str + "    ";
                    int i18 = 0;
                    boolean z11 = true;
                    while (true) {
                        i3 = i13;
                        if (i18 >= i17) {
                            break;
                        }
                        int i19 = i14;
                        String strB = c10.b(i18);
                        if (z11) {
                            z11 = false;
                        } else {
                            sb3.append(", ");
                        }
                        sb3.append('\n');
                        sb3.append(str2);
                        sb3.append(strB);
                        sb3.append(" = ");
                        sb3.append(this.c[i3 + i18]);
                        i18++;
                        i13 = i3;
                        i14 = i19;
                    }
                    i10 = i14;
                    for (int i20 = 0; i20 < i16; i20++) {
                        String strC = c10.c(i20);
                        if (z11) {
                            z11 = false;
                        } else {
                            sb3.append(", ");
                        }
                        sb3.append('\n');
                        sb3.append(str2);
                        sb3.append(strC);
                        sb3.append(" = ");
                        sb3.append(e(this.f10694e[i10 + i20], str2));
                    }
                    c = '\n';
                    sb3.append('\n');
                    sb3.append(str);
                    sb3.append(")");
                    string = sb3.toString();
                    kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                }
                sb2.append(string);
                sb2.append(c);
                if (i12 >= this.f10692b) {
                    i13 = i3;
                    i14 = i10;
                } else {
                    C c11 = this.f10691a[i12];
                    kotlin.jvm.internal.h.d(c11);
                    i13 = i3 + c11.f10686a;
                    i14 = i10 + c11.f10687b;
                    i12++;
                    z10 = i12 < this.f10692b;
                    if (!z10) {
                        break;
                    }
                    i11 = i15;
                }
                if (!z10) {
                    break;
                    break;
                }
                i11 = i15;
            }
        }
        String string2 = sb2.toString();
        kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final void c() {
        this.f10692b = 0;
        this.f10693d = 0;
        kotlin.collections.p.p0(0, this.f10695f, null, this.f10694e);
        this.f10695f = 0;
    }

    public final void d(InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar) {
        int i3;
        if (g()) {
            D d10 = new D();
            d10.f10690d = this;
            E e10 = (E) d10.f10690d;
            do {
                C c = e10.f10691a[d10.f10688a];
                kotlin.jvm.internal.h.d(c);
                c.a(d10, interfaceC0671d, b10, rVar);
                int i10 = d10.f10688a;
                if (i10 >= e10.f10692b) {
                    break;
                }
                C c10 = e10.f10691a[i10];
                kotlin.jvm.internal.h.d(c10);
                d10.f10689b += c10.f10686a;
                d10.c += c10.f10687b;
                i3 = d10.f10688a + 1;
                d10.f10688a = i3;
            } while (i3 < e10.f10692b);
        }
        c();
    }

    public final String e(Object obj, String str) {
        if (obj == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        if (obj instanceof Object[]) {
            return k(kotlin.collections.p.Z((Object[]) obj), str);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            return k(iArr.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.r(iArr, 2), str);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            return k(jArr.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.r(jArr, 3), str);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            return k(fArr.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.r(fArr, 4), str);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            return k(dArr.length == 0 ? EmptyList.INSTANCE : new kotlin.collections.r(dArr, 5), str);
        }
        if (obj instanceof Iterable) {
            return k((Iterable) obj, str);
        }
        return obj instanceof F ? ((F) obj).a(str) : obj.toString();
    }

    public final boolean f() {
        return this.f10692b == 0;
    }

    public final boolean g() {
        return this.f10692b != 0;
    }

    public final C h() {
        C c = this.f10691a[this.f10692b - 1];
        kotlin.jvm.internal.h.d(c);
        return c;
    }

    public final void i(C c) {
        int i3 = c.f10686a;
        int i10 = c.f10687b;
        if (i3 == 0 && i10 == 0) {
            j(c);
            return;
        }
        C0663c.T("Cannot push " + c + " without arguments because it expects " + i3 + " ints and " + i10 + " objects.");
        throw null;
    }

    public final void j(C c) {
        this.f10696g = 0;
        this.f10697h = 0;
        int i3 = this.f10692b;
        C[] cArr = this.f10691a;
        if (i3 == cArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(cArr, i3 + (i3 > 1024 ? 1024 : i3));
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f10691a = (C[]) objArrCopyOf;
        }
        int i10 = this.f10693d;
        int i11 = c.f10686a;
        int i12 = c.f10687b;
        int i13 = i10 + i11;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i13 > length) {
            int i14 = length + (length > 1024 ? 1024 : length);
            if (i14 >= i13) {
                i13 = i14;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.c = iArrCopyOf;
        }
        int i15 = this.f10695f + i12;
        Object[] objArr = this.f10694e;
        int length2 = objArr.length;
        if (i15 > length2) {
            int i16 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i16 >= i15) {
                i15 = i16;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i15);
            kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
            this.f10694e = objArrCopyOf2;
        }
        C[] cArr2 = this.f10691a;
        int i17 = this.f10692b;
        this.f10692b = i17 + 1;
        cArr2[i17] = c;
        this.f10693d += c.f10686a;
        this.f10695f += i12;
    }

    public final String k(Iterable iterable, final String str) {
        return kotlin.collections.s.I0(iterable, ", ", "[", "]", new Function1() { // from class: androidx.compose.runtime.changelist.Operations$toCollectionString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Object obj) {
                return this.this$0.e(obj, str);
            }
        }, 24);
    }
}
