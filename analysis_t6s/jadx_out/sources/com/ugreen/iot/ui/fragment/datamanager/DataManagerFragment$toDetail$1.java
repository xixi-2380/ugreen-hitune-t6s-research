package com.ugreen.iot.ui.fragment.datamanager;

import android.content.Context;
import android.content.Intent;
import androidx.p011lifecycle.A;
import com.bumptech.glide.load.resource.bitmap.y;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.iot.base.CommonFragmentActivity;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.rnmodule.ear.model.InitialRouteConfig;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.rnmodule.rn.ReactNativeEarActivity;
import com.ugreen.webview.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;
import p167n.B;
import p281x9.q;
import p281x9.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$toDetail$1", f = "DataManagerFragment.kt", l = {438}, m = "invokeSuspend")
final class DataManagerFragment$toDetail$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DMFile $item;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$toDetail$1(DMFile dMFile, DataManagerFragment dataManagerFragment, int i3, Continuation<? super DataManagerFragment$toDetail$1> continuation) {
        super(2, continuation);
        this.$item = dMFile;
        this.this$0 = dataManagerFragment;
        this.$position = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$2$lambda$1$lambda$0(DataManagerFragment dataManagerFragment, DMFile dMFile, int i3, androidx.activity.result.b bVar) {
        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$toDetail$1$1$1$1$1(dataManagerFragment, dMFile, i3, null), 3);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerFragment$toDetail$1(this.$item, this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objO;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        int i10 = 1;
        if (i3 == 0) {
            kotlin.f.b(obj);
            q type = this.$item.getFile().getType();
            type.getClass();
            if ((type instanceof p281x9.p) && (this.$item.getFile().getSubType() instanceof w)) {
                C1630n c1630nU = this.this$0.u();
                long deviceId = this.$item.getFile().getDeviceId();
                this.label = 1;
                objO = c1630nU.o(deviceId, this);
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return kotlin.m.f33901a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        objO = obj;
        p264v9.a aVar = (p264v9.a) objO;
        if (aVar != null) {
            DMFile dMFile = this.$item;
            DataManagerFragment dataManagerFragment = this.this$0;
            int i11 = this.$position;
            if (aVar.f37960i.equals(p281x9.h.f38438b)) {
                NativeInitialPropsData nativeInitialPropsData = new NativeInitialPropsData(null, null, new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), new InitialRouteConfig("RecordingDetail", B.f("recordId", ((RecordingsEntity) s.K0(dMFile.getRecordings())).getUuid())), 3, null);
                if (p162m9.k.f35923d.a().a()) {
                    Context contextRequireContext = dataManagerFragment.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                    int i12 = CommonFragmentActivity.f28337m;
                    contextRequireContext.startActivity(new Intent(contextRequireContext, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", p.class.getName()))));
                } else {
                    Context context = dataManagerFragment.getContext();
                    if (context != null) {
                        y yVar = dataManagerFragment.f28680d;
                        int i13 = ReactNativeEarActivity.f29624e;
                        Intent intentZ = F0.a.Z(context, nativeInitialPropsData, "earbuds");
                        d dVar = new d(dataManagerFragment, dMFile, i11, i10);
                        yVar.getClass();
                        ((ArrayList) yVar.c).add(new K5.d(dVar, 11));
                        ((androidx.activity.result.f) yVar.f19568b).a(intentZ);
                    }
                }
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$toDetail$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
