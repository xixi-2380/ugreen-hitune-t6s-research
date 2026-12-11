package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.D;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.o f9558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.e f9559b;
    public final androidx.compose.foundation.text2.input.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f9560d;

    public C(androidx.compose.foundation.text2.input.o oVar, androidx.compose.foundation.text2.input.e eVar, final androidx.compose.foundation.text2.input.a aVar) {
        this.f9558a = oVar;
        this.f9559b = eVar;
        this.c = aVar;
        this.f9560d = aVar != null ? C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$transformedText$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final B invoke() {
                long j;
                long jA;
                androidx.compose.ui.text.A a2;
                androidx.compose.foundation.text2.input.i iVarB = this.this$0.f9558a.b();
                androidx.compose.foundation.text2.input.a aVar2 = aVar;
                k kVar = new k();
                kVar.f9603a = new int[30];
                StringBuilder sb2 = new StringBuilder();
                int i3 = 0;
                boolean z10 = false;
                int i10 = 0;
                while (true) {
                    androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
                    if (i3 >= jVar.f9708a.length()) {
                        CharSequence string = sb2.toString();
                        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
                        if (!z10) {
                            string = iVarB;
                        }
                        if (string == iVarB) {
                            return null;
                        }
                        long j2 = jVar.f9709b;
                        int i11 = androidx.compose.ui.text.A.c;
                        long jA2 = kVar.a((int) (j2 >> 32), true);
                        if (androidx.compose.ui.text.A.c(j2)) {
                            j = j2;
                            jA = jA2;
                        } else {
                            j = j2;
                            jA = kVar.a((int) (j & 4294967295L), true);
                        }
                        int iMin = Math.min(androidx.compose.ui.text.A.f(jA2), androidx.compose.ui.text.A.f(jA));
                        int iMax = Math.max(androidx.compose.ui.text.A.e(jA2), androidx.compose.ui.text.A.e(jA));
                        long jB = androidx.compose.ui.text.A.g(j) ? androidx.compose.ui.text.x.b(iMax, iMin) : androidx.compose.ui.text.x.b(iMin, iMax);
                        androidx.compose.ui.text.A a10 = jVar.c;
                        if (a10 != null) {
                            long j3 = a10.f12168a;
                            long jA3 = kVar.a((int) (j3 >> 32), true);
                            long jA4 = androidx.compose.ui.text.A.c(j3) ? jA3 : kVar.a((int) (j3 & 4294967295L), true);
                            int iMin2 = Math.min(androidx.compose.ui.text.A.f(jA3), androidx.compose.ui.text.A.f(jA4));
                            int iMax2 = Math.max(androidx.compose.ui.text.A.e(jA3), androidx.compose.ui.text.A.e(jA4));
                            a2 = new androidx.compose.ui.text.A(androidx.compose.ui.text.A.g(j3) ? androidx.compose.ui.text.x.b(iMax2, iMin2) : androidx.compose.ui.text.x.b(iMin2, iMax2));
                        } else {
                            a2 = null;
                        }
                        return new B(new androidx.compose.foundation.text2.input.j(string, jB, a2), kVar);
                    }
                    int iCodePointAt = Character.codePointAt(iVarB, i3);
                    int iB = aVar2.b(i10, iCodePointAt);
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (iB != iCodePointAt) {
                        int iCharCount2 = Character.charCount(iB);
                        int length = sb2.length();
                        int length2 = sb2.length() + iCharCount;
                        if (iCharCount2 < 0) {
                            throw new IllegalArgumentException(p167n.B.b(iCharCount2, "Expected newLen to be ≥ 0, was ").toString());
                        }
                        int iMin3 = Math.min(length, length2);
                        int iMax3 = Math.max(iMin3, length2) - iMin3;
                        if (iMax3 >= 2 || iMax3 != iCharCount2) {
                            int i12 = kVar.f9604b + 1;
                            int[] iArr = kVar.f9603a;
                            if (i12 > iArr.length / 3) {
                                int[] iArrCopyOf = Arrays.copyOf(kVar.f9603a, Math.max(i12 * 2, (iArr.length / 3) * 2) * 3);
                                kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
                                kVar.f9603a = iArrCopyOf;
                            }
                            int[] iArr2 = kVar.f9603a;
                            int i13 = kVar.f9604b * 3;
                            iArr2[i13] = iMin3;
                            iArr2[i13 + 1] = iMax3;
                            iArr2[i13 + 2] = iCharCount2;
                            kVar.f9604b = i12;
                        }
                        z10 = true;
                    }
                    sb2.appendCodePoint(iB);
                    i3 += iCharCount;
                    i10++;
                }
            }
        }) : null;
    }

    public static void e(C c, CharSequence charSequence, TextFieldEditUndoBehavior textFieldEditUndoBehavior, int i3) {
        boolean z10 = (i3 & 2) == 0;
        if ((i3 & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        androidx.compose.foundation.text2.input.o oVar = c.f9558a;
        androidx.compose.foundation.text2.input.e eVar = c.f9559b;
        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
        oVar.f9713b.f9594b.t();
        h hVar = oVar.f9713b;
        if (z10) {
            hVar.b();
        }
        long jE = hVar.e();
        hVar.f(androidx.compose.ui.text.A.f(jE), androidx.compose.ui.text.A.e(jE), charSequence);
        int length = charSequence.length() + androidx.compose.ui.text.A.f(jE);
        hVar.h(length, length);
        h hVar2 = oVar.f9713b;
        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
            if (androidx.compose.ui.text.A.b(jVar.f9709b, hVar2.e()) && kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                return;
            }
        }
        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
    }

    public static void f(C c, long j) {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        androidx.compose.foundation.text2.input.o oVar = c.f9558a;
        androidx.compose.foundation.text2.input.e eVar = c.f9559b;
        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
        oVar.f9713b.f9594b.t();
        h hVar = oVar.f9713b;
        long jD = c.d(j);
        hVar.f(androidx.compose.ui.text.A.f(jD), androidx.compose.ui.text.A.e(jD), "");
        int iF = androidx.compose.ui.text.A.f(jD);
        hVar.h(iF, iF);
        h hVar2 = oVar.f9713b;
        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
            if (androidx.compose.ui.text.A.b(jVar.f9709b, hVar2.e()) && kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                return;
            }
        }
        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
    }

    public final void a() {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        androidx.compose.foundation.text2.input.o oVar = this.f9558a;
        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
        oVar.f9713b.f9594b.t();
        h hVar = oVar.f9713b;
        hVar.h(androidx.compose.ui.text.A.e(hVar.e()), androidx.compose.ui.text.A.e(hVar.e()));
        h hVar2 = oVar.f9713b;
        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0 && androidx.compose.ui.text.A.b(((androidx.compose.foundation.text2.input.j) iVarB).f9709b, hVar2.e()) && kotlin.jvm.internal.h.b(((androidx.compose.foundation.text2.input.j) iVarB).c, oVar.f9713b.d())) {
            return;
        }
        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, this.f9559b, true, textFieldEditUndoBehavior);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final CoroutineSingletons b(final C0528b c0528b, ContinuationImpl continuationImpl) {
        TransformedTextFieldState$collectImeNotifications$1 transformedTextFieldState$collectImeNotifications$1;
        if (continuationImpl instanceof TransformedTextFieldState$collectImeNotifications$1) {
            transformedTextFieldState$collectImeNotifications$1 = (TransformedTextFieldState$collectImeNotifications$1) continuationImpl;
            int i3 = transformedTextFieldState$collectImeNotifications$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                transformedTextFieldState$collectImeNotifications$1.label = i3 - Integer.MIN_VALUE;
            } else {
                transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuationImpl);
            }
        } else {
            transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuationImpl);
        }
        Object obj = transformedTextFieldState$collectImeNotifications$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = transformedTextFieldState$collectImeNotifications$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            transformedTextFieldState$collectImeNotifications$1.L$0 = this;
            transformedTextFieldState$collectImeNotifications$1.L$1 = c0528b;
            transformedTextFieldState$collectImeNotifications$1.label = 1;
            C2122k c2122k = new C2122k(1, J.c.J(transformedTextFieldState$collectImeNotifications$1));
            c2122k.r();
            this.f9558a.f9715e.b(c0528b);
            c2122k.t(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Throwable th) {
                    androidx.compose.foundation.text2.input.o oVar = this.this$0.f9558a;
                    oVar.f9715e.l(c0528b);
                }
            });
            if (c2122k.q() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final androidx.compose.foundation.text2.input.i c() {
        B b10;
        D d10 = this.f9560d;
        return (d10 == null || (b10 = (B) d10.getValue()) == null) ? this.f9558a.b() : b10.f9556a;
    }

    public final long d(long j) {
        B b10;
        D d10 = this.f9560d;
        if (d10 == null || (b10 = (B) d10.getValue()) == null) {
            return j;
        }
        k kVar = b10.f9557b;
        int i3 = androidx.compose.ui.text.A.c;
        long jA = kVar.a((int) (j >> 32), false);
        long jA2 = androidx.compose.ui.text.A.c(j) ? jA : kVar.a((int) (4294967295L & j), false);
        int iMin = Math.min(androidx.compose.ui.text.A.f(jA), androidx.compose.ui.text.A.f(jA2));
        int iMax = Math.max(androidx.compose.ui.text.A.e(jA), androidx.compose.ui.text.A.e(jA2));
        return androidx.compose.ui.text.A.g(j) ? androidx.compose.ui.text.x.b(iMax, iMin) : androidx.compose.ui.text.x.b(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c = (C) obj;
        if (kotlin.jvm.internal.h.b(this.f9558a, c.f9558a)) {
            return kotlin.jvm.internal.h.b(this.c, c.c);
        }
        return false;
    }

    public final void g(long j) {
        h(d(j));
    }

    public final void h(long j) {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        androidx.compose.foundation.text2.input.o oVar = this.f9558a;
        androidx.compose.foundation.text2.input.i iVarB = oVar.b();
        oVar.f9713b.f9594b.t();
        h hVar = oVar.f9713b;
        int i3 = androidx.compose.ui.text.A.c;
        hVar.h((int) (j >> 32), (int) (j & 4294967295L));
        h hVar2 = oVar.f9713b;
        if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0 && androidx.compose.ui.text.A.b(((androidx.compose.foundation.text2.input.j) iVarB).f9709b, hVar2.e()) && kotlin.jvm.internal.h.b(((androidx.compose.foundation.text2.input.j) iVarB).c, oVar.f9713b.d())) {
            return;
        }
        androidx.compose.foundation.text2.input.o.a(oVar, iVarB, this.f9559b, true, textFieldEditUndoBehavior);
    }

    public final int hashCode() {
        int iHashCode = this.f9558a.hashCode() * 31;
        androidx.compose.foundation.text2.input.a aVar = this.c;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.f9558a + ", codepointTransformation=" + this.c + ", transformedText=" + this.f9560d + ", text=\"" + ((Object) c()) + "\")";
    }
}
