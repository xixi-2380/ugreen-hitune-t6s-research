package io.mimi.sdk.testflow.hte;

import android.media.AudioManager;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f32110d = {k.f33897a.h(new PropertyReference1Impl(h.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f32112b;
    public Integer c;

    public h(boolean z10, P p3) {
        this.f32111a = z10;
        this.f32112b = p3;
        p031c5.e eVar = Qa.b.f4319b;
    }

    public final Qa.b a() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f32110d[0]);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(Wa.a aVar, ContinuationImpl continuationImpl) throws Throwable {
        HtApplicatorSequenceExecutor$performHtEndSequence$1 htApplicatorSequenceExecutor$performHtEndSequence$1;
        h hVar;
        Integer num;
        Integer num2;
        if (continuationImpl instanceof HtApplicatorSequenceExecutor$performHtEndSequence$1) {
            htApplicatorSequenceExecutor$performHtEndSequence$1 = (HtApplicatorSequenceExecutor$performHtEndSequence$1) continuationImpl;
            int i3 = htApplicatorSequenceExecutor$performHtEndSequence$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                htApplicatorSequenceExecutor$performHtEndSequence$1.label = i3 - Integer.MIN_VALUE;
            } else {
                htApplicatorSequenceExecutor$performHtEndSequence$1 = new HtApplicatorSequenceExecutor$performHtEndSequence$1(this, continuationImpl);
            }
        } else {
            htApplicatorSequenceExecutor$performHtEndSequence$1 = new HtApplicatorSequenceExecutor$performHtEndSequence$1(this, continuationImpl);
        }
        Object objInvoke = htApplicatorSequenceExecutor$performHtEndSequence$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = htApplicatorSequenceExecutor$performHtEndSequence$1.label;
        if (i10 == 0) {
            kotlin.f.b(objInvoke);
            try {
                try {
                    if (((AudioManager) ((Y) this.f32112b.f20693b).f26121b).isVolumeFixed()) {
                        throw new IllegalStateException("Volume is fixed");
                    }
                    try {
                        p031c5.e.t(a().f4320a, 4, "End - Is absolute volume supported: " + this.f32111a, null);
                        Function1 function1 = aVar.c;
                        htApplicatorSequenceExecutor$performHtEndSequence$1.L$0 = this;
                        htApplicatorSequenceExecutor$performHtEndSequence$1.label = 1;
                        objInvoke = function1.invoke(htApplicatorSequenceExecutor$performHtEndSequence$1);
                        if (objInvoke == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        hVar = this;
                    } catch (Exception e10) {
                        e = e10;
                        e = e;
                        hVar = this;
                        hVar.a().b("Error while performing HT_END", e);
                        Object objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(e));
                        if (!hVar.f32111a) {
                            p031c5.e.t(hVar.a().f4320a, 4, "Absolute volume is not supported. Trying to restore original volume.", null);
                            num2 = hVar.c;
                            if (num2 == null) {
                                p031c5.e.t(hVar.a().f4320a, 5, "Original volume is not available", null);
                            } else {
                                hVar.f32112b.j(num2.intValue());
                                p031c5.e.t(hVar.a().f4320a, 4, "Restored original volume", null);
                            }
                        }
                        return objM708constructorimpl;
                    } catch (Throwable th) {
                        th = th;
                        th = th;
                        hVar = this;
                        if (!hVar.f32111a) {
                            p031c5.e.t(hVar.a().f4320a, 4, "Absolute volume is not supported. Trying to restore original volume.", null);
                            num = hVar.c;
                            if (num == null) {
                                p031c5.e.t(hVar.a().f4320a, 5, "Original volume is not available", null);
                            } else {
                                hVar.f32112b.j(num.intValue());
                                p031c5.e.t(hVar.a().f4320a, 4, "Restored original volume", null);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e12) {
                e = e12;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) htApplicatorSequenceExecutor$performHtEndSequence$1.L$0;
            try {
                try {
                    kotlin.f.b(objInvoke);
                } catch (Exception e13) {
                    e = e13;
                    hVar.a().b("Error while performing HT_END", e);
                    Object objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(e));
                    if (!hVar.f32111a) {
                        p031c5.e.t(hVar.a().f4320a, 4, "Absolute volume is not supported. Trying to restore original volume.", null);
                        num2 = hVar.c;
                        if (num2 == null) {
                            p031c5.e.t(hVar.a().f4320a, 5, "Original volume is not available", null);
                        } else {
                            hVar.f32112b.j(num2.intValue());
                            p031c5.e.t(hVar.a().f4320a, 4, "Restored original volume", null);
                        }
                    }
                    return objM708constructorimpl2;
                }
            } catch (Throwable th4) {
                th = th4;
                if (!hVar.f32111a) {
                    p031c5.e.t(hVar.a().f4320a, 4, "Absolute volume is not supported. Trying to restore original volume.", null);
                    num = hVar.c;
                    if (num == null) {
                        p031c5.e.t(hVar.a().f4320a, 5, "Original volume is not available", null);
                    } else {
                        hVar.f32112b.j(num.intValue());
                        p031c5.e.t(hVar.a().f4320a, 4, "Restored original volume", null);
                    }
                }
                throw th;
            }
        }
        Wa.d dVar = (Wa.d) objInvoke;
        p031c5.e.t(hVar.a().f4320a, 4, "End response: " + dVar, null);
        Object objM708constructorimpl3 = Result.m708constructorimpl(dVar);
        if (!hVar.f32111a) {
            p031c5.e.t(hVar.a().f4320a, 4, "Absolute volume is not supported. Trying to restore original volume.", null);
            Integer num3 = hVar.c;
            if (num3 == null) {
                p031c5.e.t(hVar.a().f4320a, 5, "Original volume is not available", null);
                return objM708constructorimpl3;
            }
            hVar.f32112b.j(num3.intValue());
            p031c5.e.t(hVar.a().f4320a, 4, "Restored original volume", null);
        }
        return objM708constructorimpl3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Wa.a aVar, ContinuationImpl continuationImpl) {
        HtApplicatorSequenceExecutor$performHtStartSequence$1 htApplicatorSequenceExecutor$performHtStartSequence$1;
        h hVar;
        if (continuationImpl instanceof HtApplicatorSequenceExecutor$performHtStartSequence$1) {
            htApplicatorSequenceExecutor$performHtStartSequence$1 = (HtApplicatorSequenceExecutor$performHtStartSequence$1) continuationImpl;
            int i3 = htApplicatorSequenceExecutor$performHtStartSequence$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                htApplicatorSequenceExecutor$performHtStartSequence$1.label = i3 - Integer.MIN_VALUE;
            } else {
                htApplicatorSequenceExecutor$performHtStartSequence$1 = new HtApplicatorSequenceExecutor$performHtStartSequence$1(this, continuationImpl);
            }
        } else {
            htApplicatorSequenceExecutor$performHtStartSequence$1 = new HtApplicatorSequenceExecutor$performHtStartSequence$1(this, continuationImpl);
        }
        Object objInvoke = htApplicatorSequenceExecutor$performHtStartSequence$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = htApplicatorSequenceExecutor$performHtStartSequence$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                if (((AudioManager) ((Y) this.f32112b.f20693b).f26121b).isVolumeFixed()) {
                    throw new IllegalStateException("Volume is fixed");
                }
                p031c5.e.t(a().f4320a, 4, "Start - Is absolute volume supported: " + this.f32111a, null);
                Function1 function1 = aVar.f5574b;
                htApplicatorSequenceExecutor$performHtStartSequence$1.L$0 = this;
                htApplicatorSequenceExecutor$performHtStartSequence$1.label = 1;
                objInvoke = function1.invoke(htApplicatorSequenceExecutor$performHtStartSequence$1);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hVar = this;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (h) htApplicatorSequenceExecutor$performHtStartSequence$1.L$0;
                kotlin.f.b(objInvoke);
            }
            Wa.e eVar = (Wa.e) objInvoke;
            Qa.b bVarA = hVar.a();
            P p3 = hVar.f32112b;
            p031c5.e.t(bVarA.f4320a, 4, "Start response: " + eVar, null);
            if (!hVar.f32111a) {
                p031c5.e.t(hVar.a().f4320a, 5, "Absolute volume is not supported", null);
                hVar.c = new Integer(((Y) p3.f20693b).d());
                p031c5.e.t(hVar.a().f4320a, 5, "Setting phone volume to max.", null);
                Y y6 = (Y) p3.f20693b;
                y6.i(y6.e());
            }
            return Result.m708constructorimpl(eVar);
        } catch (Throwable th) {
            return Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
