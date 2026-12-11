package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BannerBean;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.ResInfo;
import com.ugreen.data.Resources;
import com.ugreen.iot.R;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$getBanner$1", f = "HomeViewModel.kt", l = {HttpStatusCodesKt.HTTP_UNAVAILABLE_FOR_LEGAL_REASONS}, m = "invokeSuspend")
final class HomeViewModel$getBanner$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $bannerSId;
    final /* synthetic */ MMKV $envInfo;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$getBanner$1(MMKV mmkv, T t3, String str, Continuation<? super HomeViewModel$getBanner$1> continuation) {
        super(2, continuation);
        this.$envInfo = mmkv;
        this.this$0 = t3;
        this.$bannerSId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$getBanner$1(this.$envInfo, this.this$0, this.$bannerSId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            HomeViewModel$getBanner$1$result$1 homeViewModel$getBanner$1$result$1 = new HomeViewModel$getBanner$1$result$1(this.this$0, this.$bannerSId, null);
            this.label = 1;
            obj = kotlinx.coroutines.D.N(dVar, homeViewModel$getBanner$1$result$1, this);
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
        if (httpResult instanceof HttpResult.Success) {
            MMKV mmkv = this.$envInfo;
            String str = com.ugreen.common.g.x;
            int iG = mmkv.g(str);
            HttpResult.Success success = (HttpResult.Success) httpResult;
            Resources resources = (Resources) ((BaseResponse) success.getData()).getData();
            int contentVersionId = resources != null ? resources.getContentVersionId() : 0;
            if (contentVersionId != iG) {
                Resources resources2 = (Resources) ((BaseResponse) success.getData()).getData();
                ArrayList<ResInfo> resources3 = resources2 != null ? resources2.getResources() : null;
                if (resources3 != null && !resources3.isEmpty()) {
                    this.$envInfo.o(contentVersionId, str);
                    MMKV mmkv2 = this.$envInfo;
                    String str2 = com.ugreen.common.g.f27660y;
                    mmkv2.m(str2, new Gson().toJson(resources3));
                    T t3 = this.this$0;
                    t3.getClass();
                    ArrayList arrayList = new ArrayList();
                    MMKV mmkvI = AbstractC1141j.i(t3.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                    if (mmkvI.g(str) == 0) {
                        arrayList.add(new BannerBean(1, null, Integer.valueOf(R.mipmap.banner1)));
                        arrayList.add(new BannerBean(1, null, Integer.valueOf(R.mipmap.banner2)));
                    } else {
                        String strJ = mmkvI.j(str2, "");
                        Type type = new S().getType();
                        kotlin.jvm.internal.h.f(type, "getType(...)");
                        ArrayList arrayList2 = (ArrayList) new Gson().fromJson(strJ, type);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        Iterator it = arrayList2.iterator();
                        kotlin.jvm.internal.h.f(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            kotlin.jvm.internal.h.f(next, "next(...)");
                            arrayList.add(new BannerBean(2, ((ResInfo) next).getUrl(), null));
                        }
                    }
                    t3.f29169m.h(arrayList);
                }
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$getBanner$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
