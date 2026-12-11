package io.mimi.sdk.testflow.activity;

import Cb.e;
import Cb.g;
import android.content.Intent;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import io.mimi.sdk.core.model.tests.MimiTestType;
import io.mimi.sdk.testflow.flowfactory.f;
import io.mimi.sdk.testflow.util.i;
import io.mimi.sdk.ux.flow.d;
import io.mimi.sdk.ux.flow.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TestFlowActivity f32035a;

    public a(TestFlowActivity testFlowActivity) {
        this.f32035a = testFlowActivity;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        g gVar = (g) obj;
        final TestFlowActivity testFlowActivity = this.f32035a;
        b bVar = testFlowActivity.f32032d;
        if (gVar instanceof e) {
            AbstractC0924k0 removeTestFlowInitializationFragment$lambda$6 = testFlowActivity.getSupportFragmentManager();
            h.f(removeTestFlowInitializationFragment$lambda$6, "removeTestFlowInitializationFragment$lambda$6");
            C0903a c0903a = new C0903a(removeTestFlowInitializationFragment$lambda$6);
            H hE = removeTestFlowInitializationFragment$lambda$6.E("io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment");
            if (hE != null) {
                c0903a.o(hE);
            }
            c0903a.i();
            e eVar = (e) gVar;
            f fVar = eVar.f714b;
            Cb.h hVar = eVar.f713a;
            if (eVar.c) {
                io.mimi.sdk.ux.flow.e eVar2 = testFlowActivity.f32033e;
                if (eVar2 != null) {
                    eVar2.n(testFlowActivity.f(hVar, fVar), bVar);
                }
            } else {
                io.mimi.sdk.ux.flow.e eVar3 = testFlowActivity.f32033e;
                if (eVar3 != null) {
                    d dVarF = testFlowActivity.f(hVar, fVar);
                    if (eVar3.f32570b.f32587a.isEmpty()) {
                        eVar3.n(dVarF, bVar);
                    } else {
                        eVar3.f32571d = bVar;
                    }
                }
            }
        } else if (gVar instanceof Cb.f) {
            AbstractC0924k0 removeTestFlowInitializationFragment$lambda$7 = testFlowActivity.getSupportFragmentManager();
            h.f(removeTestFlowInitializationFragment$lambda$7, "removeTestFlowInitializationFragment$lambda$6");
            C0903a c0903a2 = new C0903a(removeTestFlowInitializationFragment$lambda$7);
            H hE2 = removeTestFlowInitializationFragment$lambda$7.E("io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment");
            if (hE2 != null) {
                c0903a2.o(hE2);
            }
            c0903a2.i();
            final ArrayList arrayList = ((Cb.f) gVar).f715a;
            io.mimi.sdk.ux.flow.e eVar4 = testFlowActivity.f32033e;
            if (eVar4 != null) {
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(i.a(((MimiTestConfiguration) it.next()).getTestType()));
                }
                eVar4.n(new d(t.b0(Arrays.copyOf(new p[]{new io.mimi.sdk.testflow.steps.setup.testtype.h(testFlowActivity, arrayList2, new Function1() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$createSelectTestTypeFlow$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((TestType) obj2);
                        return m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r3v8, types: [T, io.mimi.sdk.core.model.tests.MimiTestConfiguration] */
                    public final void invoke(TestType it2) {
                        MimiTestType testType;
                        Object next;
                        h.g(it2, "it");
                        Ref$ObjectRef<MimiTestConfiguration> ref$ObjectRef2 = ref$ObjectRef;
                        List<MimiTestConfiguration> list = arrayList;
                        int i3 = io.mimi.sdk.testflow.util.h.f32550a[it2.ordinal()];
                        if (i3 == 1) {
                            testType = MimiTestType.MT;
                        } else {
                            if (i3 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            testType = MimiTestType.PTT;
                        }
                        Lazy lazy = io.mimi.sdk.testflow.util.d.f32536a;
                        h.g(list, "<this>");
                        h.g(testType, "testType");
                        Iterator<T> it3 = list.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (((MimiTestConfiguration) next).getTestType() != testType);
                        ?? r3 = (MimiTestConfiguration) next;
                        List<MimiTestConfiguration> list2 = arrayList;
                        if (r3 != 0) {
                            ref$ObjectRef2.element = r3;
                            return;
                        }
                        throw new IllegalArgumentException(("Selected test type: " + it2 + " not found in testConfigs: " + list2).toString());
                    }
                }), new io.mimi.sdk.testflow.steps.setup.testtype.d(testFlowActivity, new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$createSelectTestTypeFlow$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final TestType invoke() {
                        MimiTestConfiguration mimiTestConfiguration = ref$ObjectRef.element;
                        if (mimiTestConfiguration != null) {
                            return i.a(mimiTestConfiguration.getTestType());
                        }
                        h.n("selectedTestConfig");
                        throw null;
                    }
                }, new p051dc.a() { // from class: io.mimi.sdk.testflow.activity.TestFlowActivity$createSelectTestTypeFlow$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m617invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m617invoke() {
                        TestFlowActivity testFlowActivity2 = testFlowActivity;
                        int i3 = TestFlowActivity.f32030g;
                        c cVarG = testFlowActivity2.g();
                        MimiTestConfiguration mimiTestConfiguration = ref$ObjectRef.element;
                        if (mimiTestConfiguration != null) {
                            D.A(A.j(cVarG), null, null, new TestFlowViewModel$startUserSelectedTestFlow$1(cVarG, mimiTestConfiguration, null), 3);
                        } else {
                            h.n("selectedTestConfig");
                            throw null;
                        }
                    }
                })}, 2))), bVar);
            }
        } else if (gVar instanceof Cb.d) {
            String str = ((Cb.d) gVar).f712a;
            Intent intent = new Intent();
            intent.putExtra("hearing_test_results", str);
            testFlowActivity.setResult(-1, intent);
            testFlowActivity.finish();
        }
        return m.f33901a;
    }
}
