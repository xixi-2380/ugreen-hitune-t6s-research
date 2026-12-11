package com.ugreen.iot.ui.fragment.home;

import androidx.p011lifecycle.A;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.adapter.G;
import com.ugreen.iot.viewModel.T;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$initObserver$6$1", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$initObserver$6$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CopyOnWriteArrayList<DeviceBean> $deviceList;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.fragment.home.DevicesFragment$initObserver$6$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$initObserver$6$1$2", f = "DevicesFragment.kt", l = {318}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CopyOnWriteArrayList<DeviceBean> $deviceList;
        int label;
        final /* synthetic */ DevicesFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DevicesFragment devicesFragment, CopyOnWriteArrayList<DeviceBean> copyOnWriteArrayList, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = devicesFragment;
            this.$deviceList = copyOnWriteArrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$deviceList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                T tX = this.this$0.x();
                CopyOnWriteArrayList<DeviceBean> copyOnWriteArrayList = this.$deviceList;
                this.label = 1;
                obj = tX.K(copyOnWriteArrayList, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            List list = (List) obj;
            G g3 = this.this$0.k;
            if (g3 != null) {
                g3.a(list, null);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$initObserver$6$1(CopyOnWriteArrayList<DeviceBean> copyOnWriteArrayList, DevicesFragment devicesFragment, Continuation<? super DevicesFragment$initObserver$6$1> continuation) {
        super(2, continuation);
        this.$deviceList = copyOnWriteArrayList;
        this.this$0 = devicesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$initObserver$6$1(this.$deviceList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        CopyOnWriteArrayList<DeviceBean> copyOnWriteArrayList = this.$deviceList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            DevicesFragment.q(this.this$0).f1803f.setVisibility(0);
            DevicesFragment.q(this.this$0).f1804g.setVisibility(8);
            DevicesFragment.q(this.this$0).f1801d.setVisibility(8);
            G g3 = this.this$0.k;
            if (g3 != null && !g3.f27552a.isEmpty()) {
                int size = g3.f27552a.size();
                g3.f27552a.clear();
                g3.notifyItemRangeRemoved(0, size);
            }
        } else {
            DevicesFragment.q(this.this$0).f1803f.setVisibility(8);
            DevicesFragment.q(this.this$0).f1804g.setVisibility(0);
            DevicesFragment.q(this.this$0).f1801d.setVisibility(this.this$0.w().i() ? 8 : 0);
            G g10 = this.this$0.k;
            Object obj2 = null;
            if (g10 != null) {
                g10.a(kotlin.collections.s.t0(this.$deviceList), null);
            }
            D.A(A.h(this.this$0), new n(this.this$0, this.$deviceList), null, new AnonymousClass2(this.this$0, this.$deviceList, null), 2);
            this.this$0.x().F();
            String str = (String) this.this$0.w().f29265b.b("key_selected_device_mac");
            if (this.this$0.w().i() && str != null) {
                for (Object obj3 : this.$deviceList) {
                    if (kotlin.jvm.internal.h.b(((DeviceBean) obj3).getMac(), str)) {
                        obj2 = obj3;
                        break;
                    }
                }
                DeviceBean deviceBean = (DeviceBean) obj2;
                if (deviceBean != null) {
                    this.this$0.H(deviceBean);
                }
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$initObserver$6$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
