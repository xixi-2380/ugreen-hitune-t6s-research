package com.ugreen.iot.ui.fragment.datamanager;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.iot.viewModel.r;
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
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$showDeviceFilterActionSheet$1", f = "DataManagerFragment.kt", l = {232}, m = "invokeSuspend")
final class DataManagerFragment$showDeviceFilterActionSheet$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$showDeviceFilterActionSheet$1(DataManagerFragment dataManagerFragment, Continuation<? super DataManagerFragment$showDeviceFilterActionSheet$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$7(DataManagerFragment dataManagerFragment, List list, O o3) {
        h hVar = new h(dataManagerFragment, list, 0);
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
            r rVar = (r) it2.next();
            arrayList.add(r.a(rVar, hashSet.contains(rVar.f29261a), 7));
        }
        c1630nU.f29248e.d(arrayList, "deviceFilterListFlow");
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerFragment$showDeviceFilterActionSheet$1(this.this$0, continuation);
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
            obj = c1630nU.p(this);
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
        ArrayList<r> arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(r.a((r) it.next(), false, 15));
        }
        DataManagerFragment dataManagerFragment = this.this$0;
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        String string = dataManagerFragment.getString(R.string.all_device);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        if (arrayList.isEmpty()) {
            z10 = true;
            break;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = true;
                break;
            }
            if (!((r) it2.next()).f29263d) {
                z10 = false;
                break;
            }
        }
        listBuilderP.add(new A("select_all", 0, string, z10, 2));
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (r rVar : arrayList) {
            arrayList2.add(new A(rVar.f29261a, 0, rVar.c, rVar.f29263d, 18));
        }
        listBuilderP.addAll(arrayList2);
        UActionSheet uActionSheetA = J.a(listBuilderP.build(), this.this$0.getString(R.string.device_title), 0, this.this$0.getString(R.string.confirm), UActionSheet.Mode.MULTIPLE, 27900);
        AbstractC0924k0 parentFragmentManager = this.this$0.getParentFragmentManager();
        kotlin.jvm.internal.h.f(parentFragmentManager, "getParentFragmentManager(...)");
        UActionSheet.J(uActionSheetA, parentFragmentManager, null, new i(this.this$0, arrayList, 0), 6);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$showDeviceFilterActionSheet$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
