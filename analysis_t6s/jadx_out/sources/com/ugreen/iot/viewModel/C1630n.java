package com.ugreen.iot.viewModel;

import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.devicemanager.DevicesDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1630n extends C1620h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DataManagerDB f29249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f29251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f29252i;
    public List j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f29253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f29254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f29255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f29256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lazy f29257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f29258q;

    public C1630n(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29248e = savedStateHandle;
        this.f29250g = true;
        this.f29251h = kotlin.collections.t.b0(new Pair(Integer.valueOf(R.string.live_recording), kotlin.reflect.full.a.H(p281x9.u.f38454b)), new Pair(Integer.valueOf(R.string.simultaneous_interpretation), kotlin.reflect.full.a.H(p281x9.v.f38455b)), new Pair(Integer.valueOf(R.string.dialogue_translation), kotlin.reflect.full.a.H(p281x9.t.f38453b)), new Pair(Integer.valueOf(R.string.call_recording), kotlin.reflect.full.a.H(p281x9.r.f38451b)), new Pair(Integer.valueOf(R.string.meeting_recording), kotlin.reflect.full.a.H(p281x9.s.f38452b)));
        final int i3 = 0;
        this.f29253l = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1630n f29246b;

            {
                this.f29246b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return this.f29246b.f29248e.c("typeListFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29246b.f29248e.c("deviceFilterListFlow", EmptyList.INSTANCE);
                    case 2:
                        return this.f29246b.f29248e.c("offsetFlow", 0);
                    case 3:
                        return this.f29246b.f29248e.c("selectCountFlow", 0);
                    default:
                        return this.f29246b.f29248e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i10 = 1;
        this.f29254m = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1630n f29246b;

            {
                this.f29246b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return this.f29246b.f29248e.c("typeListFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29246b.f29248e.c("deviceFilterListFlow", EmptyList.INSTANCE);
                    case 2:
                        return this.f29246b.f29248e.c("offsetFlow", 0);
                    case 3:
                        return this.f29246b.f29248e.c("selectCountFlow", 0);
                    default:
                        return this.f29246b.f29248e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i11 = 2;
        this.f29255n = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1630n f29246b;

            {
                this.f29246b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return this.f29246b.f29248e.c("typeListFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29246b.f29248e.c("deviceFilterListFlow", EmptyList.INSTANCE);
                    case 2:
                        return this.f29246b.f29248e.c("offsetFlow", 0);
                    case 3:
                        return this.f29246b.f29248e.c("selectCountFlow", 0);
                    default:
                        return this.f29246b.f29248e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i12 = 3;
        this.f29256o = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1630n f29246b;

            {
                this.f29246b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return this.f29246b.f29248e.c("typeListFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29246b.f29248e.c("deviceFilterListFlow", EmptyList.INSTANCE);
                    case 2:
                        return this.f29246b.f29248e.c("offsetFlow", 0);
                    case 3:
                        return this.f29246b.f29248e.c("selectCountFlow", 0);
                    default:
                        return this.f29246b.f29248e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i13 = 4;
        this.f29257p = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1630n f29246b;

            {
                this.f29246b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return this.f29246b.f29248e.c("typeListFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29246b.f29248e.c("deviceFilterListFlow", EmptyList.INSTANCE);
                    case 2:
                        return this.f29246b.f29248e.c("offsetFlow", 0);
                    case 3:
                        return this.f29246b.f29248e.c("selectCountFlow", 0);
                    default:
                        return this.f29246b.f29248e.c("pageTypeFlow", 1);
                }
            }
        });
        this.f29258q = 20;
    }

    public static Object v(C1630n c1630n, SuspendLambda suspendLambda) {
        return c1630n.u((List) ((T0) c1630n.f29254m.getValue()).getValue(), (List) ((T0) c1630n.f29253l.getValue()).getValue(), suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(DMFile dMFile, ContinuationImpl continuationImpl) {
        DataManagerVM$addDeviceInfo$3 dataManagerVM$addDeviceInfo$3;
        DMFile dMFile2;
        if (continuationImpl instanceof DataManagerVM$addDeviceInfo$3) {
            dataManagerVM$addDeviceInfo$3 = (DataManagerVM$addDeviceInfo$3) continuationImpl;
            int i3 = dataManagerVM$addDeviceInfo$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$addDeviceInfo$3.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$addDeviceInfo$3 = new DataManagerVM$addDeviceInfo$3(this, continuationImpl);
            }
        } else {
            dataManagerVM$addDeviceInfo$3 = new DataManagerVM$addDeviceInfo$3(this, continuationImpl);
        }
        Object objO = dataManagerVM$addDeviceInfo$3.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$addDeviceInfo$3.label;
        if (i10 == 0) {
            kotlin.f.b(objO);
            long deviceId = dMFile.getFile().getDeviceId();
            dataManagerVM$addDeviceInfo$3.L$0 = dMFile;
            dataManagerVM$addDeviceInfo$3.L$1 = dMFile;
            dataManagerVM$addDeviceInfo$3.label = 1;
            objO = o(deviceId, dataManagerVM$addDeviceInfo$3);
            if (objO == obj) {
                return obj;
            }
            dMFile2 = dMFile;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dMFile = (DMFile) dataManagerVM$addDeviceInfo$3.L$1;
            dMFile2 = (DMFile) dataManagerVM$addDeviceInfo$3.L$0;
            kotlin.f.b(objO);
        }
        dMFile.setDevice((p264v9.a) objO);
        return dMFile2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0068 -> B:21:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.util.List r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ugreen.iot.viewModel.DataManagerVM$addDeviceInfo$1
            if (r0 == 0) goto L13
            r0 = r7
            com.ugreen.iot.viewModel.DataManagerVM$addDeviceInfo$1 r0 = (com.ugreen.iot.viewModel.DataManagerVM$addDeviceInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.iot.viewModel.DataManagerVM$addDeviceInfo$1 r0 = new com.ugreen.iot.viewModel.DataManagerVM$addDeviceInfo$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$2
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.f.b(r7)
            goto L69
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.f.b(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            int r2 = kotlin.collections.u.h0(r6)
            r7.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
            r2 = r6
            r6 = r7
        L4d:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L70
            java.lang.Object r7 = r2.next()
            com.ugreen.db.room.base.model.datamanager.DMFile r7 = (com.ugreen.db.room.base.model.datamanager.DMFile) r7
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r7 = r5.l(r7, r0)
            if (r7 != r1) goto L68
            return r1
        L68:
            r4 = r6
        L69:
            com.ugreen.db.room.base.model.datamanager.DMFile r7 = (com.ugreen.db.room.base.model.datamanager.DMFile) r7
            r6.add(r7)
            r6 = r4
            goto L4d
        L70:
            java.util.List r6 = (java.util.List) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.C1630n.m(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object n(List list, Continuation continuation) throws Throwable {
        Object objN = kotlinx.coroutines.D.N(kotlinx.coroutines.L.f35055b, new DataManagerVM$deleteFile$2(list, this, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(long j, ContinuationImpl continuationImpl) {
        DataManagerVM$getDeviceById$1 dataManagerVM$getDeviceById$1;
        if (continuationImpl instanceof DataManagerVM$getDeviceById$1) {
            dataManagerVM$getDeviceById$1 = (DataManagerVM$getDeviceById$1) continuationImpl;
            int i3 = dataManagerVM$getDeviceById$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$getDeviceById$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$getDeviceById$1 = new DataManagerVM$getDeviceById$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$getDeviceById$1 = new DataManagerVM$getDeviceById$1(this, continuationImpl);
        }
        Object objP = dataManagerVM$getDeviceById$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$getDeviceById$1.label;
        if (i10 == 0) {
            kotlin.f.b(objP);
            dataManagerVM$getDeviceById$1.J$0 = j;
            dataManagerVM$getDeviceById$1.label = 1;
            objP = p(dataManagerVM$getDeviceById$1);
            if (objP == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = dataManagerVM$getDeviceById$1.J$0;
            kotlin.f.b(objP);
        }
        List list = this.j;
        Object obj2 = null;
        if (list == null) {
            kotlin.jvm.internal.h.n("deviceListFlow");
            throw null;
        }
        for (Object obj3 : list) {
            if (((p264v9.a) obj3).f37953a == j) {
                obj2 = obj3;
                break;
            }
        }
        return (p264v9.a) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(ContinuationImpl continuationImpl) {
        DataManagerVM$getDeviceFilterList$1 dataManagerVM$getDeviceFilterList$1;
        C1630n c1630n;
        if (continuationImpl instanceof DataManagerVM$getDeviceFilterList$1) {
            dataManagerVM$getDeviceFilterList$1 = (DataManagerVM$getDeviceFilterList$1) continuationImpl;
            int i3 = dataManagerVM$getDeviceFilterList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$getDeviceFilterList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$getDeviceFilterList$1 = new DataManagerVM$getDeviceFilterList$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$getDeviceFilterList$1 = new DataManagerVM$getDeviceFilterList$1(this, continuationImpl);
        }
        Object allEarAndUserChargeBaoDevices = dataManagerVM$getDeviceFilterList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$getDeviceFilterList$1.label;
        if (i10 == 0) {
            kotlin.f.b(allEarAndUserChargeBaoDevices);
            if (this.f29252i == null) {
                com.ugreen.db.room.base.db.e eVar = AppDatabase.Companion;
                DevicesDao devicesDao = com.ugreen.db.room.base.db.e.e(eVar, null, 3).devicesDao();
                dataManagerVM$getDeviceFilterList$1.L$0 = this;
                dataManagerVM$getDeviceFilterList$1.label = 1;
                eVar.getClass();
                allEarAndUserChargeBaoDevices = devicesDao.getAllEarAndUserChargeBaoDevices(AppDatabase.userId, dataManagerVM$getDeviceFilterList$1);
                if (allEarAndUserChargeBaoDevices == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c1630n = this;
            }
            return ((T0) this.f29254m.getValue()).getValue();
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c1630n = (C1630n) dataManagerVM$getDeviceFilterList$1.L$0;
        kotlin.f.b(allEarAndUserChargeBaoDevices);
        this.j = (List) allEarAndUserChargeBaoDevices;
        Iterable<p264v9.a> iterable = (Iterable) allEarAndUserChargeBaoDevices;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
        for (p264v9.a aVar : iterable) {
            arrayList.add(new r(String.valueOf(aVar.f37953a), 0, aVar.f37955d, true));
        }
        c1630n.f29252i = arrayList;
        ArrayList arrayList2 = this.f29252i;
        if (arrayList2 != null) {
            this.f29248e.d(arrayList2, "deviceFilterListFlow");
            return ((T0) this.f29254m.getValue()).getValue();
        }
        kotlin.jvm.internal.h.n("initDeviceFilterList");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.String r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ugreen.iot.viewModel.DataManagerVM$getFileById$1
            if (r0 == 0) goto L13
            r0 = r8
            com.ugreen.iot.viewModel.DataManagerVM$getFileById$1 r0 = (com.ugreen.iot.viewModel.DataManagerVM$getFileById$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.iot.viewModel.DataManagerVM$getFileById$1 r0 = new com.ugreen.iot.viewModel.DataManagerVM$getFileById$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            kotlin.f.b(r8)
            goto L58
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.f.b(r8)
            goto L4b
        L37:
            kotlin.f.b(r8)
            com.ugreen.db.room.base.db.DataManagerDB r8 = r6.f29249f
            if (r8 == 0) goto L5c
            com.ugreen.db.room.base.dao.datamanager.DMDao r8 = r8.dmDao()
            r0.label = r5
            java.lang.Object r8 = r8.getById(r7, r0)
            if (r8 != r1) goto L4b
            goto L57
        L4b:
            com.ugreen.db.room.base.model.datamanager.DMFile r8 = (com.ugreen.db.room.base.model.datamanager.DMFile) r8
            if (r8 == 0) goto L5b
            r0.label = r4
            java.lang.Object r8 = r6.l(r8, r0)
            if (r8 != r1) goto L58
        L57:
            return r1
        L58:
            com.ugreen.db.room.base.model.datamanager.DMFile r8 = (com.ugreen.db.room.base.model.datamanager.DMFile) r8
            return r8
        L5b:
            return r3
        L5c:
            java.lang.String r7 = "db"
            kotlin.jvm.internal.h.n(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.C1630n.q(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(ContinuationImpl continuationImpl) {
        DataManagerVM$getTypeFilterList$1 dataManagerVM$getTypeFilterList$1;
        C1630n c1630n;
        Object next;
        if (continuationImpl instanceof DataManagerVM$getTypeFilterList$1) {
            dataManagerVM$getTypeFilterList$1 = (DataManagerVM$getTypeFilterList$1) continuationImpl;
            int i3 = dataManagerVM$getTypeFilterList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$getTypeFilterList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$getTypeFilterList$1 = new DataManagerVM$getTypeFilterList$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$getTypeFilterList$1 = new DataManagerVM$getTypeFilterList$1(this, continuationImpl);
        }
        Object allRecordTypesAndFileExist = dataManagerVM$getTypeFilterList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$getTypeFilterList$1.label;
        if (i10 == 0) {
            kotlin.f.b(allRecordTypesAndFileExist);
            if (this.k == null) {
                DMDao dmDao = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7).dmDao();
                dataManagerVM$getTypeFilterList$1.L$0 = this;
                dataManagerVM$getTypeFilterList$1.label = 1;
                allRecordTypesAndFileExist = dmDao.getAllRecordTypesAndFileExist(dataManagerVM$getTypeFilterList$1);
                if (allRecordTypesAndFileExist == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c1630n = this;
            }
            return ((T0) this.f29253l.getValue()).getValue();
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c1630n = (C1630n) dataManagerVM$getTypeFilterList$1.L$0;
        kotlin.f.b(allRecordTypesAndFileExist);
        ArrayList<Pair> arrayList = new ArrayList();
        for (p281x9.w wVar : (Iterable) allRecordTypesAndFileExist) {
            Iterator it = this.f29251h.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((List) ((Pair) next).getSecond()).contains(wVar));
            Pair pair = (Pair) next;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        for (Pair pair2 : arrayList) {
            arrayList2.add(new C1641z(((Number) pair2.getFirst()).intValue(), "", "", (List) pair2.getSecond(), true));
        }
        c1630n.k = arrayList2;
        ArrayList arrayList3 = this.k;
        if (arrayList3 != null) {
            this.f29248e.d(arrayList3, "typeListFlow");
            return ((T0) this.f29253l.getValue()).getValue();
        }
        kotlin.jvm.internal.h.n("initTypeList");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object s(List list, List list2, int i3, ContinuationImpl continuationImpl) {
        DataManagerVM$loadData$1 dataManagerVM$loadData$1;
        C1630n c1630n;
        if (continuationImpl instanceof DataManagerVM$loadData$1) {
            dataManagerVM$loadData$1 = (DataManagerVM$loadData$1) continuationImpl;
            int i10 = dataManagerVM$loadData$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$loadData$1.label = i10 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$loadData$1 = new DataManagerVM$loadData$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$loadData$1 = new DataManagerVM$loadData$1(this, continuationImpl);
        }
        DataManagerVM$loadData$1 dataManagerVM$loadData$2 = dataManagerVM$loadData$1;
        Object byTypesAndDevices = dataManagerVM$loadData$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dataManagerVM$loadData$2.label;
        if (i11 == 0) {
            kotlin.f.b(byTypesAndDevices);
            DataManagerDB dataManagerDB = this.f29249f;
            if (dataManagerDB == null) {
                kotlin.jvm.internal.h.n("db");
                throw null;
            }
            DMDao dmDao = dataManagerDB.dmDao();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((C1641z) obj).f29293d) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                kotlin.collections.y.l0(((C1641z) it.next()).c, arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((r) obj2).f29263d) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(arrayList3));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((r) it2.next()).f29261a);
            }
            dataManagerVM$loadData$2.L$0 = this;
            dataManagerVM$loadData$2.label = 1;
            List listB0 = kotlin.collections.t.b0(p281x9.m.f38447d, p281x9.m.c);
            ArrayList arrayList5 = new ArrayList(kotlin.collections.u.h0(listB0));
            Iterator it3 = listB0.iterator();
            while (it3.hasNext()) {
                arrayList5.add(Integer.valueOf(((p281x9.o) it3.next()).f38449a));
            }
            byTypesAndDevices = dmDao.getByTypesAndDevices(arrayList2, arrayList4, i3, 20, arrayList5, dataManagerVM$loadData$2);
            if (byTypesAndDevices != coroutineSingletons) {
                c1630n = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byTypesAndDevices);
            return byTypesAndDevices;
        }
        c1630n = (C1630n) dataManagerVM$loadData$2.L$0;
        kotlin.f.b(byTypesAndDevices);
        dataManagerVM$loadData$2.L$0 = null;
        dataManagerVM$loadData$2.label = 2;
        Object objM = c1630n.m((List) byTypesAndDevices, dataManagerVM$loadData$2);
        return objM == coroutineSingletons ? coroutineSingletons : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(List list, List list2, ContinuationImpl continuationImpl) {
        DataManagerVM$loadMore$1 dataManagerVM$loadMore$1;
        if (continuationImpl instanceof DataManagerVM$loadMore$1) {
            dataManagerVM$loadMore$1 = (DataManagerVM$loadMore$1) continuationImpl;
            int i3 = dataManagerVM$loadMore$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$loadMore$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$loadMore$1 = new DataManagerVM$loadMore$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$loadMore$1 = new DataManagerVM$loadMore$1(this, continuationImpl);
        }
        Object objS = dataManagerVM$loadMore$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$loadMore$1.label;
        Lazy lazy = this.f29255n;
        if (i10 == 0) {
            kotlin.f.b(objS);
            dataManagerVM$loadMore$1.label = 1;
            objS = s(list, list2, ((Number) ((T0) lazy.getValue()).getValue()).intValue(), dataManagerVM$loadMore$1);
            if (objS == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objS);
        }
        this.f29248e.d(Integer.valueOf(((List) objS).size() + ((Number) ((T0) lazy.getValue()).getValue()).intValue()), "offsetFlow");
        return objS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(List list, List list2, ContinuationImpl continuationImpl) {
        DataManagerVM$refresh$1 dataManagerVM$refresh$1;
        if (continuationImpl instanceof DataManagerVM$refresh$1) {
            dataManagerVM$refresh$1 = (DataManagerVM$refresh$1) continuationImpl;
            int i3 = dataManagerVM$refresh$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataManagerVM$refresh$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dataManagerVM$refresh$1 = new DataManagerVM$refresh$1(this, continuationImpl);
            }
        } else {
            dataManagerVM$refresh$1 = new DataManagerVM$refresh$1(this, continuationImpl);
        }
        Object objS = dataManagerVM$refresh$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = dataManagerVM$refresh$1.label;
        if (i10 == 0) {
            kotlin.f.b(objS);
            dataManagerVM$refresh$1.label = 1;
            objS = s(list, list2, 0, dataManagerVM$refresh$1);
            if (objS == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objS);
        }
        this.f29248e.d(Integer.valueOf(((List) objS).size()), "offsetFlow");
        return objS;
    }

    public final Object w(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.D.N(kotlinx.coroutines.L.f35055b, new DataManagerVM$updateFileName$2(this, str2, str, null), continuation);
    }
}
