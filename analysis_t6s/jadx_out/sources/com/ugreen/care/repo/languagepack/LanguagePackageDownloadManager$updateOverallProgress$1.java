package com.ugreen.care.repo.languagepack;

import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.common.l;
import com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao;
import com.ugreen.rnmodule.ear.controller.w;
import com.ugreen.rnmodule.ear.controller.x;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p281x9.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$updateOverallProgress$1", f = "LanguagePackageDownloadManager.kt", l = {1096, 1101, 1102, 1104, 1105}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$updateOverallProgress$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $softwarePackageSerialNo;
    final /* synthetic */ int $totalCount;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$updateOverallProgress$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$updateOverallProgress$1$1", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $currentDownloaded;
        final /* synthetic */ long $dbResourceTotalSize;
        final /* synthetic */ int $progress;
        final /* synthetic */ String $softwarePackageSerialNo;
        final /* synthetic */ int $totalCount;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, String str, int i3, long j, long j2, int i10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
            this.$softwarePackageSerialNo = str;
            this.$progress = i3;
            this.$currentDownloaded = j;
            this.$dbResourceTotalSize = j2;
            this.$totalCount = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$softwarePackageSerialNo, this.$progress, this.$currentDownloaded, this.$dbResourceTotalSize, this.$totalCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            w wVar = this.this$0.f27532e;
            if (wVar != null) {
                String softwarePackageSerialNo = this.$softwarePackageSerialNo;
                int i3 = this.$progress;
                h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
                x xVar = wVar.f29575a;
                ConcurrentHashMap concurrentHashMap = xVar.f29583f;
                ConcurrentHashMap concurrentHashMap2 = xVar.f29582e;
                Integer num = (Integer) concurrentHashMap.get(softwarePackageSerialNo);
                int iIntValue = num != null ? num.intValue() : 0;
                int iMax = Math.max(i3, iIntValue);
                D1.e eVar = xVar.f29581d;
                eVar.getClass();
                ((ConcurrentHashMap) eVar.c).put(softwarePackageSerialNo, Integer.valueOf(iMax));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l3 = (Long) concurrentHashMap2.get(softwarePackageSerialNo);
                long jLongValue = l3 != null ? l3.longValue() : 0L;
                if (iMax > iIntValue && (iMax >= 100 || jCurrentTimeMillis - jLongValue >= 5000)) {
                    concurrentHashMap2.put(softwarePackageSerialNo, Long.valueOf(jCurrentTimeMillis));
                    xVar.f29583f.put(softwarePackageSerialNo, Integer.valueOf(iMax));
                    x.h("onOverallProgress: softwarePackageSerialNo=" + softwarePackageSerialNo + ", finalProgress=" + iMax + "% (progress=" + i3 + "%, lastSentProgress=" + iIntValue + ")");
                    x.d(wVar.f29575a, softwarePackageSerialNo, wVar.f29576b.getName(), iMax, wVar.c, wVar.f29577d, k.c, "onOverallProgress");
                }
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$updateOverallProgress$1(e eVar, String str, int i3, Continuation<? super LanguagePackageDownloadManager$updateOverallProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$softwarePackageSerialNo = str;
        this.$totalCount = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new LanguagePackageDownloadManager$updateOverallProgress$1(this.this$0, this.$softwarePackageSerialNo, this.$totalCount, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ae A[PHI: r0 r9
  0x00ae: PHI (r0v13 java.lang.Object) = (r0v12 java.lang.Object), (r0v32 java.lang.Object) binds: [B:31:0x00ab, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r9v5 long) = (r9v4 long), (r9v6 long) binds: [B:31:0x00ab, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x010d A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00ae, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object bySoftwarePackageSerialNo;
        Long l3;
        Object downloadingTotalSizeByPackId;
        long jLongValue;
        Object resourceTotalSizeByPackId;
        long jLongValue2;
        LanguageSoftwarePackDao languageSoftwarePackDao;
        String str;
        int i3;
        int i10;
        long j;
        long j2;
        kotlinx.coroutines.android.d dVar;
        AnonymousClass1 anonymousClass1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.label;
        m mVar = m.f33901a;
        if (i11 == 0) {
            kotlin.f.b(obj);
            LanguageSoftwarePackDao languageSoftwarePackDao2 = this.this$0.f27529a;
            String str2 = this.$softwarePackageSerialNo;
            this.label = 1;
            bySoftwarePackageSerialNo = languageSoftwarePackDao2.getBySoftwarePackageSerialNo(str2, this);
            if (bySoftwarePackageSerialNo != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            kotlin.f.b(obj);
            bySoftwarePackageSerialNo = obj;
        } else {
            if (i11 == 2) {
                l3 = (Long) this.L$0;
                kotlin.f.b(obj);
                downloadingTotalSizeByPackId = obj;
                jLongValue = ((Number) downloadingTotalSizeByPackId).longValue();
                LanguageResourceRefDao languageResourceRefDao = this.this$0.c;
                long jLongValue3 = l3.longValue();
                this.L$0 = null;
                this.J$0 = jLongValue;
                this.label = 3;
                resourceTotalSizeByPackId = languageResourceRefDao.getResourceTotalSizeByPackId(jLongValue3, this);
                if (resourceTotalSizeByPackId != coroutineSingletons) {
                    jLongValue2 = ((Number) resourceTotalSizeByPackId).longValue();
                    e eVar = this.this$0;
                    ConcurrentHashMap.KeySetView keySetView = e.f27528h;
                    eVar.getClass();
                    if (jLongValue2 > 0) {
                    }
                    languageSoftwarePackDao = this.this$0.f27529a;
                    str = this.$softwarePackageSerialNo;
                    this.J$0 = jLongValue;
                    this.J$1 = jLongValue2;
                    this.I$0 = iP;
                    this.label = 4;
                    i3 = iP;
                    if (languageSoftwarePackDao.updateProgress(str, i3, System.currentTimeMillis(), this) != coroutineSingletons) {
                        i10 = i3;
                        j = jLongValue;
                        j2 = jLongValue2;
                    }
                }
                return coroutineSingletons;
            }
            if (i11 == 3) {
                long j3 = this.J$0;
                kotlin.f.b(obj);
                jLongValue = j3;
                resourceTotalSizeByPackId = obj;
                jLongValue2 = ((Number) resourceTotalSizeByPackId).longValue();
                e eVar2 = this.this$0;
                ConcurrentHashMap.KeySetView keySetView2 = e.f27528h;
                eVar2.getClass();
                int iP = jLongValue2 > 0 ? p000a.a.p((int) ((jLongValue / jLongValue2) * 100), 0, 100) : 0;
                languageSoftwarePackDao = this.this$0.f27529a;
                str = this.$softwarePackageSerialNo;
                this.J$0 = jLongValue;
                this.J$1 = jLongValue2;
                this.I$0 = iP;
                this.label = 4;
                i3 = iP;
                if (languageSoftwarePackDao.updateProgress(str, i3, System.currentTimeMillis(), this) != coroutineSingletons) {
                    i10 = i3;
                    j = jLongValue;
                    j2 = jLongValue2;
                }
                return coroutineSingletons;
            }
            if (i11 != 4) {
                if (i11 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            int i12 = this.I$0;
            long j9 = this.J$1;
            long j10 = this.J$0;
            kotlin.f.b(obj);
            i10 = i12;
            j2 = j9;
            j = j10;
        }
        Zc.e eVar3 = L.f35054a;
        dVar = kotlinx.coroutines.internal.m.f35302a;
        anonymousClass1 = new AnonymousClass1(this.this$0, this.$softwarePackageSerialNo, i10, j, j2, this.$totalCount, null);
        this.label = 5;
        if (D.N(dVar, anonymousClass1, this) != coroutineSingletons) {
            return coroutineSingletons;
        }
        return mVar;
        w9.c cVar = (w9.c) bySoftwarePackageSerialNo;
        l3 = cVar != null ? new Long(cVar.f38221a) : null;
        if (l3 == null) {
            boolean z10 = l.f27667a;
            AbstractC1141j.z("updateOverallProgress: packId is null, softwarePackageSerialNo: ", this.$softwarePackageSerialNo, "LanguagePackDownload");
            return mVar;
        }
        LanguageResourceRefDao languageResourceRefDao2 = this.this$0.c;
        long jLongValue4 = l3.longValue();
        this.L$0 = l3;
        this.label = 2;
        downloadingTotalSizeByPackId = languageResourceRefDao2.getDownloadingTotalSizeByPackId(jLongValue4, this);
        if (downloadingTotalSizeByPackId != coroutineSingletons) {
            jLongValue = ((Number) downloadingTotalSizeByPackId).longValue();
            LanguageResourceRefDao languageResourceRefDao3 = this.this$0.c;
            long jLongValue5 = l3.longValue();
            this.L$0 = null;
            this.J$0 = jLongValue;
            this.label = 3;
            resourceTotalSizeByPackId = languageResourceRefDao3.getResourceTotalSizeByPackId(jLongValue5, this);
            if (resourceTotalSizeByPackId != coroutineSingletons) {
                jLongValue2 = ((Number) resourceTotalSizeByPackId).longValue();
                e eVar4 = this.this$0;
                ConcurrentHashMap.KeySetView keySetView3 = e.f27528h;
                eVar4.getClass();
                if (jLongValue2 > 0) {
                }
                languageSoftwarePackDao = this.this$0.f27529a;
                str = this.$softwarePackageSerialNo;
                this.J$0 = jLongValue;
                this.J$1 = jLongValue2;
                this.I$0 = iP;
                this.label = 4;
                i3 = iP;
                if (languageSoftwarePackDao.updateProgress(str, i3, System.currentTimeMillis(), this) != coroutineSingletons) {
                    i10 = i3;
                    j = jLongValue;
                    j2 = jLongValue2;
                    Zc.e eVar5 = L.f35054a;
                    dVar = kotlinx.coroutines.internal.m.f35302a;
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$softwarePackageSerialNo, i10, j, j2, this.$totalCount, null);
                    this.label = 5;
                    if (D.N(dVar, anonymousClass1, this) != coroutineSingletons) {
                        return mVar;
                    }
                }
            }
        }
        return coroutineSingletons;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LanguagePackageDownloadManager$updateOverallProgress$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
