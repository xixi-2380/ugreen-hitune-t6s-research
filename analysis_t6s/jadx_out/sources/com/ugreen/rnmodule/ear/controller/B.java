package com.ugreen.rnmodule.ear.controller;

import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.db.room.base.dao.whitenoise.WhiteNoiseDao;
import com.ugreen.rnmodule.ear.model.ApiNoiseImageItem;
import com.ugreen.rnmodule.ear.model.ApiNoiseLanguageItem;
import com.ugreen.rnmodule.ear.model.ApiWhiteNoiseDto;
import com.ugreen.rnmodule.ear.model.WhiteNoiseItemDownloadData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.care.repo.whitenoise.a f29514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DeviceEventManagerModule.RCTDeviceEventEmitter f29515b;

    public B(com.ugreen.care.repo.whitenoise.a aVar) {
        this.f29514a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(String str, ContinuationImpl continuationImpl) {
        UGRNWhiteNoiseController$getDownloadWhiteNoiseList$1 uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1;
        if (continuationImpl instanceof UGRNWhiteNoiseController$getDownloadWhiteNoiseList$1) {
            uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1 = (UGRNWhiteNoiseController$getDownloadWhiteNoiseList$1) continuationImpl;
            int i3 = uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1 = new UGRNWhiteNoiseController$getDownloadWhiteNoiseList$1(this, continuationImpl);
            }
        } else {
            uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1 = new UGRNWhiteNoiseController$getDownloadWhiteNoiseList$1(this, continuationImpl);
        }
        Object objA = uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1.label = 1;
            objA = this.f29514a.a(str, uGRNWhiteNoiseController$getDownloadWhiteNoiseList$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objA);
        }
        List<p063e9.c> list = (List) objA;
        kotlin.jvm.internal.h.g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (p063e9.c cVar : list) {
            kotlin.jvm.internal.h.g(cVar, "<this>");
            String str2 = cVar.f30274l;
            WhiteNoiseItemDownloadData whiteNoiseItemDownloadData = (str2 == null || kotlin.text.q.N0(str2)) ? null : new WhiteNoiseItemDownloadData(R5.a.U(cVar), str2);
            if (whiteNoiseItemDownloadData != null) {
                arrayList.add(whiteNoiseItemDownloadData);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(String str, ContinuationImpl continuationImpl) {
        UGRNWhiteNoiseController$getWhiteNoiseList$1 uGRNWhiteNoiseController$getWhiteNoiseList$1;
        if (continuationImpl instanceof UGRNWhiteNoiseController$getWhiteNoiseList$1) {
            uGRNWhiteNoiseController$getWhiteNoiseList$1 = (UGRNWhiteNoiseController$getWhiteNoiseList$1) continuationImpl;
            int i3 = uGRNWhiteNoiseController$getWhiteNoiseList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uGRNWhiteNoiseController$getWhiteNoiseList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                uGRNWhiteNoiseController$getWhiteNoiseList$1 = new UGRNWhiteNoiseController$getWhiteNoiseList$1(this, continuationImpl);
            }
        } else {
            uGRNWhiteNoiseController$getWhiteNoiseList$1 = new UGRNWhiteNoiseController$getWhiteNoiseList$1(this, continuationImpl);
        }
        Object objB = uGRNWhiteNoiseController$getWhiteNoiseList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = uGRNWhiteNoiseController$getWhiteNoiseList$1.label;
        if (i10 == 0) {
            kotlin.f.b(objB);
            uGRNWhiteNoiseController$getWhiteNoiseList$1.label = 1;
            objB = this.f29514a.b(str, uGRNWhiteNoiseController$getWhiteNoiseList$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objB);
        }
        List list = (List) objB;
        kotlin.jvm.internal.h.g(list, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(R5.a.U((p063e9.c) it.next()));
        }
        return arrayList;
    }

    public final Object c(List list, String str, Continuation continuation) {
        String str2 = "<this>";
        kotlin.jvm.internal.h.g(list, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApiWhiteNoiseDto apiWhiteNoiseDto = (ApiWhiteNoiseDto) it.next();
            kotlin.jvm.internal.h.g(apiWhiteNoiseDto, "<this>");
            String serialNo = apiWhiteNoiseDto.getSerialNo();
            String name = apiWhiteNoiseDto.getName();
            String remark = apiWhiteNoiseDto.getRemark();
            int status = apiWhiteNoiseDto.getStatus();
            int sort = apiWhiteNoiseDto.getSort();
            int type = apiWhiteNoiseDto.getType();
            String audioFile = apiWhiteNoiseDto.getAudioFile();
            int iIsRecommend = apiWhiteNoiseDto.isRecommend();
            int recommendSort = apiWhiteNoiseDto.getRecommendSort();
            List<ApiNoiseLanguageItem> whiteNoiseLanguageDtoList = apiWhiteNoiseDto.getWhiteNoiseLanguageDtoList();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(whiteNoiseLanguageDtoList));
            for (Iterator it2 = whiteNoiseLanguageDtoList.iterator(); it2.hasNext(); it2 = it2) {
                ApiNoiseLanguageItem apiNoiseLanguageItem = (ApiNoiseLanguageItem) it2.next();
                kotlin.jvm.internal.h.g(apiNoiseLanguageItem, "<this>");
                arrayList2.add(new p063e9.a(apiNoiseLanguageItem.getLanguageCode(), apiNoiseLanguageItem.getName(), apiNoiseLanguageItem.getRemark()));
                it = it;
                apiWhiteNoiseDto = apiWhiteNoiseDto;
            }
            Iterator it3 = it;
            ApiWhiteNoiseDto apiWhiteNoiseDto2 = apiWhiteNoiseDto;
            List<ApiNoiseImageItem> whiteNoiseImageDtoList = apiWhiteNoiseDto2.getWhiteNoiseImageDtoList();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(whiteNoiseImageDtoList));
            for (Iterator it4 = whiteNoiseImageDtoList.iterator(); it4.hasNext(); it4 = it4) {
                ApiNoiseImageItem apiNoiseImageItem = (ApiNoiseImageItem) it4.next();
                kotlin.jvm.internal.h.g(apiNoiseImageItem, "<this>");
                arrayList3.add(new p063e9.b(apiNoiseImageItem.getImageType(), apiNoiseImageItem.getImageUrl()));
            }
            arrayList.add(new p063e9.c(serialNo, name, remark, status, sort, type, audioFile, iIsRecommend, recommendSort, arrayList2, arrayList3, null, apiWhiteNoiseDto2.getCreateTime(), apiWhiteNoiseDto2.getUpdateTime()));
            it = it3;
        }
        G1.b bVarC = this.f29514a.c(str);
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            p063e9.c cVar = (p063e9.c) it5.next();
            kotlin.jvm.internal.h.g(cVar, str2);
            String str3 = cVar.f30266a;
            String str4 = cVar.f30267b;
            String str5 = cVar.c;
            int i3 = cVar.f30268d;
            int i10 = cVar.f30269e;
            int i11 = cVar.f30270f;
            String str6 = cVar.f30271g;
            int i12 = cVar.f30272h;
            int i13 = cVar.f30273i;
            ArrayList arrayList5 = cVar.j;
            Iterator it6 = it5;
            ArrayList arrayList6 = new ArrayList(kotlin.collections.u.h0(arrayList5));
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                p063e9.a aVar = (p063e9.a) it7.next();
                kotlin.jvm.internal.h.g(aVar, str2);
                arrayList6.add(new p293y9.a(aVar.f30262a, aVar.f30263b, aVar.c));
                it7 = it7;
                i12 = i12;
                i13 = i13;
            }
            int i14 = i12;
            int i15 = i13;
            ArrayList<p063e9.b> arrayList7 = cVar.k;
            ArrayList arrayList8 = new ArrayList(kotlin.collections.u.h0(arrayList7));
            for (p063e9.b bVar : arrayList7) {
                kotlin.jvm.internal.h.g(bVar, str2);
                arrayList8.add(new p293y9.c(bVar.f30264a, bVar.f30265b));
                str2 = str2;
            }
            arrayList4.add(new p293y9.b(0L, str3, str4, str5, i3, i10, i11, str6, i14, i15, arrayList6, arrayList8, cVar.f30274l, cVar.f30275m, cVar.f30276n));
            it5 = it6;
            str2 = str2;
        }
        Object objReplaceLatestKeepAudioPath = ((WhiteNoiseDao) bVarC.f2102b).replaceLatestKeepAudioPath(arrayList4, continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objReplaceLatestKeepAudioPath != coroutineSingletons) {
            objReplaceLatestKeepAudioPath = mVar;
        }
        if (objReplaceLatestKeepAudioPath != coroutineSingletons) {
            objReplaceLatestKeepAudioPath = mVar;
        }
        return objReplaceLatestKeepAudioPath == coroutineSingletons ? objReplaceLatestKeepAudioPath : mVar;
    }
}
