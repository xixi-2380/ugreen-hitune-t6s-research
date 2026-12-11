package com.ugreen.iot.ui.permission;

import android.os.Build;
import com.ugreen.commonui.utils.i;
import com.ugreen.commonui.utils.j;
import com.ugreen.commonui.utils.k;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.permission.BlePermissionController$requestPermission$1", f = "BlePermissionController.kt", l = {171}, m = "invokeSuspend")
final class BlePermissionController$requestPermission$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlePermissionController$requestPermission$1(f fVar, Continuation<? super BlePermissionController$requestPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new BlePermissionController$requestPermission$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        BlePermissionController$requestPermission$1 blePermissionController$requestPermission$1;
        CancellationException cancellationException;
        BlePermissionState blePermissionState;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        boolean z10 = false;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                try {
                    k kVar = k.f27757a;
                    com.ugreen.iot.base.k kVar2 = this.this$0.f28826a;
                    com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.a.f27743f, com.ugreen.commonui.utils.c.f27745f};
                    this.label = 1;
                    blePermissionController$requestPermission$1 = this;
                    try {
                        obj = kVar.a(kVar2, (com.ugreen.commonui.utils.g[]) Arrays.copyOf(gVarArr, 2), true, false, blePermissionController$requestPermission$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (CancellationException e10) {
                        e = e10;
                        cancellationException = e;
                        f fVar = blePermissionController$requestPermission$1.this$0;
                        fVar.f28835m = false;
                        fVar.i();
                        throw cancellationException;
                    } catch (IllegalStateException unused) {
                        f fVar2 = blePermissionController$requestPermission$1.this$0;
                        fVar2.f28835m = false;
                        fVar2.i();
                        return mVar;
                    }
                } catch (CancellationException e11) {
                    e = e11;
                    blePermissionController$requestPermission$1 = this;
                    cancellationException = e;
                    f fVar3 = blePermissionController$requestPermission$1.this$0;
                    fVar3.f28835m = false;
                    fVar3.i();
                    throw cancellationException;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    kotlin.f.b(obj);
                    blePermissionController$requestPermission$1 = this;
                } catch (CancellationException e12) {
                    cancellationException = e12;
                    blePermissionController$requestPermission$1 = this;
                    f fVar4 = blePermissionController$requestPermission$1.this$0;
                    fVar4.f28835m = false;
                    fVar4.i();
                    throw cancellationException;
                }
            }
            j jVar = (j) obj;
            blePermissionController$requestPermission$1.this$0.f28835m = false;
            jVar.getClass();
            if (!(jVar instanceof i)) {
                f fVar5 = blePermissionController$requestPermission$1.this$0;
                fVar5.getClass();
                List listA = jVar.a();
                if (listA != null && listA.isEmpty()) {
                    blePermissionState = BlePermissionState.DENIED;
                    break;
                }
                Iterator it = listA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        blePermissionState = BlePermissionState.DENIED;
                        break;
                    }
                    if (!p055e0.b.o(fVar5.f28826a, (String) it.next())) {
                        blePermissionState = BlePermissionState.PERMANENTLY_DENIED;
                        break;
                    }
                }
            } else {
                blePermissionState = BlePermissionState.GRANTED;
            }
            f fVar6 = blePermissionController$requestPermission$1.this$0;
            g gVar = fVar6.f28833i;
            boolean zE = f.e();
            f fVar7 = blePermissionController$requestPermission$1.this$0;
            if (Build.VERSION.SDK_INT < 31) {
                if (((com.ugreen.common.utils.m) fVar7.f28828d.getValue()).a()) {
                }
                fVar6.b(g.a(gVar, blePermissionState, zE, z10, 1));
                return mVar;
            }
            fVar7.getClass();
            z10 = true;
            fVar6.b(g.a(gVar, blePermissionState, zE, z10, 1));
            return mVar;
        } catch (IllegalStateException unused2) {
            blePermissionController$requestPermission$1 = this;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((BlePermissionController$requestPermission$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
