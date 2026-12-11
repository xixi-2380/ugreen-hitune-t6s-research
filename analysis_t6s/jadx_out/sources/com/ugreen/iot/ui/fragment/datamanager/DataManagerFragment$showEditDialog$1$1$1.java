package com.ugreen.iot.ui.fragment.datamanager;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.exce.AppException;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$showEditDialog$1$1$1", f = "DataManagerFragment.kt", l = {HttpStatusCodesKt.HTTP_CONFLICT}, m = "invokeSuspend")
final class DataManagerFragment$showEditDialog$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DMFile $item;
    final /* synthetic */ int $position;
    final /* synthetic */ String $text;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$showEditDialog$1$1$1(DataManagerFragment dataManagerFragment, String str, DMFile dMFile, int i3, Continuation<? super DataManagerFragment$showEditDialog$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
        this.$text = str;
        this.$item = dMFile;
        this.$position = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DataManagerFragment$showEditDialog$1$1$1 dataManagerFragment$showEditDialog$1$1$1 = new DataManagerFragment$showEditDialog$1$1$1(this.this$0, this.$text, this.$item, this.$position, continuation);
        dataManagerFragment$showEditDialog$1$1$1.L$0 = obj;
        return dataManagerFragment$showEditDialog$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        DataManagerFragment dataManagerFragment;
        DMFile dMFile;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                B b10 = (B) this.L$0;
                DataManagerFragment dataManagerFragment2 = this.this$0;
                String str = this.$text;
                DMFile dMFile2 = this.$item;
                int i11 = this.$position;
                C1630n c1630nU = dataManagerFragment2.u();
                String id2 = dMFile2.getFile().getId();
                kotlin.jvm.internal.h.f(dataManagerFragment2.requireContext(), "requireContext(...)");
                this.L$0 = dataManagerFragment2;
                this.L$1 = dMFile2;
                this.L$2 = b10;
                this.I$0 = i11;
                this.label = 1;
                obj = c1630nU.w(str, id2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dataManagerFragment = dataManagerFragment2;
                dMFile = dMFile2;
                i3 = i11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = this.I$0;
                dMFile = (DMFile) this.L$1;
                dataManagerFragment = (DataManagerFragment) this.L$0;
                kotlin.f.b(obj);
            }
            FilesEntity filesEntity = (FilesEntity) obj;
            if (filesEntity == null) {
                throw new AppException("updateFileName fail");
            }
            dMFile.setFile(filesEntity);
            C1546j c1546j = dataManagerFragment.f28686i;
            if (c1546j == null) {
                kotlin.jvm.internal.h.n("adapter");
                throw null;
            }
            c1546j.f27552a.set(i3, dMFile);
            c1546j.notifyItemChanged(i3);
            objM708constructorimpl = Result.m708constructorimpl(mVar);
            DataManagerFragment dataManagerFragment3 = this.this$0;
            if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("DataManagerFragment", "updateFileName success");
                com.ugreen.common.utils.g.k(dataManagerFragment3, dataManagerFragment3.getString(R.string.edit_success));
            }
            DataManagerFragment dataManagerFragment4 = this.this$0;
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("DataManagerFragment", "updateFileName fail :" + thM711exceptionOrNullimpl.getMessage());
                com.ugreen.common.utils.g.k(dataManagerFragment4, dataManagerFragment4.getString(R.string.error_edit_fail, thM711exceptionOrNullimpl.getMessage()));
            }
            return mVar;
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$showEditDialog$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
