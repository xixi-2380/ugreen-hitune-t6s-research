package io.mimi.sdk.testflow.flowfactory;

import C4.u;
import androidx.p011lifecycle.C0963v;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import io.mimi.hte.AmbientLoudnessRating;
import io.mimi.hte.EarSideType;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.headphones.MimiHeadphoneIdentifier;
import io.mimi.sdk.core.model.host.MimiAbsoluteVolumeSupportStatus;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.flow.j;
import io.mimi.sdk.ux.flow.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static List f32075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f32076b;
    public static e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e f32077d;

    static {
        e eVar = new e(-1, EarSideType.BOTH);
        f32076b = -1;
        c = eVar;
        f32077d = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x051f  */
    /* JADX WARN: Code duplicated, block: B:137:0x04e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x04e5 A[EDGE_INSN: B:138:0x04e5->B:89:0x04e5 BREAK  A[LOOP:0: B:82:0x04cf->B:87:0x04e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0504 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0506 A[EDGE_INSN: B:140:0x0506->B:97:0x0506 BREAK  A[LOOP:1: B:90:0x04f0->B:95:0x0501], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0529 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[LOOP:2: B:98:0x0519->B:143:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:62:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0315  */
    /* JADX WARN: Code duplicated, block: B:66:0x0340  */
    /* JADX WARN: Code duplicated, block: B:67:0x034d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0356  */
    /* JADX WARN: Code duplicated, block: B:71:0x0360  */
    /* JADX WARN: Code duplicated, block: B:72:0x0369  */
    /* JADX WARN: Code duplicated, block: B:74:0x036e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0396  */
    /* JADX WARN: Code duplicated, block: B:78:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:87:0x04e0 A[LOOP:0: B:82:0x04cf->B:87:0x04e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0501 A[LOOP:1: B:90:0x04f0->B:95:0x0501, LOOP_END] */
    public static u a(TestFlowActivity testFlowActivity, Cb.h initializationConfig, final f fVar, C0963v c0963v, P p3, com.ugreen.unisdk.h6magic.utlis.f fVar2) {
        u uVar;
        boolean z10;
        boolean z11;
        final Integer numValueOf;
        com.ugreen.unisdk.h6magic.jl.operate.c cVar;
        MimiHeadphoneIdentifier mimiHeadphoneIdentifier;
        boolean z12;
        boolean zEquals;
        AbsoluteVolumeInfoStep absoluteVolumeInfoStep;
        a aVar;
        Wa.a aVar2;
        G2.a dVar;
        io.mimi.sdk.testflow.hte.c cVarA;
        ArrayList arrayList;
        Ib.b bVar;
        ArrayList arrayList2;
        Ib.b bVar2;
        Ib.b bVar3;
        Ib.b bVar4;
        final f fVar3;
        List listH;
        Iterator it;
        int i3;
        Iterator it2;
        int i10;
        ListIterator listIterator;
        int i11;
        Object obj = d.f32066d;
        kotlin.jvm.internal.h.g(initializationConfig, "initializationConfig");
        MimiAbsoluteVolumeSupportStatus mimiAbsoluteVolumeSupportStatus = initializationConfig.c;
        TestType testType = initializationConfig.f716a;
        p289y3.a aVar3 = initializationConfig.f717b;
        Y y6 = (Y) p3.f20693b;
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        io.mimi.sdk.testflow.util.f fVar4 = new io.mimi.sdk.testflow.util.f(testFlowActivity);
        fVar4.e(new io.mimi.sdk.testflow.util.g() { // from class: io.mimi.sdk.testflow.flowfactory.g
            @Override // io.mimi.sdk.testflow.util.g
            public final void a(boolean z13) {
                Ref$BooleanRef isConnected = ref$BooleanRef;
                kotlin.jvm.internal.h.g(isConnected, "$isConnected");
                isConnected.element = z13;
            }
        });
        fVar4.f();
        boolean zEquals2 = (ref$BooleanRef.element ? d.c : obj).equals(obj);
        EarSideType earSideType = kotlin.random.e.Default.nextBoolean() ? EarSideType.LEFT : EarSideType.RIGHT;
        Pair pair = new Pair(earSideType, io.mimi.sdk.testflow.util.d.b(earSideType));
        final MutableInterruptionData mutableInterruptionData = new MutableInterruptionData(null, 0, 3, null);
        kotlin.jvm.internal.h.g(testType, "testType");
        Ib.a aVar4 = new Ib.a(testType, 4);
        Ib.c cVar2 = new Ib.c(testType, 1);
        Ib.a aVar5 = new Ib.a(testType, 20);
        Ib.a aVar6 = new Ib.a(testType, 22);
        Ib.a aVar7 = new Ib.a(testType, 21);
        Ib.a aVar8 = new Ib.a(testType, 23);
        Ib.c cVar3 = new Ib.c(testType, 2);
        Ib.c cVar4 = new Ib.c(testType, 6);
        Ib.c cVar5 = new Ib.c(testType, 3);
        Ib.c cVar6 = new Ib.c(testType, 5);
        Ib.c cVar7 = new Ib.c(testType, 4);
        Ib.c cVar8 = new Ib.c(testType, 7);
        Ib.c cVar9 = new Ib.c(testType, 0);
        Ib.a aVar9 = new Ib.a(testType, 7);
        Ib.a aVar10 = new Ib.a(testType, 6);
        Ib.a aVar11 = new Ib.a(testType, 5);
        Ib.a aVar12 = new Ib.a(testType, 10);
        Ib.a aVar13 = new Ib.a(testType, 8);
        Ib.a aVar14 = new Ib.a(testType, 9);
        Ib.a aVar15 = new Ib.a(testType, 24);
        Ib.a aVar16 = new Ib.a(testType, 25);
        Ib.a aVar17 = new Ib.a(testType, 18);
        Ib.c cVar10 = new Ib.c(testType, 8);
        Ib.c cVar11 = new Ib.c(testType, 9);
        Ib.a aVar18 = new Ib.a(testType, 0);
        Ib.a aVar19 = new Ib.a(testType, 2);
        Ib.a aVar20 = new Ib.a(testType, 3);
        Ib.a aVar21 = new Ib.a(testType, 1);
        Ib.c cVar12 = new Ib.c(testType, 13);
        Ib.a aVar22 = new Ib.a(testType, 19);
        Ib.a aVar23 = new Ib.a(testType, 27);
        Ib.a aVar24 = new Ib.a(testType, 28);
        Ib.a aVar25 = new Ib.a(testType, 29);
        Ib.a aVar26 = new Ib.a(testType, 26);
        Ib.c cVar13 = new Ib.c(testType, 14);
        Ib.d dVar2 = new Ib.d(testType);
        Ib.c cVar14 = new Ib.c(testType, 15);
        Ib.b bVar5 = new Ib.b(testType, 6, 2);
        Ib.b bVar6 = new Ib.b(testType, 6, 1);
        Ib.b bVar7 = new Ib.b(testType, 6, 0);
        Ib.b bVar8 = new Ib.b(testType, 2, 2);
        Ib.b bVar9 = new Ib.b(testType, 2, 1);
        Ib.b bVar10 = new Ib.b(testType, 2, 0);
        Ib.a aVar27 = new Ib.a(testType, 17);
        Ib.a aVar28 = new Ib.a(testType, 12);
        Ib.a aVar29 = new Ib.a(testType, 15);
        Ib.a aVar30 = new Ib.a(testType, 13);
        Ib.a aVar31 = new Ib.a(testType, 16);
        Ib.a aVar32 = new Ib.a(testType, 11);
        Ib.a aVar33 = new Ib.a(testType, 14);
        Ib.c cVar15 = new Ib.c(testType, 11);
        Ib.c cVar16 = new Ib.c(testType, 12);
        Ib.c cVar17 = new Ib.c(testType, 10);
        G1.d dVar3 = new G1.d(p3, 9);
        int i12 = h.f32074a[testType.ordinal()];
        int iNextIndex = -1;
        b bVar11 = b.j;
        if (i12 == 1) {
            io.mimi.sdk.testflow.hte.c cVarA2 = io.mimi.sdk.testflow.hte.g.a(new io.mimi.sdk.testflow.hte.f(new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.TestFlowFactory$createFlow$testFlow$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    Integer num = fVar.f32072e;
                    if (num != null) {
                        return num;
                    }
                    throw new IllegalArgumentException("No desired volume has been set!");
                }
            }, y6.d(), p3));
            io.mimi.sdk.testflow.hte.c cVarA3 = io.mimi.sdk.testflow.hte.g.a(io.mimi.sdk.testflow.hte.e.f32106m);
            ArrayList arrayList3 = new ArrayList();
            if (zEquals2) {
                arrayList3.add(new io.mimi.sdk.testflow.steps.setup.headphones.d(testFlowActivity, cVar2, cVar3));
            } else {
                cVar3.a();
            }
            arrayList3.add(new io.mimi.sdk.testflow.steps.setup.environment.a(testFlowActivity, cVar12, bVar5, bVar6));
            arrayList3.add(new io.mimi.sdk.testflow.steps.volumeadjustment.b(testFlowActivity, cVarA3, fVar, aVar18, aVar19, aVar20, aVar21, bVar5, bVar6));
            arrayList3.add(new io.mimi.sdk.testflow.steps.explanation.c(testFlowActivity, cVarA2, fVar, aVar26, aVar25, aVar24, aVar23, bVar5, bVar6));
            TestType testType2 = TestType.MT;
            arrayList3.add(new io.mimi.sdk.testflow.steps.hearingtest.practice.b(testFlowActivity, testType2, null, new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.MtTestFlowFactory$createStepList$1$1$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    return fVar.f32072e;
                }
            }, bVar11, cVarA2, mutableInterruptionData, aVar4, aVar11, aVar12, aVar13, aVar14, aVar22, bVar5, bVar6, bVar7));
            arrayList3.add(new io.mimi.sdk.testflow.steps.completed.practicecompleted.a(testFlowActivity, aVar9, aVar10, aVar4, bVar5, bVar6));
            arrayList3.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType2, new c((EarSideType) pair.getFirst(), true), fVar, null, new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.MtTestFlowFactory$createStepList$1$1$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    return fVar.f32072e;
                }
            }, bVar11, cVarA2, mutableInterruptionData, aVar4, bVar5, bVar6, bVar7, aVar27, aVar28, aVar31, aVar32, aVar33, aVar30, aVar29));
            arrayList3.add(new io.mimi.sdk.testflow.steps.completed.sidecompleted.b(testFlowActivity, (EarSideType) pair.getFirst(), fVar.c, aVar33, aVar4, bVar5, bVar6));
            arrayList3.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType2, new c((EarSideType) pair.getSecond(), false), fVar, null, new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.MtTestFlowFactory$createStepList$1$1$3
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Integer invoke() {
                    return fVar.f32072e;
                }
            }, bVar11, cVarA2, mutableInterruptionData, aVar4, bVar8, bVar9, bVar10, aVar27, aVar28, aVar31, aVar32, aVar33, aVar30, aVar29));
            arrayList3.add(new io.mimi.sdk.testflow.steps.testcompleted.c(testFlowActivity, fVar, dVar3, aVar4, cVar13, dVar2, cVar14));
            Iterator it3 = arrayList3.iterator();
            int i13 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i13 = -1;
                    break;
                }
                if (((p) it3.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.practice.b) {
                    break;
                }
                i13++;
            }
            EarSideType earSideType2 = (EarSideType) pair.getFirst();
            Iterator it4 = arrayList3.iterator();
            int i14 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (((p) it4.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                    break;
                }
                i14++;
            }
            e eVar = new e(i14, earSideType2);
            EarSideType earSideType3 = (EarSideType) pair.getSecond();
            ListIterator listIterator2 = arrayList3.listIterator(arrayList3.size());
            while (listIterator2.hasPrevious()) {
                if (((p) listIterator2.previous()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                    iNextIndex = listIterator2.nextIndex();
                    break;
                }
            }
            e eVar2 = new e(iNextIndex, earSideType3);
            p[] pVarArr = (p[]) arrayList3.toArray(new p[0]);
            p[] steps = (p[]) Arrays.copyOf(pVarArr, pVarArr.length);
            kotlin.jvm.internal.h.g(steps, "steps");
            uVar = new u(new io.mimi.sdk.ux.flow.d(t.b0(Arrays.copyOf(steps, steps.length))), i13, eVar, eVar2);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            kotlin.jvm.internal.h.g(mimiAbsoluteVolumeSupportStatus, "<this>");
            int[] iArr = Cb.a.f709a;
            int i15 = iArr[mimiAbsoluteVolumeSupportStatus.ordinal()];
            if (i15 == 1 || i15 == 2) {
                z10 = true;
            } else {
                if (i15 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                z10 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            boolean z13 = aVar3 instanceof a;
            if (z13) {
                z11 = z10;
                if (boolValueOf.equals(Boolean.TRUE)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(y6.e());
                }
                cVar = ((fb.b) ((fb.a) ((Sa.e) ((p082g1.a) fVar2.f29946b).f30455b)).f30393d.f26121b).f30397a;
                if (cVar != null) {
                    mimiHeadphoneIdentifier = (MimiHeadphoneIdentifier) cVar.f29910b;
                } else {
                    mimiHeadphoneIdentifier = null;
                }
                if (mimiHeadphoneIdentifier == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zEquals = aVar3.equals(bVar11);
                fVar.f32072e = numValueOf;
                if (z13 && (i11 = iArr[mimiAbsoluteVolumeSupportStatus.ordinal()]) != 1) {
                    if (i11 == 2) {
                        absoluteVolumeInfoStep = AbsoluteVolumeInfoStep.SHOW_GREYLIST_WARNING;
                    } else {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        absoluteVolumeInfoStep = AbsoluteVolumeInfoStep.SHOW_BLACKLIST_ERROR;
                    }
                }
                kotlin.jvm.internal.h.g(absoluteVolumeInfoStep, "absoluteVolumeInfoStep");
                if (z13) {
                    aVar = (a) aVar3;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    aVar2 = aVar.j;
                } else {
                    aVar2 = null;
                }
                if (aVar2 == null) {
                    dVar = new io.mimi.sdk.testflow.hte.f(new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.TestFlowFactory$createPttHearingTestEngine$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Integer invoke() {
                            Integer num = numValueOf;
                            if (num != null) {
                                return num;
                            }
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }, y6.d(), p3);
                } else {
                    dVar = new io.mimi.sdk.testflow.hte.d(p3, aVar2, io.mimi.sdk.core.d.f31337b.d(), z11, c0963v);
                }
                cVarA = io.mimi.sdk.testflow.hte.g.a(dVar);
                if (absoluteVolumeInfoStep == AbsoluteVolumeInfoStep.SHOW_BLACKLIST_ERROR) {
                    listH = kotlin.reflect.full.a.H(new io.mimi.sdk.testflow.steps.setup.absvol.blacklist.a(testFlowActivity, cVar17));
                } else {
                    arrayList = new ArrayList();
                    if (absoluteVolumeInfoStep == AbsoluteVolumeInfoStep.SHOW_GREYLIST_WARNING) {
                        arrayList.add(new io.mimi.sdk.testflow.steps.setup.absvol.greylist.b(testFlowActivity, cVar15, cVar16));
                    }
                    if (zEquals2) {
                        arrayList.add(new io.mimi.sdk.testflow.steps.setup.headphones.d(testFlowActivity, cVar2, cVar3));
                    } else {
                        cVar3.a();
                    }
                    if (z12) {
                        arrayList2 = arrayList;
                        io.mimi.sdk.testflow.steps.setup.headphones.g gVar = new io.mimi.sdk.testflow.steps.setup.headphones.g(testFlowActivity, new Function1() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Headphone) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(Headphone headphone) {
                                fVar.f32070b = headphone;
                            }
                        }, aVar4, cVar4, cVar5, cVar6, cVar8, cVar7, cVar9, bVar5, bVar6);
                        bVar2 = bVar5;
                        bVar = bVar6;
                        arrayList2.add(gVar);
                    } else {
                        bVar = r53;
                        arrayList2 = arrayList;
                        bVar2 = bVar5;
                    }
                    Ib.b bVar12 = bVar2;
                    Ib.b bVar13 = bVar;
                    io.mimi.sdk.testflow.steps.setup.environmentmeter.h hVar = new io.mimi.sdk.testflow.steps.setup.environmentmeter.h(testFlowActivity, new Function1() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((AmbientLoudnessRating) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(AmbientLoudnessRating loudLimit) {
                            kotlin.jvm.internal.h.g(loudLimit, "loudLimit");
                            mutableInterruptionData.setLoudnessLimit(loudLimit);
                        }
                    }, aVar15, cVar11, cVar10, aVar16, aVar17, cVar12, bVar12, bVar13);
                    bVar3 = bVar12;
                    bVar4 = bVar13;
                    arrayList2.add(hVar);
                    arrayList2.add(new io.mimi.sdk.testflow.steps.setup.phone.d(testFlowActivity, aVar5, aVar6, aVar7, aVar8, bVar3, bVar4));
                    if (zEquals) {
                        io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a aVar34 = new io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a(testFlowActivity, p3, fVar, aVar18, aVar19, aVar21, bVar3, bVar4);
                        fVar3 = fVar;
                        bVar3 = bVar3;
                        bVar4 = bVar4;
                        arrayList2.add(aVar34);
                    } else {
                        fVar3 = fVar;
                    }
                    TestType testType3 = TestType.PTT;
                    Ib.b bVar14 = bVar4;
                    ArrayList arrayList4 = arrayList2;
                    Ib.b bVar15 = bVar3;
                    arrayList4.add(new io.mimi.sdk.testflow.steps.hearingtest.practice.b(testFlowActivity, testType3, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$3
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Integer invoke() {
                            return fVar3.f32072e;
                        }
                    }, aVar3, cVarA, mutableInterruptionData, aVar4, aVar11, aVar12, aVar13, aVar14, aVar22, bVar15, bVar14, bVar7));
                    arrayList4.add(new io.mimi.sdk.testflow.steps.completed.practicecompleted.a(testFlowActivity, aVar9, aVar10, aVar4, bVar15, bVar14));
                    arrayList4.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType3, new c((EarSideType) pair.getFirst(), true), fVar, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$4
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Integer invoke() {
                            return fVar.f32072e;
                        }
                    }, aVar3, cVarA, mutableInterruptionData, aVar4, bVar15, bVar14, bVar7, aVar27, aVar28, aVar31, aVar32, r64, aVar30, aVar29));
                    arrayList4.add(new io.mimi.sdk.testflow.steps.completed.sidecompleted.b(testFlowActivity, (EarSideType) pair.getFirst(), fVar.c, r64, aVar4, bVar15, bVar14));
                    arrayList4.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType3, new c((EarSideType) pair.getSecond(), false), fVar, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$5
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Integer invoke() {
                            return fVar.f32072e;
                        }
                    }, aVar3, cVarA, mutableInterruptionData, aVar4, bVar8, bVar9, bVar10, aVar27, aVar28, aVar31, aVar32, aVar33, aVar30, aVar29));
                    arrayList4.add(new io.mimi.sdk.testflow.steps.testcompleted.c(testFlowActivity, fVar, dVar3, aVar4, cVar13, dVar2, cVar14));
                    listH = arrayList4;
                }
                it = listH.iterator();
                i3 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    if (((p) it.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.practice.b) {
                        break;
                    }
                    i3++;
                }
                EarSideType earSideType4 = (EarSideType) pair.getFirst();
                it2 = listH.iterator();
                i10 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    if (((p) it2.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                        break;
                    }
                    i10++;
                }
                e eVar3 = new e(i10, earSideType4);
                EarSideType earSideType5 = (EarSideType) pair.getSecond();
                listIterator = listH.listIterator(listH.size());
                while (listIterator.hasPrevious()) {
                    if (((p) listIterator.previous()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                e eVar4 = new e(iNextIndex, earSideType5);
                p[] pVarArr2 = (p[]) listH.toArray(new p[0]);
                p[] steps2 = (p[]) Arrays.copyOf(pVarArr2, pVarArr2.length);
                kotlin.jvm.internal.h.g(steps2, "steps");
                uVar = new u(new io.mimi.sdk.ux.flow.d(t.b0(Arrays.copyOf(steps2, steps2.length))), i3, eVar3, eVar4);
            } else {
                z11 = z10;
                if (!(aVar3 instanceof b)) {
                    throw new NoWhenBranchMatchedException();
                }
                numValueOf = Integer.valueOf((y6.e() + 1) / 2);
            }
            cVar = ((fb.b) ((fb.a) ((Sa.e) ((p082g1.a) fVar2.f29946b).f30455b)).f30393d.f26121b).f30397a;
            if (cVar != null) {
                mimiHeadphoneIdentifier = (MimiHeadphoneIdentifier) cVar.f29910b;
            } else {
                mimiHeadphoneIdentifier = null;
            }
            if (mimiHeadphoneIdentifier == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            zEquals = aVar3.equals(bVar11);
            fVar.f32072e = numValueOf;
            absoluteVolumeInfoStep = z13 ? AbsoluteVolumeInfoStep.NONE : AbsoluteVolumeInfoStep.NONE;
            kotlin.jvm.internal.h.g(absoluteVolumeInfoStep, "absoluteVolumeInfoStep");
            if (z13) {
                aVar = (a) aVar3;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar2 = aVar.j;
            } else {
                aVar2 = null;
            }
            if (aVar2 == null) {
                dVar = new io.mimi.sdk.testflow.hte.f(new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.TestFlowFactory$createPttHearingTestEngine$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Integer invoke() {
                        Integer num = numValueOf;
                        if (num != null) {
                            return num;
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }, y6.d(), p3);
            } else {
                dVar = new io.mimi.sdk.testflow.hte.d(p3, aVar2, io.mimi.sdk.core.d.f31337b.d(), z11, c0963v);
            }
            cVarA = io.mimi.sdk.testflow.hte.g.a(dVar);
            if (absoluteVolumeInfoStep == AbsoluteVolumeInfoStep.SHOW_BLACKLIST_ERROR) {
                listH = kotlin.reflect.full.a.H(new io.mimi.sdk.testflow.steps.setup.absvol.blacklist.a(testFlowActivity, cVar17));
            } else {
                arrayList = new ArrayList();
                if (absoluteVolumeInfoStep == AbsoluteVolumeInfoStep.SHOW_GREYLIST_WARNING) {
                    arrayList.add(new io.mimi.sdk.testflow.steps.setup.absvol.greylist.b(testFlowActivity, cVar15, cVar16));
                }
                if (zEquals2) {
                    arrayList.add(new io.mimi.sdk.testflow.steps.setup.headphones.d(testFlowActivity, cVar2, cVar3));
                } else {
                    cVar3.a();
                }
                if (z12) {
                    arrayList2 = arrayList;
                    io.mimi.sdk.testflow.steps.setup.headphones.g gVar2 = new io.mimi.sdk.testflow.steps.setup.headphones.g(testFlowActivity, new Function1() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Headphone) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(Headphone headphone) {
                            fVar.f32070b = headphone;
                        }
                    }, aVar4, cVar4, cVar5, cVar6, cVar8, cVar7, cVar9, bVar5, bVar6);
                    bVar2 = bVar5;
                    bVar = bVar6;
                    arrayList2.add(gVar2);
                } else {
                    bVar = r53;
                    arrayList2 = arrayList;
                    bVar2 = bVar5;
                }
                Ib.b bVar16 = bVar2;
                Ib.b bVar17 = bVar;
                io.mimi.sdk.testflow.steps.setup.environmentmeter.h hVar2 = new io.mimi.sdk.testflow.steps.setup.environmentmeter.h(testFlowActivity, new Function1() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((AmbientLoudnessRating) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(AmbientLoudnessRating loudLimit) {
                        kotlin.jvm.internal.h.g(loudLimit, "loudLimit");
                        mutableInterruptionData.setLoudnessLimit(loudLimit);
                    }
                }, aVar15, cVar11, cVar10, aVar16, aVar17, cVar12, bVar16, bVar17);
                bVar3 = bVar16;
                bVar4 = bVar17;
                arrayList2.add(hVar2);
                arrayList2.add(new io.mimi.sdk.testflow.steps.setup.phone.d(testFlowActivity, aVar5, aVar6, aVar7, aVar8, bVar3, bVar4));
                if (zEquals) {
                    io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a aVar35 = new io.mimi.sdk.testflow.steps.volumeadjustmentinfo.a(testFlowActivity, p3, fVar, aVar18, aVar19, aVar21, bVar3, bVar4);
                    fVar3 = fVar;
                    bVar3 = bVar3;
                    bVar4 = bVar4;
                    arrayList2.add(aVar35);
                } else {
                    fVar3 = fVar;
                }
                TestType testType4 = TestType.PTT;
                Ib.b bVar18 = bVar4;
                ArrayList arrayList5 = arrayList2;
                Ib.b bVar19 = bVar3;
                arrayList5.add(new io.mimi.sdk.testflow.steps.hearingtest.practice.b(testFlowActivity, testType4, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$3
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Integer invoke() {
                        return fVar3.f32072e;
                    }
                }, aVar3, cVarA, mutableInterruptionData, aVar4, aVar11, aVar12, aVar13, aVar14, aVar22, bVar19, bVar18, bVar7));
                arrayList5.add(new io.mimi.sdk.testflow.steps.completed.practicecompleted.a(testFlowActivity, aVar9, aVar10, aVar4, bVar19, bVar18));
                arrayList5.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType4, new c((EarSideType) pair.getFirst(), true), fVar, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$4
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Integer invoke() {
                        return fVar.f32072e;
                    }
                }, aVar3, cVarA, mutableInterruptionData, aVar4, bVar19, bVar18, bVar7, aVar27, aVar28, aVar31, aVar32, r64, aVar30, aVar29));
                arrayList5.add(new io.mimi.sdk.testflow.steps.completed.sidecompleted.b(testFlowActivity, (EarSideType) pair.getFirst(), fVar.c, r64, aVar4, bVar19, bVar18));
                arrayList5.add(new io.mimi.sdk.testflow.steps.hearingtest.test.c(testFlowActivity, testType4, new c((EarSideType) pair.getSecond(), false), fVar, Boolean.valueOf(z11), new p051dc.a() { // from class: io.mimi.sdk.testflow.flowfactory.PttTestFlowFactory$createStepList$1$1$5
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Integer invoke() {
                        return fVar.f32072e;
                    }
                }, aVar3, cVarA, mutableInterruptionData, aVar4, bVar8, bVar9, bVar10, aVar27, aVar28, aVar31, aVar32, aVar33, aVar30, aVar29));
                arrayList5.add(new io.mimi.sdk.testflow.steps.testcompleted.c(testFlowActivity, fVar, dVar3, aVar4, cVar13, dVar2, cVar14));
                listH = arrayList5;
            }
            it = listH.iterator();
            i3 = 0;
            while (true) {
                if (it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((p) it.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.practice.b) {
                    break;
                    break;
                }
                i3++;
            }
            EarSideType earSideType6 = (EarSideType) pair.getFirst();
            it2 = listH.iterator();
            i10 = 0;
            while (true) {
                if (it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (((p) it2.next()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                    break;
                    break;
                }
                i10++;
            }
            e eVar5 = new e(i10, earSideType6);
            EarSideType earSideType7 = (EarSideType) pair.getSecond();
            listIterator = listH.listIterator(listH.size());
            while (listIterator.hasPrevious()) {
                if (((p) listIterator.previous()) instanceof io.mimi.sdk.testflow.steps.hearingtest.test.c) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            e eVar6 = new e(iNextIndex, earSideType7);
            p[] pVarArr3 = (p[]) listH.toArray(new p[0]);
            p[] steps3 = (p[]) Arrays.copyOf(pVarArr3, pVarArr3.length);
            kotlin.jvm.internal.h.g(steps3, "steps");
            uVar = new u(new io.mimi.sdk.ux.flow.d(t.b0(Arrays.copyOf(steps3, steps3.length))), i3, eVar5, eVar6);
        }
        f32075a = ((io.mimi.sdk.ux.flow.d) uVar.f638b).f32568a;
        f32076b = uVar.c;
        c = (e) uVar.f640e;
        f32077d = (e) uVar.f639d;
        return uVar;
    }

    public static j b(EarSideType earSide) {
        kotlin.jvm.internal.h.g(earSide, "earSide");
        e[] eVarArr = {c, f32077d};
        for (int i3 = 0; i3 < 2; i3++) {
            e eVar = eVarArr[i3];
            if (eVar.f32067a == earSide) {
                return new j(eVar.f32068b);
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
