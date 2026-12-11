package com.ugreen.iot.viewModel;

import androidx.compose.ui.platform.Z0;
import com.alibaba.fastjson.asm.Opcodes;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1", f = "ScanDevViewModel.kt", l = {Opcodes.RET, Opcodes.PUTFIELD}, m = "invokeSuspend")
final class ScanDevViewModel$startScanBle$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.fragment.app.M $activity;
    final /* synthetic */ String $localDevice;
    final /* synthetic */ String $localImage;
    final /* synthetic */ String $localSerialNo;
    final /* synthetic */ boolean $requestPermission;
    final /* synthetic */ boolean $showPermissionToSetting;
    int label;
    final /* synthetic */ x0 this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1$1", f = "ScanDevViewModel.kt", l = {192}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $localDevice;
        final /* synthetic */ String $localImage;
        final /* synthetic */ String $localSerialNo;
        int label;
        final /* synthetic */ x0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(x0 x0Var, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = x0Var;
            this.$localDevice = str;
            this.$localSerialNo = str2;
            this.$localImage = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$localDevice, this.$localSerialNo, this.$localImage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                x0 x0Var = this.this$0;
                kotlinx.coroutines.flow.G0 g3 = x0Var.f29280d.f27513h;
                w0 w0Var = new w0(x0Var, this.$localDevice, this.$localSerialNo, this.$localImage, 0);
                this.label = 1;
                if (g3.f35163a.c(w0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1$2", f = "ScanDevViewModel.kt", l = {204}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ x0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(x0 x0Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = x0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                x0 x0Var = this.this$0;
                U0 u3 = x0Var.f29280d.f27514i;
                Z0 z10 = new Z0(x0Var, 8);
                this.label = 1;
                if (u3.c(z10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDevViewModel$startScanBle$1(boolean z10, androidx.fragment.app.M m2, boolean z11, x0 x0Var, String str, String str2, String str3, Continuation<? super ScanDevViewModel$startScanBle$1> continuation) {
        super(2, continuation);
        this.$requestPermission = z10;
        this.$activity = m2;
        this.$showPermissionToSetting = z11;
        this.this$0 = x0Var;
        this.$localDevice = str;
        this.$localSerialNo = str2;
        this.$localImage = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanDevViewModel$startScanBle$1(this.$requestPermission, this.$activity, this.$showPermissionToSetting, this.this$0, this.$localDevice, this.$localSerialNo, this.$localImage, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r11 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (r11 == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.ScanDevViewModel$startScanBle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDevViewModel$startScanBle$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
