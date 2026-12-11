package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.dfu.DfuException;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.ResInfo;
import com.ugreen.data.Resources;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.EnvInfoViewModel$updatePersonalInformationCollectionList$1", f = "EnvInfoViewModel.kt", l = {DfuException.ERROR_DFU_COPY_IMAGE_FAILED}, m = "invokeSuspend")
final class EnvInfoViewModel$updatePersonalInformationCollectionList$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MMKV $envInfo;
    int label;
    final /* synthetic */ C1635t this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvInfoViewModel$updatePersonalInformationCollectionList$1(MMKV mmkv, C1635t c1635t, Continuation<? super EnvInfoViewModel$updatePersonalInformationCollectionList$1> continuation) {
        super(2, continuation);
        this.$envInfo = mmkv;
        this.this$0 = c1635t;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new EnvInfoViewModel$updatePersonalInformationCollectionList$1(this.$envInfo, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ArrayList<ResInfo> resources;
        ResInfo resInfo;
        ArrayList<ResInfo> resources2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            String strI = this.$envInfo.i(com.ugreen.common.g.f27649l);
            if (strI == null || strI.length() == 0) {
                this.this$0.f29268f.h(Boolean.FALSE);
                return mVar;
            }
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            EnvInfoViewModel$updatePersonalInformationCollectionList$1$privacyPolicyResult$1 envInfoViewModel$updatePersonalInformationCollectionList$1$privacyPolicyResult$1 = new EnvInfoViewModel$updatePersonalInformationCollectionList$1$privacyPolicyResult$1(this.this$0, strI, null);
            this.label = 1;
            obj = kotlinx.coroutines.D.N(dVar, envInfoViewModel$updatePersonalInformationCollectionList$1$privacyPolicyResult$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        C1635t c1635t = this.this$0;
        MMKV mmkv = this.$envInfo;
        if (!(httpResult instanceof HttpResult.Success)) {
            c1635t.f29268f.h(Boolean.FALSE);
            return mVar;
        }
        HttpResult.Success success = (HttpResult.Success) httpResult;
        if (((BaseResponse) success.getData()).getCode() == 100000 && ((BaseResponse) success.getData()).getData() != null) {
            Resources resources3 = (Resources) ((BaseResponse) success.getData()).getData();
            Integer num = (resources3 == null || (resources2 = resources3.getResources()) == null) ? null : new Integer(resources2.size());
            kotlin.jvm.internal.h.d(num);
            if (num.intValue() > 0) {
                MMKV mmkv2 = c1635t.f29237d;
                String str = com.ugreen.common.g.f27650m;
                Resources resources4 = (Resources) ((BaseResponse) success.getData()).getData();
                mmkv2.m(str, (resources4 == null || (resources = resources4.getResources()) == null || (resInfo = resources.get(0)) == null) ? null : resInfo.getUrl());
                String str2 = com.ugreen.common.g.f27651n;
                Resources resources5 = (Resources) ((BaseResponse) success.getData()).getData();
                AbstractC1141j.w(resources5 != null ? new Integer(resources5.getContentVersionId()) : null, mmkv, str2);
                String str3 = com.ugreen.common.g.f27652o;
                Resources resources6 = (Resources) ((BaseResponse) success.getData()).getData();
                AbstractC1141j.w(resources6 != null ? new Integer(resources6.getContentVersionId()) : null, mmkv, str3);
                c1635t.f29268f.h(Boolean.TRUE);
                return mVar;
            }
        }
        c1635t.f29268f.h(Boolean.FALSE);
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((EnvInfoViewModel$updatePersonalInformationCollectionList$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
