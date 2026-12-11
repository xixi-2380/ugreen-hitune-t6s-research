package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.foundation.text2.input.internal.A;
import androidx.compose.foundation.text2.input.internal.AbstractC0529c;
import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.text.z;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[LOOP:1: B:22:0x005f->B:26:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.b r8, kotlin.coroutines.jvm.internal.BaseContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.text2.input.internal.selection.TapAndDoubleTapGestureKt$consumeUntilUp$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.b r8 = (androidx.compose.ui.input.pointer.b) r8
            kotlin.f.b(r9)
            goto L41
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.f.b(r9)
        L36:
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = androidx.compose.ui.input.pointer.b.h0(r8, r0)
            if (r9 != r1) goto L41
            return r1
        L41:
            androidx.compose.ui.input.pointer.h r9 = (androidx.compose.ui.input.pointer.h) r9
            java.util.List r2 = r9.f11403a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.o r7 = (androidx.compose.ui.input.pointer.o) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.f11403a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            androidx.compose.ui.input.pointer.o r4 = (androidx.compose.ui.input.pointer.o) r4
            boolean r4 = r4.f11413d
            if (r4 == 0) goto L6c
            goto L36
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.b.a(androidx.compose.ui.input.pointer.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final long b(C c, l lVar, A a2, long j) {
        long j2;
        long jN = lVar.n();
        if (p000a.a.Z(jN) || ((androidx.compose.foundation.text2.input.j) c.c()).f9708a.length() == 0) {
            return F.c.f1551d;
        }
        long j3 = ((androidx.compose.foundation.text2.input.j) c.c()).f9709b;
        Handle handleM = lVar.m();
        int i3 = handleM == null ? -1 : e.f9647a[handleM.ordinal()];
        if (i3 == -1) {
            return F.c.f1551d;
        }
        if (i3 == 1 || i3 == 2) {
            int i10 = androidx.compose.ui.text.A.c;
            j2 = j3 >> 32;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i11 = androidx.compose.ui.text.A.c;
            j2 = 4294967295L & j3;
        }
        int i12 = (int) j2;
        z zVarB = a2.b();
        if (zVarB == null) {
            return F.c.f1551d;
        }
        float fD = F.c.d(jN);
        int iG = zVarB.g(i12);
        float fI = zVarB.i(iG);
        float fJ = zVarB.j(iG);
        float fO = p000a.a.o(fD, Math.min(fI, fJ), Math.max(fI, fJ));
        if (Math.abs(fD - fO) > ((int) (j >> 32)) / 2) {
            return F.c.f1551d;
        }
        float fL = zVarB.l(iG);
        long jB = p000a.a.b(fO, ((zVarB.e(iG) - fL) / 2) + fL);
        InterfaceC0759p interfaceC0759pD = a2.d();
        F.c cVar = null;
        if (interfaceC0759pD != null) {
            if (!interfaceC0759pD.j()) {
                interfaceC0759pD = null;
            }
            if (interfaceC0759pD != null) {
                jB = AbstractC0529c.b(jB, AbstractC0508a.C(interfaceC0759pD));
            }
        }
        InterfaceC0759p interfaceC0759pD2 = a2.d();
        if (interfaceC0759pD2 == null) {
            return jB;
        }
        if (!interfaceC0759pD2.j()) {
            interfaceC0759pD2 = null;
        }
        if (interfaceC0759pD2 == null) {
            return jB;
        }
        InterfaceC0759p interfaceC0759p = (InterfaceC0759p) a2.f9553e.getValue();
        if (interfaceC0759p != null) {
            if (!interfaceC0759p.j()) {
                interfaceC0759p = null;
            }
            if (interfaceC0759p != null) {
                cVar = new F.c(interfaceC0759p.e(interfaceC0759pD2, jB));
            }
        }
        return cVar != null ? cVar.f1553a : jB;
    }
}
