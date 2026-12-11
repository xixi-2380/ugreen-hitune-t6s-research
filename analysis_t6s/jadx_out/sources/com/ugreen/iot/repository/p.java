package com.ugreen.iot.repository;

import com.ugreen.data.HttpResult;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        HomeRepository$banner$1 homeRepository$banner$1;
        if (continuationImpl instanceof HomeRepository$banner$1) {
            homeRepository$banner$1 = (HomeRepository$banner$1) continuationImpl;
            int i3 = homeRepository$banner$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$banner$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$banner$1 = new HomeRepository$banner$1(this, continuationImpl);
            }
        } else {
            homeRepository$banner$1 = new HomeRepository$banner$1(this, continuationImpl);
        }
        Object objR = homeRepository$banner$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$banner$1.label;
        if (i10 == 0) {
            kotlin.f.b(objR);
            homeRepository$banner$1.label = 1;
            objR = com.ugreen.net.b.r(str, homeRepository$banner$1);
            if (objR == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objR);
        }
        HttpResult httpResult = (HttpResult) objR;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        HomeRepository$contentDetail$1 homeRepository$contentDetail$1;
        if (continuationImpl instanceof HomeRepository$contentDetail$1) {
            homeRepository$contentDetail$1 = (HomeRepository$contentDetail$1) continuationImpl;
            int i3 = homeRepository$contentDetail$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$contentDetail$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$contentDetail$1 = new HomeRepository$contentDetail$1(this, continuationImpl);
            }
        } else {
            homeRepository$contentDetail$1 = new HomeRepository$contentDetail$1(this, continuationImpl);
        }
        Object objR = homeRepository$contentDetail$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$contentDetail$1.label;
        if (i10 == 0) {
            kotlin.f.b(objR);
            homeRepository$contentDetail$1.label = 1;
            objR = com.ugreen.net.b.r(str, homeRepository$contentDetail$1);
            if (objR == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objR);
        }
        HttpResult httpResult = (HttpResult) objR;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        HomeRepository$envInfo$1 homeRepository$envInfo$1;
        if (continuationImpl instanceof HomeRepository$envInfo$1) {
            homeRepository$envInfo$1 = (HomeRepository$envInfo$1) continuationImpl;
            int i3 = homeRepository$envInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$envInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$envInfo$1 = new HomeRepository$envInfo$1(this, continuationImpl);
            }
        } else {
            homeRepository$envInfo$1 = new HomeRepository$envInfo$1(this, continuationImpl);
        }
        Object objT = homeRepository$envInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$envInfo$1.label;
        if (i10 == 0) {
            kotlin.f.b(objT);
            homeRepository$envInfo$1.label = 1;
            objT = com.ugreen.net.b.t(homeRepository$envInfo$1);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objT);
        }
        HttpResult httpResult = (HttpResult) objT;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        HomeRepository$getUserInfo$1 homeRepository$getUserInfo$1;
        if (continuationImpl instanceof HomeRepository$getUserInfo$1) {
            homeRepository$getUserInfo$1 = (HomeRepository$getUserInfo$1) continuationImpl;
            int i3 = homeRepository$getUserInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$getUserInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$getUserInfo$1 = new HomeRepository$getUserInfo$1(this, continuationImpl);
            }
        } else {
            homeRepository$getUserInfo$1 = new HomeRepository$getUserInfo$1(this, continuationImpl);
        }
        Object objL = homeRepository$getUserInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$getUserInfo$1.label;
        if (i10 == 0) {
            kotlin.f.b(objL);
            homeRepository$getUserInfo$1.label = 1;
            objL = com.ugreen.net.b.L(homeRepository$getUserInfo$1);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objL);
        }
        HttpResult httpResult = (HttpResult) objL;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        HomeRepository$queryMergeExpiry$1 homeRepository$queryMergeExpiry$1;
        if (continuationImpl instanceof HomeRepository$queryMergeExpiry$1) {
            homeRepository$queryMergeExpiry$1 = (HomeRepository$queryMergeExpiry$1) continuationImpl;
            int i3 = homeRepository$queryMergeExpiry$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$queryMergeExpiry$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$queryMergeExpiry$1 = new HomeRepository$queryMergeExpiry$1(this, continuationImpl);
            }
        } else {
            homeRepository$queryMergeExpiry$1 = new HomeRepository$queryMergeExpiry$1(this, continuationImpl);
        }
        Object objU = homeRepository$queryMergeExpiry$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$queryMergeExpiry$1.label;
        if (i10 == 0) {
            kotlin.f.b(objU);
            homeRepository$queryMergeExpiry$1.label = 1;
            objU = com.ugreen.net.b.U(homeRepository$queryMergeExpiry$1);
            if (objU == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objU);
        }
        HttpResult httpResult = (HttpResult) objU;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Map map, ContinuationImpl continuationImpl) {
        HomeRepository$versionCheckUpgrade$1 homeRepository$versionCheckUpgrade$1;
        if (continuationImpl instanceof HomeRepository$versionCheckUpgrade$1) {
            homeRepository$versionCheckUpgrade$1 = (HomeRepository$versionCheckUpgrade$1) continuationImpl;
            int i3 = homeRepository$versionCheckUpgrade$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeRepository$versionCheckUpgrade$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeRepository$versionCheckUpgrade$1 = new HomeRepository$versionCheckUpgrade$1(this, continuationImpl);
            }
        } else {
            homeRepository$versionCheckUpgrade$1 = new HomeRepository$versionCheckUpgrade$1(this, continuationImpl);
        }
        Object objK0 = homeRepository$versionCheckUpgrade$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$versionCheckUpgrade$1.label;
        if (i10 == 0) {
            kotlin.f.b(objK0);
            homeRepository$versionCheckUpgrade$1.label = 1;
            objK0 = com.ugreen.net.b.k0(map, homeRepository$versionCheckUpgrade$1);
            if (objK0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objK0);
        }
        HttpResult httpResult = (HttpResult) objK0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
