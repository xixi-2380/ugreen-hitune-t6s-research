package androidx.compose.foundation.text2.input.internal;

import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.InterfaceC0840x0;
import androidx.compose.ui.platform.O;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;

/* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0529c {
    public static final boolean a(int i3, KeyEvent keyEvent) {
        return ((int) (p095h3.d.j(keyEvent.getKeyCode()) >> 32)) == i3;
    }

    public static final long b(long j, F.d dVar) {
        float fD = F.c.d(j);
        float fD2 = dVar.f1555a;
        if (fD >= fD2) {
            float fD3 = F.c.d(j);
            fD2 = dVar.c;
            if (fD3 <= fD2) {
                fD2 = F.c.d(j);
            }
        }
        float fE = F.c.e(j);
        float fE2 = dVar.f1556b;
        if (fE >= fE2) {
            float fE3 = F.c.e(j);
            fE2 = dVar.f1557d;
            if (fE3 <= fE2) {
                fE2 = F.c.e(j);
            }
        }
        return p000a.a.b(fD2, fE2);
    }

    public static final void c(h hVar, String str, int i3) {
        int i10 = hVar.f9596e;
        if (i10 != -1) {
            hVar.f(i10, hVar.f9597f, str);
        } else {
            hVar.f(hVar.c, hVar.f9595d, str);
        }
        int i11 = hVar.c;
        int i12 = hVar.f9595d;
        int i13 = i11 == i12 ? i12 : -1;
        int iP = p000a.a.p(i3 > 0 ? (i13 + i3) - 1 : (i13 + i3) - str.length(), 0, hVar.f9593a.length());
        hVar.h(iP, iP);
    }

    public static final long d(A a2, long j) {
        F.c cVar;
        InterfaceC0759p interfaceC0759pD = a2.d();
        if (interfaceC0759pD != null) {
            InterfaceC0759p interfaceC0759p = (InterfaceC0759p) a2.f9554f.getValue();
            if (interfaceC0759p != null) {
                cVar = new F.c((interfaceC0759pD.j() && interfaceC0759p.j()) ? interfaceC0759pD.e(interfaceC0759p, j) : j);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                return cVar.f1553a;
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons e(InterfaceC0840x0 interfaceC0840x0, C c, androidx.compose.ui.text.input.l lVar, Function1 function1, ContinuationImpl continuationImpl) {
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 androidTextInputSession_androidKt$platformSpecificTextInputSession$1;
        if (continuationImpl instanceof AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1) {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = (AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1) continuationImpl;
            int i3 = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1(continuationImpl);
            }
        } else {
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1(continuationImpl);
        }
        Object obj = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = androidTextInputSession_androidKt$platformSpecificTextInputSession$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 androidTextInputSession_androidKt$platformSpecificTextInputSession$2 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(interfaceC0840x0, c, (e) g.f9592a.invoke(((O) interfaceC0840x0).f11857a), lVar, function1, null);
            androidTextInputSession_androidKt$platformSpecificTextInputSession$1.label = 1;
            if (D.l(androidTextInputSession_androidKt$platformSpecificTextInputSession$2, androidTextInputSession_androidKt$platformSpecificTextInputSession$1) == coroutineSingletons) {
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

    public static final androidx.compose.ui.p f(androidx.compose.ui.p pVar, androidx.compose.foundation.text2.input.o oVar, androidx.compose.ui.text.input.w wVar, Function1 function1) {
        return pVar.f0(new StateSyncingModifier(oVar, wVar, function1));
    }

    public static final void g(CharSequence charSequence, char[] cArr, int i3, int i10, int i11) {
        if (charSequence instanceof androidx.compose.foundation.text2.input.i) {
            g(((androidx.compose.foundation.text2.input.j) ((androidx.compose.foundation.text2.input.i) charSequence)).f9708a, cArr, i3, i10, i11);
        } else {
            TextUtils.getChars(charSequence, i10, i11, cArr, i3);
        }
    }

    public static final long h(long j, long j2) {
        int iD;
        int iF = androidx.compose.ui.text.A.f(j);
        int iE = androidx.compose.ui.text.A.e(j);
        if (androidx.compose.ui.text.A.f(j2) >= androidx.compose.ui.text.A.e(j) || androidx.compose.ui.text.A.f(j) >= androidx.compose.ui.text.A.e(j2)) {
            if (iE > androidx.compose.ui.text.A.f(j2)) {
                iF -= androidx.compose.ui.text.A.d(j2);
                iD = androidx.compose.ui.text.A.d(j2);
                iE -= iD;
            }
        } else if (androidx.compose.ui.text.A.a(j2, j)) {
            iF = androidx.compose.ui.text.A.f(j2);
            iE = iF;
        } else {
            if (androidx.compose.ui.text.A.a(j, j2)) {
                iD = androidx.compose.ui.text.A.d(j2);
            } else {
                int iF2 = androidx.compose.ui.text.A.f(j2);
                if (iF >= androidx.compose.ui.text.A.e(j2) || iF2 > iF) {
                    iE = androidx.compose.ui.text.A.f(j2);
                } else {
                    iF = androidx.compose.ui.text.A.f(j2);
                    iD = androidx.compose.ui.text.A.d(j2);
                }
            }
            iE -= iD;
        }
        return androidx.compose.ui.text.x.b(iF, iE);
    }

    public static final androidx.compose.foundation.text.w i(androidx.compose.foundation.text.w wVar, androidx.compose.foundation.text.w wVar2) {
        if (wVar2 == null) {
            return wVar;
        }
        int i3 = wVar.f9501a;
        if (i3 == 0) {
            i3 = wVar2.f9501a;
        }
        boolean z10 = wVar.f9502b && wVar2.f9502b;
        int i10 = wVar.c;
        if (i10 == 1) {
            i10 = wVar2.c;
        }
        int i11 = wVar.f9503d;
        if (i11 == 1) {
            i11 = wVar2.f9503d;
        }
        return new androidx.compose.foundation.text.w(i3, i10, i11, 16, z10);
    }
}
