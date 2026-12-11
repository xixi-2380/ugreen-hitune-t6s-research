package com.ugreen.iot.ui.dialog.demo;

import F9.C0204g;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.iot.R;
import com.ugreen.iot.base.i;
import com.ugreen.iot.ui.dialog.C1575a;
import com.ugreen.uikit.dialog.BaseDialogFragment;
import com.ugreen.uikit.dialog.C1703b;
import com.ugreen.uikit.dialog.C1709h;
import com.ugreen.uikit.dialog.C1718q;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.Y;
import com.ugreen.uikit.dialog.Z;
import com.ugreen.uikit.dialog.a0;
import com.ugreen.uikit.dialog.e0;
import com.ugreen.uikit.widget.UButton;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/dialog/demo/DialogPriorityDemoActivity;", "Lcom/ugreen/iot/base/i;", "LF9/g;", "<init>", "()V", "com/ugreen/iot/ui/dialog/demo/e", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogPriorityDemoActivity extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f28585o = 0;
    public final Object j = kotlin.d.c(LazyThreadSafetyMode.NONE, new S8.a(this, 12));
    public final o k = new o();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SimpleDateFormat f28586l = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x0 f28587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f28588n;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object B(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runAscendingPreemption$1
            if (r0 == 0) goto L16
            r0 = r9
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runAscendingPreemption$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runAscendingPreemption$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runAscendingPreemption$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runAscendingPreemption$1
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 2000(0x7d0, double:9.88E-321)
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            kotlin.f.b(r9)
            goto L78
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.f.b(r9)
            goto L67
        L3e:
            kotlin.f.b(r9)
            goto L56
        L42:
            kotlin.f.b(r9)
            java.lang.String r9 = "步骤 1/4：展示自动发现（100）"
            r8.L(r9)
            r8.Q()
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L56
            goto L77
        L56:
            java.lang.String r9 = "步骤 2/4：展示协议更新（200）"
            r8.L(r9)
            r8.O()
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L67
            goto L77
        L67:
            java.lang.String r9 = "步骤 3/4：展示版本更新（300）"
            r8.L(r9)
            r8.P()
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L78
        L77:
            return r1
        L78:
            java.lang.String r9 = "步骤 4/4：展示权限引导（400）"
            r8.L(r9)
            r8.R()
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.B(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelCurrent$1
            if (r0 == 0) goto L16
            r0 = r7
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelCurrent$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelCurrent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelCurrent$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelCurrent$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.f.b(r7)
            goto L62
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.f.b(r7)
            goto L4f
        L39:
            kotlin.f.b(r7)
            java.lang.String r7 = "展示版本更新（300）"
            r6.L(r7)
            r6.P()
            r0.label = r4
            r4 = 300(0x12c, double:1.48E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r4, r0)
            if (r7 != r1) goto L4f
            goto L61
        L4f:
            java.lang.String r7 = "加入等待中的协议更新（200）"
            r6.L(r7)
            r6.O()
            r0.label = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r2, r0)
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            java.lang.String r7 = "cancel 版本更新；应发送 Dismiss 并展示协议更新"
            r6.L(r7)
            java.lang.String r7 = "AppVersionUpdateDialog"
            r6.N(r7)
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.C(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object D(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPending$1
            if (r0 == 0) goto L16
            r0 = r7
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPending$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPending$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPending$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPending$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.f.b(r7)
            goto L62
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.f.b(r7)
            goto L4f
        L39:
            kotlin.f.b(r7)
            java.lang.String r7 = "展示版本更新（300）"
            r6.L(r7)
            r6.P()
            r0.label = r4
            r4 = 300(0x12c, double:1.48E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r4, r0)
            if (r7 != r1) goto L4f
            goto L61
        L4f:
            java.lang.String r7 = "加入等待中的协议更新（200）"
            r6.L(r7)
            r6.O()
            r0.label = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r2, r0)
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            java.lang.String r7 = "cancel 从未展示的协议更新；应静默移除"
            r6.L(r7)
            java.lang.String r7 = "AgreementUpdateDialog"
            r6.N(r7)
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.D(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object E(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPreempted$1
            if (r0 == 0) goto L16
            r0 = r8
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPreempted$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPreempted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPreempted$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runCancelPreempted$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2000(0x7d0, double:9.88E-321)
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L37
            if (r2 != r5) goto L2f
            kotlin.f.b(r8)
            goto L60
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.f.b(r8)
            goto L4f
        L3b:
            kotlin.f.b(r8)
            java.lang.String r8 = "展示自动发现（100）"
            r7.L(r8)
            r7.Q()
            r0.label = r6
            java.lang.Object r8 = kotlinx.coroutines.D.m(r3, r0)
            if (r8 != r1) goto L4f
            goto L5f
        L4f:
            java.lang.String r8 = "展示版本更新（300），自动发现被抢占回队"
            r7.L(r8)
            r7.P()
            r0.label = r5
            java.lang.Object r8 = kotlinx.coroutines.D.m(r3, r0)
            if (r8 != r1) goto L60
        L5f:
            return r1
        L60:
            java.lang.String r8 = "cancel 已经展示过的自动发现；应发送一次 Dismiss 且不再恢复"
            r7.L(r8)
            java.lang.String r8 = "HomeDeviceFoundDialog"
            r7.N(r8)
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.E(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object F(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runDescendingQueue$1
            if (r0 == 0) goto L16
            r0 = r9
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runDescendingQueue$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runDescendingQueue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runDescendingQueue$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runDescendingQueue$1
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 2000(0x7d0, double:9.88E-321)
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            kotlin.f.b(r9)
            goto L78
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.f.b(r9)
            goto L67
        L3e:
            kotlin.f.b(r9)
            goto L56
        L42:
            kotlin.f.b(r9)
            java.lang.String r9 = "步骤 1/4：展示权限引导（400）"
            r8.L(r9)
            r8.R()
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L56
            goto L77
        L56:
            java.lang.String r9 = "步骤 2/4：加入版本更新（300）"
            r8.L(r9)
            r8.P()
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L67
            goto L77
        L67:
            java.lang.String r9 = "步骤 3/4：加入协议更新（200）"
            r8.L(r9)
            r8.O()
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r0)
            if (r9 != r1) goto L78
        L77:
            return r1
        L78:
            java.lang.String r9 = "步骤 4/4：加入自动发现（100）"
            r8.L(r9)
            r8.Q()
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.F(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object G(DialogPriorityDemoActivity dialogPriorityDemoActivity, ContinuationImpl continuationImpl) {
        DialogPriorityDemoActivity$runDuplicateTag$1 dialogPriorityDemoActivity$runDuplicateTag$1;
        dialogPriorityDemoActivity.getClass();
        if (continuationImpl instanceof DialogPriorityDemoActivity$runDuplicateTag$1) {
            dialogPriorityDemoActivity$runDuplicateTag$1 = (DialogPriorityDemoActivity$runDuplicateTag$1) continuationImpl;
            int i3 = dialogPriorityDemoActivity$runDuplicateTag$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dialogPriorityDemoActivity$runDuplicateTag$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dialogPriorityDemoActivity$runDuplicateTag$1 = new DialogPriorityDemoActivity$runDuplicateTag$1(dialogPriorityDemoActivity, continuationImpl);
            }
        } else {
            dialogPriorityDemoActivity$runDuplicateTag$1 = new DialogPriorityDemoActivity$runDuplicateTag$1(dialogPriorityDemoActivity, continuationImpl);
        }
        Object obj = dialogPriorityDemoActivity$runDuplicateTag$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dialogPriorityDemoActivity$runDuplicateTag$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dialogPriorityDemoActivity.L("第一次请求协议更新");
            dialogPriorityDemoActivity.O();
            dialogPriorityDemoActivity$runDuplicateTag$1.label = 1;
            if (D.m(2000L, dialogPriorityDemoActivity$runDuplicateTag$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        dialogPriorityDemoActivity.L("第二次请求相同 Tag 的协议更新；界面应只保留一个实例");
        dialogPriorityDemoActivity.O();
        return m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object H(DialogPriorityDemoActivity dialogPriorityDemoActivity, ContinuationImpl continuationImpl) {
        DialogPriorityDemoActivity$runHighPriorityPreemption$1 dialogPriorityDemoActivity$runHighPriorityPreemption$1;
        dialogPriorityDemoActivity.getClass();
        if (continuationImpl instanceof DialogPriorityDemoActivity$runHighPriorityPreemption$1) {
            dialogPriorityDemoActivity$runHighPriorityPreemption$1 = (DialogPriorityDemoActivity$runHighPriorityPreemption$1) continuationImpl;
            int i3 = dialogPriorityDemoActivity$runHighPriorityPreemption$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dialogPriorityDemoActivity$runHighPriorityPreemption$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dialogPriorityDemoActivity$runHighPriorityPreemption$1 = new DialogPriorityDemoActivity$runHighPriorityPreemption$1(dialogPriorityDemoActivity, continuationImpl);
            }
        } else {
            dialogPriorityDemoActivity$runHighPriorityPreemption$1 = new DialogPriorityDemoActivity$runHighPriorityPreemption$1(dialogPriorityDemoActivity, continuationImpl);
        }
        Object obj = dialogPriorityDemoActivity$runHighPriorityPreemption$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dialogPriorityDemoActivity$runHighPriorityPreemption$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dialogPriorityDemoActivity.L("步骤 1：展示自动发现（100）");
            dialogPriorityDemoActivity.Q();
            dialogPriorityDemoActivity$runHighPriorityPreemption$1.label = 1;
            if (D.m(2000L, dialogPriorityDemoActivity$runHighPriorityPreemption$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        dialogPriorityDemoActivity.L("步骤 2：展示协议更新（200），应抢占自动发现");
        dialogPriorityDemoActivity.O();
        return m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (kotlinx.coroutines.D.m(2000, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object I(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runLifecycleCleanup$1
            if (r0 == 0) goto L16
            r0 = r7
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runLifecycleCleanup$1 r0 = (com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runLifecycleCleanup$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runLifecycleCleanup$1 r0 = new com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity$runLifecycleCleanup$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.f.b(r7)
            goto L5d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.f.b(r7)
            goto L4f
        L39:
            kotlin.f.b(r7)
            java.lang.String r7 = "展示版本更新并加入等待中的协议更新"
            r6.L(r7)
            r6.P()
            r0.label = r4
            r4 = 300(0x12c, double:1.48E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r4, r0)
            if (r7 != r1) goto L4f
            goto L5c
        L4f:
            r6.O()
            r0.label = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r7 = kotlinx.coroutines.D.m(r2, r0)
            if (r7 != r1) goto L5d
        L5c:
            return r1
        L5d:
            java.lang.String r7 = "退出 Demo 页面；重新进入时不应恢复旧弹窗"
            r6.L(r7)
            r6.finish()
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity.I(com.ugreen.iot.ui.dialog.demo.DialogPriorityDemoActivity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object J(DialogPriorityDemoActivity dialogPriorityDemoActivity, ContinuationImpl continuationImpl) {
        DialogPriorityDemoActivity$runLowPriorityWaiting$1 dialogPriorityDemoActivity$runLowPriorityWaiting$1;
        dialogPriorityDemoActivity.getClass();
        if (continuationImpl instanceof DialogPriorityDemoActivity$runLowPriorityWaiting$1) {
            dialogPriorityDemoActivity$runLowPriorityWaiting$1 = (DialogPriorityDemoActivity$runLowPriorityWaiting$1) continuationImpl;
            int i3 = dialogPriorityDemoActivity$runLowPriorityWaiting$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dialogPriorityDemoActivity$runLowPriorityWaiting$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dialogPriorityDemoActivity$runLowPriorityWaiting$1 = new DialogPriorityDemoActivity$runLowPriorityWaiting$1(dialogPriorityDemoActivity, continuationImpl);
            }
        } else {
            dialogPriorityDemoActivity$runLowPriorityWaiting$1 = new DialogPriorityDemoActivity$runLowPriorityWaiting$1(dialogPriorityDemoActivity, continuationImpl);
        }
        Object obj = dialogPriorityDemoActivity$runLowPriorityWaiting$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dialogPriorityDemoActivity$runLowPriorityWaiting$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dialogPriorityDemoActivity.L("步骤 1：展示版本更新（300）");
            dialogPriorityDemoActivity.P();
            dialogPriorityDemoActivity$runLowPriorityWaiting$1.label = 1;
            if (D.m(2000L, dialogPriorityDemoActivity$runLowPriorityWaiting$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        dialogPriorityDemoActivity.L("步骤 2：加入协议更新（200），应等待版本更新 Dismiss");
        dialogPriorityDemoActivity.O();
        return m.f33901a;
    }

    @Override // com.ugreen.iot.base.i
    public final void A(Bundle bundle) {
        ((C0204g) x()).c.a(3, 0, 1);
        ((C0204g) x()).f1912b.a(1, 1, 2);
        final int i3 = 0;
        ((C0204g) x()).c.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.demo.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DialogPriorityDemoActivity f28594b;

            {
                this.f28594b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        DialogPriorityDemoActivity dialogPriorityDemoActivity = this.f28594b;
                        dialogPriorityDemoActivity.f28588n++;
                        x0 x0Var = dialogPriorityDemoActivity.f28587m;
                        if (x0Var != null) {
                            x0Var.a(null);
                        }
                        dialogPriorityDemoActivity.f28587m = null;
                        dialogPriorityDemoActivity.M();
                        ((C0204g) dialogPriorityDemoActivity.x()).f1917h.setText("等待选择测试场景");
                        dialogPriorityDemoActivity.L("已停止当前场景并取消队列中的 Demo 弹窗");
                        break;
                    default:
                        DialogPriorityDemoActivity dialogPriorityDemoActivity2 = this.f28594b;
                        dialogPriorityDemoActivity2.k.clear();
                        ((C0204g) dialogPriorityDemoActivity2.x()).f1914e.setText(s.I0(dialogPriorityDemoActivity2.k, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, null, 62));
                        break;
                }
            }
        });
        final int i10 = 1;
        ((C0204g) x()).f1912b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.demo.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DialogPriorityDemoActivity f28594b;

            {
                this.f28594b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        DialogPriorityDemoActivity dialogPriorityDemoActivity = this.f28594b;
                        dialogPriorityDemoActivity.f28588n++;
                        x0 x0Var = dialogPriorityDemoActivity.f28587m;
                        if (x0Var != null) {
                            x0Var.a(null);
                        }
                        dialogPriorityDemoActivity.f28587m = null;
                        dialogPriorityDemoActivity.M();
                        ((C0204g) dialogPriorityDemoActivity.x()).f1917h.setText("等待选择测试场景");
                        dialogPriorityDemoActivity.L("已停止当前场景并取消队列中的 Demo 弹窗");
                        break;
                    default:
                        DialogPriorityDemoActivity dialogPriorityDemoActivity2 = this.f28594b;
                        dialogPriorityDemoActivity2.k.clear();
                        ((C0204g) dialogPriorityDemoActivity2.x()).f1914e.setText(s.I0(dialogPriorityDemoActivity2.k, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, null, 62));
                        break;
                }
            }
        });
        List<e> listB0 = t.b0(new e("单独显示：权限引导（400）", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$1(null)), new e("单独显示：版本更新（300）", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$2(null)), new e("单独显示：协议更新（200）", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$3(null)), new e("单独显示：自动发现（100）", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$4(null)), new e("高优先级抢占：自动发现 → 协议更新", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$5(null)), new e("低优先级等待：版本更新 → 协议更新", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$6(null)), new e("连续升序抢占：100 → 200 → 300 → 400", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$7(null)), new e("连续降序入队：400 → 300 → 200 → 100", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$8(null)), new e("取消当前：版本更新 + 等待中的协议更新", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$9(null)), new e("取消未展示：版本更新 + 等待中的协议更新", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$10(null)), new e("取消已抢占：自动发现 → 版本更新", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$11(null)), new e("同 Tag 重复请求：协议更新 × 2", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$12(null)), new e("生命周期清理：排队后 2 秒退出页面", new DialogPriorityDemoActivity$setupScenarioButtons$scenarios$13(null)));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_12);
        for (final e eVar : listB0) {
            UButton uButton = new UButton(this, null, 6);
            uButton.setText(eVar.f28597a);
            uButton.a(0, 0, 1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = dimensionPixelSize;
            uButton.setLayoutParams(layoutParams);
            uButton.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.iot.ui.dialog.demo.d
                /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i11 = DialogPriorityDemoActivity.f28585o;
                    e eVar2 = eVar;
                    String str = eVar2.f28597a;
                    ?? r5 = eVar2.f28598b;
                    DialogPriorityDemoActivity dialogPriorityDemoActivity = this.f28595a;
                    dialogPriorityDemoActivity.f28588n++;
                    x0 x0Var = dialogPriorityDemoActivity.f28587m;
                    if (x0Var != null) {
                        x0Var.a(null);
                    }
                    dialogPriorityDemoActivity.f28587m = null;
                    dialogPriorityDemoActivity.M();
                    dialogPriorityDemoActivity.k.clear();
                    ((C0204g) dialogPriorityDemoActivity.x()).f1917h.setText(str);
                    dialogPriorityDemoActivity.L("开始场景：".concat(str));
                    dialogPriorityDemoActivity.f28587m = D.A(A.h(dialogPriorityDemoActivity), null, null, new DialogPriorityDemoActivity$startScenario$1(r5, dialogPriorityDemoActivity, null), 3);
                }
            });
            ((C0204g) x()).f1913d.addView(uButton);
        }
        L("Demo 页面已启动，所有弹窗共享同一个 supportFragmentManager");
    }

    public final void K(int i3, String str, String str2) {
        if (i3 != this.f28588n) {
            return;
        }
        L(str + " -> " + str2);
    }

    public final void L(String str) {
        String str2 = this.f28586l.format(new Date());
        o oVar = this.k;
        if (oVar.size() >= 200) {
            oVar.removeFirst();
        }
        oVar.addLast(str2 + "  " + str);
        ((C0204g) x()).f1914e.setText(s.I0(this.k, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, null, 62));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.Lazy] */
    public final void M() {
        List<String> listB0 = t.b0("HomeDeviceFoundDialog", "AgreementUpdateDialog", "AppVersionUpdateDialog", "DialogPriorityDemoPermission");
        C1718q c1718q = (C1718q) this.j.getValue();
        for (String tag : listB0) {
            c1718q.getClass();
            h.g(tag, "tag");
            c1718q.d(new C1703b(3, c1718q, tag));
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    public final void N(String str) {
        L("manager.cancel(tag=" + str + ")");
        C1718q c1718q = (C1718q) this.j.getValue();
        c1718q.getClass();
        c1718q.d(new C1703b(3, c1718q, str));
    }

    public final void O() {
        int i3 = this.f28588n;
        L("enqueue 协议更新，priority=200");
        P pA = e0.a("协议更新", 0, true, 0, 0, "用户协议和隐私政策已更新，请确认后继续使用。", 0, "同意并继续", 0, "取消", 200, 4060602);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, "AgreementUpdateDialog", this, new a(this, i3, 2), 8);
    }

    public final void P() {
        int i3 = this.f28588n;
        L("enqueue 版本更新，priority=300");
        C1575a c1575aC = com.bumptech.glide.e.C("应用更新", "发现新版本 9.9.9\n1. 优化弹窗优先级调度\n2. 修复已知问题", "更新", "取消", true, true);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        D.A(A.h(this), null, null, new DialogPriorityDemoActivity$showAppUpgrade$1(BaseDialogFragment.w(c1575aC, supportFragmentManager, "AppVersionUpdateDialog", A.h(this)), this, i3, null), 3);
    }

    public final void Q() {
        int i3 = this.f28588n;
        L("enqueue 自动发现，priority=100");
        Y yB = e0.b(1508, "发现 2 台设备", "连接设备", t.b0(new a0("00:00:00:00:00:01", "Demo Buds A", null, R.drawable.ic_add_device), new a0("00:00:00:00:00:02", "Demo Buds B", null, R.drawable.ic_add_device)), false);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        Z z10 = new Z();
        z10.f29718e = new a(this, i3, 1);
        z10.c = new b(this, i3, 3);
        z10.f29765d = new b(this, i3, 4);
        z10.f29763a = new C1709h(2, yB, z10.f29763a, z10);
        yB.f29714s = null;
        yB.G(supportFragmentManager, "HomeDeviceFoundDialog", this, z10);
    }

    public final void R() {
        int i3 = this.f28588n;
        L("enqueue 权限引导，priority=400");
        P pA = e0.a("开启手机蓝牙", 0, true, R.mipmap.img_ble_enable_guide, 0, "这是 App 内权限引导弹窗，不会拉起 Android 系统权限窗口。", 0, "我知道了", 0, null, 400, 4062634);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, "DialogPriorityDemoPermission", this, new a(this, i3, 0), 8);
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        this.f28588n++;
        x0 x0Var = this.f28587m;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f28587m = null;
        M();
        super.onDestroy();
    }

    @Override // com.ugreen.iot.base.i
    public final p015b1.a w() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_dialog_priority_demo, (ViewGroup) null, false);
        int i3 = R.id.btnClearLog;
        UButton uButton = (UButton) p095h3.d.t(R.id.btnClearLog, viewInflate);
        if (uButton != null) {
            i3 = R.id.btnStop;
            UButton uButton2 = (UButton) p095h3.d.t(R.id.btnStop, viewInflate);
            if (uButton2 != null) {
                i3 = R.id.llScenarios;
                LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.llScenarios, viewInflate);
                if (linearLayout != null) {
                    NestedScrollView nestedScrollView = (NestedScrollView) viewInflate;
                    i3 = R.id.tvEventLog;
                    TextView textView = (TextView) p095h3.d.t(R.id.tvEventLog, viewInflate);
                    if (textView != null) {
                        i3 = R.id.tvHint;
                        TextView textView2 = (TextView) p095h3.d.t(R.id.tvHint, viewInflate);
                        if (textView2 != null) {
                            i3 = R.id.tvPriority;
                            TextView textView3 = (TextView) p095h3.d.t(R.id.tvPriority, viewInflate);
                            if (textView3 != null) {
                                i3 = R.id.tvScenarioStatus;
                                TextView textView4 = (TextView) p095h3.d.t(R.id.tvScenarioStatus, viewInflate);
                                if (textView4 != null) {
                                    i3 = R.id.tvTitle;
                                    TextView textView5 = (TextView) p095h3.d.t(R.id.tvTitle, viewInflate);
                                    if (textView5 != null) {
                                        return new C0204g(nestedScrollView, uButton, uButton2, linearLayout, textView, textView2, textView3, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.i
    public final void z() {
    }
}
