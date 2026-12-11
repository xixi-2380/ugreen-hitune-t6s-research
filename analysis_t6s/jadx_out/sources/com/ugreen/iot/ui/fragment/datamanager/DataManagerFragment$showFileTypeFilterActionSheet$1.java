package com.ugreen.iot.ui.fragment.datamanager;

import androidx.fragment.app.AbstractC0924k0;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.iot.viewModel.C1641z;
import com.ugreen.uikit.dialog.A;
import com.ugreen.uikit.dialog.J;
import com.ugreen.uikit.dialog.O;
import com.ugreen.uikit.dialog.UActionSheet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.q;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$showFileTypeFilterActionSheet$1", f = "DataManagerFragment.kt", l = {DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR}, m = "invokeSuspend")
final class DataManagerFragment$showFileTypeFilterActionSheet$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$showFileTypeFilterActionSheet$1(DataManagerFragment dataManagerFragment, Continuation<? super DataManagerFragment$showFileTypeFilterActionSheet$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$7(DataManagerFragment dataManagerFragment, List list, O o3) {
        h hVar = new h(dataManagerFragment, list, 1);
        o3.getClass();
        o3.f29681e = hVar;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$7$lambda$6(DataManagerFragment dataManagerFragment, List list, List list2) {
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(((A) it.next()).f29651a);
        }
        C1630n c1630nU = dataManagerFragment.u();
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C1641z c1641z = (C1641z) it2.next();
            arrayList.add(C1641z.a(c1641z, hashSet.contains(String.valueOf(c1641z.f29292b)), 23));
        }
        c1630nU.f29248e.d(arrayList, "typeListFlow");
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerFragment$showFileTypeFilterActionSheet$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C1630n c1630nU = this.this$0.u();
            this.label = 1;
            obj = c1630nU.r(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(C1641z.a((C1641z) it.next(), false, 31));
        }
        DataManagerFragment dataManagerFragment = this.this$0;
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        String string = dataManagerFragment.getString(R.string.all_record);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!((C1641z) it2.next()).f29293d) {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = true;
            break;
        }
        listBuilderP.add(new A("select_all", 0, string, z10, 2));
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                listBuilderP.addAll(arrayList2);
                UActionSheet uActionSheetA = J.a(listBuilderP.build(), this.this$0.getString(R.string.file_type), 0, this.this$0.getString(R.string.confirm), UActionSheet.Mode.MULTIPLE, 27900);
                AbstractC0924k0 parentFragmentManager = this.this$0.getParentFragmentManager();
                kotlin.jvm.internal.h.f(parentFragmentManager, "getParentFragmentManager(...)");
                UActionSheet.J(uActionSheetA, parentFragmentManager, null, new i(this.this$0, arrayList, 1), 6);
                return kotlin.m.f33901a;
            }
            C1641z c1641z = (C1641z) it3.next();
            String strValueOf = String.valueOf(c1641z.f29292b);
            String str = c1641z.f29291a;
            String string2 = q.N0(str) ? null : str;
            if (string2 == null) {
                string2 = dataManagerFragment.getString(c1641z.f29292b);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
            }
            arrayList2.add(new A(strValueOf, 0, string2, c1641z.f29293d, 18));
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$showFileTypeFilterActionSheet$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
