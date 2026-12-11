package io.mimi.sdk.profile;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$State;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.MimiUser;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.S0;
import kotlinx.coroutines.x0;
import p107i.C1754g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o {
    public static final G0 a(InterfaceC2082i interfaceC2082i, D0.a aVar, Object obj, Qa.b bVar) {
        return AbstractC2086k.r(new C2114y0(interfaceC2082i, new UtilsKt$asUiStateFlow$1(bVar, null)), aVar, new S0(5000L), obj);
    }

    public static final void b(int i3, Context context) {
        C1754g c1754g = new C1754g(context, R.style.Dialog_Mimi);
        c1754g.b(R.string.mimi_generic_error_connection);
        c1754g.a(i3);
        c1754g.setPositiveButton(R.string.mimi_generic_ok, null).c();
    }

    public static final boolean c(MimiUser mimiUser) {
        kotlin.jvm.internal.h.g(mimiUser, "<this>");
        return !mimiUser.getAnonymous() && kotlin.jvm.internal.h.b(mimiUser.getVerified(), Boolean.TRUE);
    }

    public static final x0 d(C c, Lifecycle$State lifecycleState, Function1 function1) {
        kotlin.jvm.internal.h.g(c, "<this>");
        kotlin.jvm.internal.h.g(lifecycleState, "lifecycleState");
        return D.A(A.h(c), null, null, new UtilsKt$launchOnLifecycle$2(c, lifecycleState, function1, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:30:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:3:0x0014->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, androidx.cardview.widget.CardView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [android.view.View] */
    public static final p060e5.h e(CardView parentView) {
        ViewGroup viewGroup;
        Object parent;
        kotlin.jvm.internal.h.g(parentView, "parentView");
        int[] iArr = p060e5.h.f30239B;
        CharSequence text = parentView.getResources().getText(R.string.mimi_sound_personalization_failed);
        ViewGroup viewGroup2 = null;
        while (true) {
            if (parentView instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) parentView;
                break;
            }
            if (parentView instanceof FrameLayout) {
                if (parentView.getId() == 16908290) {
                    viewGroup = (ViewGroup) parentView;
                    break;
                }
                viewGroup2 = (ViewGroup) parentView;
                parent = parentView.getParent();
                if (parent instanceof View) {
                    parentView = (View) parent;
                } else {
                    parentView = 0;
                }
                if (parentView == 0) {
                    viewGroup = viewGroup2;
                    break;
                }
            } else {
                parent = parentView.getParent();
                if (parent instanceof View) {
                    parentView = (View) parent;
                } else {
                    parentView = 0;
                }
                if (parentView == 0) {
                    viewGroup = viewGroup2;
                    break;
                }
            }
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p060e5.h.f30239B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
        p060e5.h hVar = new p060e5.h(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
        p060e5.e eVar = hVar.f30229i;
        ((SnackbarContentLayout) eVar.getChildAt(0)).getMessageView().setText(text);
        hVar.k = -1;
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.a(eVar, new UtilsKt$personalizationErrorSnack$1$1(hVar));
        Context context2 = hVar.f30228h;
        eVar.setBackgroundColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, context2));
        TextView[] textViewArr = {(TextView) eVar.findViewById(R.id.snackbar_text), (Button) eVar.findViewById(R.id.snackbar_action)};
        for (int i3 = 0; i3 < 2; i3++) {
            TextView it = textViewArr[i3];
            kotlin.jvm.internal.h.f(it, "it");
            io.mimi.sdk.ux.util.e.d(it, R.attr.mimiTextAppearanceCompactAction);
            it.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiElevatedBackgroundColor, context2));
            it.setTextSize(14);
        }
        return hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if (r6.invoke(r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(Sa.f r5, kotlin.jvm.functions.Function1 r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof io.mimi.sdk.profile.UtilsKt$runAuthenticated$1
            if (r0 == 0) goto L13
            r0 = r7
            io.mimi.sdk.profile.UtilsKt$runAuthenticated$1 r0 = (io.mimi.sdk.profile.UtilsKt$runAuthenticated$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.profile.UtilsKt$runAuthenticated$1 r0 = new io.mimi.sdk.profile.UtilsKt$runAuthenticated$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r7)
            goto L69
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            r6 = r5
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.f.b(r7)
            goto L5d
        L3b:
            kotlin.f.b(r7)
            io.mimi.sdk.core.internal.user.a r5 = (io.mimi.sdk.core.internal.user.a) r5
            io.mimi.sdk.common.observable.c r7 = r5.f31629h
            kotlinx.coroutines.flow.U0 r7 = r7.f31322a
            java.lang.Object r7 = r7.getValue()
            Oa.a r7 = (Oa.a) r7
            java.lang.Object r7 = r7.f3916a
            if (r7 != 0) goto L5d
            io.mimi.sdk.core.model.MimiAuthRoute$Anonymously r7 = io.mimi.sdk.core.model.MimiAuthRoute.Anonymously.INSTANCE
            r0.L$0 = r6
            r0.label = r4
            io.mimi.sdk.core.internal.usecase.k r5 = r5.f31626e
            java.lang.Object r5 = r5.a(r7, r0)
            if (r5 != r1) goto L5d
            goto L68
        L5d:
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r6.invoke(r0)
            if (r5 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.o.f(Sa.f, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
