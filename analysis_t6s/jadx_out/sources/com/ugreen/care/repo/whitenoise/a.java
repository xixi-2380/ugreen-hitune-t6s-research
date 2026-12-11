package com.ugreen.care.repo.whitenoise;

import G1.b;
import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import p063e9.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27540a;

    public a(ReactApplicationContext reactApplicationContext) {
        Context applicationContext = reactApplicationContext.getApplicationContext();
        h.f(applicationContext, "getApplicationContext(...)");
        this.f27540a = applicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(String str, ContinuationImpl continuationImpl) {
        WhiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1 whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1;
        if (continuationImpl instanceof WhiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1) {
            whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1 = (WhiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1) continuationImpl;
            int i3 = whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1 = new WhiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1(this, continuationImpl);
            }
        } else {
            whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1 = new WhiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1(this, continuationImpl);
        }
        Object downloaded = whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1.label;
        if (i10 == 0) {
            f.b(downloaded);
            b bVarC = c(str);
            whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1.label = 1;
            downloaded = ((WhiteNoiseDao) bVarC.f2102b).getDownloaded(whiteNoiseRepositoryImpl$getDownloadWhiteNoiseList$1);
            if (downloaded == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(downloaded);
        }
        Iterable iterable = (Iterable) downloaded;
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(R5.a.Z((p293y9.b) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = ((c) obj).f30274l;
            if (str2 != null && !q.N0(str2)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(String str, ContinuationImpl continuationImpl) {
        WhiteNoiseRepositoryImpl$getWhiteNoiseList$1 whiteNoiseRepositoryImpl$getWhiteNoiseList$1;
        if (continuationImpl instanceof WhiteNoiseRepositoryImpl$getWhiteNoiseList$1) {
            whiteNoiseRepositoryImpl$getWhiteNoiseList$1 = (WhiteNoiseRepositoryImpl$getWhiteNoiseList$1) continuationImpl;
            int i3 = whiteNoiseRepositoryImpl$getWhiteNoiseList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                whiteNoiseRepositoryImpl$getWhiteNoiseList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                whiteNoiseRepositoryImpl$getWhiteNoiseList$1 = new WhiteNoiseRepositoryImpl$getWhiteNoiseList$1(this, continuationImpl);
            }
        } else {
            whiteNoiseRepositoryImpl$getWhiteNoiseList$1 = new WhiteNoiseRepositoryImpl$getWhiteNoiseList$1(this, continuationImpl);
        }
        Object all = whiteNoiseRepositoryImpl$getWhiteNoiseList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = whiteNoiseRepositoryImpl$getWhiteNoiseList$1.label;
        if (i10 == 0) {
            f.b(all);
            b bVarC = c(str);
            whiteNoiseRepositoryImpl$getWhiteNoiseList$1.label = 1;
            all = ((WhiteNoiseDao) bVarC.f2102b).getAll(whiteNoiseRepositoryImpl$getWhiteNoiseList$1);
            if (all == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(all);
        }
        Iterable iterable = (Iterable) all;
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(R5.a.Z((p293y9.b) it.next()));
        }
        return arrayList;
    }

    public final b c(String str) {
        AppDatabase.Companion.getClass();
        return new b(e.g(this.f27540a, str).whiteNoiseDao());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1 whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1;
        if (continuationImpl instanceof WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1) {
            whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1 = (WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1) continuationImpl;
            int i3 = whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1.label = i3 - Integer.MIN_VALUE;
            } else {
                whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1 = new WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1(this, continuationImpl);
            }
        } else {
            whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1 = new WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1(this, continuationImpl);
        }
        WhiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1 whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$2 = whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$1;
        Object objUpdateAudioPath = whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$2.label;
        if (i10 == 0) {
            f.b(objUpdateAudioPath);
            b bVarC = c(str);
            whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$2.label = 1;
            objUpdateAudioPath = ((WhiteNoiseDao) bVarC.f2102b).updateAudioPath(str2, str3, System.currentTimeMillis(), whiteNoiseRepositoryImpl$setWhiteNoiseDownloaded$2);
            if (objUpdateAudioPath == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objUpdateAudioPath);
        }
        return Boolean.valueOf(((Number) objUpdateAudioPath).intValue() > 0);
    }
}
