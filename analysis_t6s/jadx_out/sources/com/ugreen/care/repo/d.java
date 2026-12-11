package com.ugreen.care.repo;

import androidx.compose.foundation.text.selection.F;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.common.base.t;
import com.tencent.mars.xlog.Log;
import com.ugreen.care.domain.repo.k;
import com.ugreen.care.repo.local.LocalDeviceBean;
import com.ugreen.common.g;
import com.ugreen.common.l;
import com.ugreen.common.utils.i;
import com.ugreen.data.NewProductsGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.sequences.m;
import kotlin.text.q;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.T0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.ugreen.care.domain.repo.b implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f27499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.care.repo.remote.a f27500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f27501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f27502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G0 f27503i;
    public Object j;
    public Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f27504l;

    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    public d(t tVar, com.ugreen.care.repo.remote.a aVar) {
        Map mapJ;
        Object arrayList;
        this.f27499e = tVar;
        this.f27500f = aVar;
        Object objA = com.ugreen.care.repo.local.c.a("local-device-list.json");
        Object objM708constructorimpl = Result.m708constructorimpl(Result.m715isSuccessimpl(objA) ? ((com.ugreen.care.repo.local.d) i.f27690a.fromJson((String) objA, new com.ugreen.care.repo.local.b().getType())).getLocalDevice() : objA);
        Object objFromJson = null;
        List<LocalDeviceBean> list = (List) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
        if (list != null) {
            int iM = E.M(u.h0(list));
            mapJ = new LinkedHashMap(iM < 16 ? 16 : iM);
            for (LocalDeviceBean localDeviceBean : list) {
                Pair pair = new Pair(localDeviceBean.getLocalDeviceName(), localDeviceBean.getLocalIcon());
                mapJ.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            mapJ = E.J();
        }
        this.f27501g = mapJ;
        String baseUrl = this.f27499e.f21527a;
        h.g(baseUrl, "baseUrl");
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), baseUrl.concat("-info")).j(g.w, "");
        strJ = (strJ == null || q.N0(strJ)) ? null : strJ;
        if (strJ != null) {
            try {
                objFromJson = i.f27690a.fromJson(strJ, new p101h9.b().getType());
            } catch (Exception e10) {
                e10.printStackTrace();
                boolean z10 = l.f27667a;
                AbstractC1141j.z("safeParseJson error: ", e10.getMessage(), "GsonUtil");
            }
            arrayList = (List) objFromJson;
            arrayList = arrayList == null ? new ArrayList() : arrayList;
        }
        U0 u0C = AbstractC2086k.c(arrayList);
        this.f27502h = u0C;
        this.f27503i = new G0(u0C);
        this.j = E.J();
        this.k = E.J();
        this.f27504l = E.J();
        k();
    }

    @Override // com.ugreen.care.domain.repo.k
    public final T0 e() {
        return this.f27503i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.ugreen.care.domain.repo.k
    public final p022b9.g f(String name) {
        h.g(name, "name");
        return (p022b9.g) this.j.get(name);
    }

    /* JADX WARN: Code duplicated, block: B:180:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a1 A[PHI: r12
  0x01a1: PHI (r12v3 int) = (r12v1 int), (r12v32 int), (r12v32 int) binds: [B:100:0x01b7, B:90:0x0199, B:92:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ugreen.care.domain.repo.b
    public final Object i(ContinuationImpl continuationImpl) throws Throwable {
        ProductRepositoryImpl$performRefresh$1 productRepositoryImpl$performRefresh$1;
        Object objA;
        int i3;
        Iterator it;
        int iIntValue;
        String name;
        String str;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Object next;
        Integer productModelId;
        Integer level;
        Integer level2;
        if (continuationImpl instanceof ProductRepositoryImpl$performRefresh$1) {
            productRepositoryImpl$performRefresh$1 = (ProductRepositoryImpl$performRefresh$1) continuationImpl;
            int i10 = productRepositoryImpl$performRefresh$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                productRepositoryImpl$performRefresh$1.label = i10 - Integer.MIN_VALUE;
            } else {
                productRepositoryImpl$performRefresh$1 = new ProductRepositoryImpl$performRefresh$1(this, continuationImpl);
            }
        } else {
            productRepositoryImpl$performRefresh$1 = new ProductRepositoryImpl$performRefresh$1(this, continuationImpl);
        }
        Object obj = productRepositoryImpl$performRefresh$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = productRepositoryImpl$performRefresh$1.label;
        boolean z10 = true;
        if (i11 == 0) {
            f.b(obj);
            productRepositoryImpl$performRefresh$1.label = 1;
            objA = this.f27500f.a(productRepositoryImpl$performRefresh$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objA = ((Result) obj).getValue();
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
        if (thM711exceptionOrNullimpl != null) {
            throw thM711exceptionOrNullimpl;
        }
        if (Result.m715isSuccessimpl(objA)) {
            NewProductsGroup newProductsGroup = (NewProductsGroup) objA;
            h.g(newProductsGroup, "<this>");
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            List<NewProductsGroup.ProductTypeDto> productTypeDtoList = newProductsGroup.getProductTypeDtoList();
            int i12 = 0;
            if (productTypeDtoList != null) {
                for (NewProductsGroup.ProductTypeDto productTypeDto : productTypeDtoList) {
                    if (productTypeDto != null && (level2 = productTypeDto.getLevel()) != null && level2.intValue() == 1) {
                        Pair pairA = p077f9.a.a(productTypeDto);
                        int iIntValue2 = ((Number) pairA.getFirst()).intValue();
                        String str2 = (String) pairA.getSecond();
                        Object first = pairA.getFirst();
                        Object arrayList2 = linkedHashMap3.get(first);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap3.put(first, arrayList2);
                        }
                        List list = (List) arrayList2;
                        Integer sort = productTypeDto.getSort();
                        arrayList.add(new p022b9.f(iIntValue2, sort != null ? sort.intValue() : 0, str2, list));
                    } else if (productTypeDto != null && (level = productTypeDto.getLevel()) != null && level.intValue() == 2) {
                        Pair pairA2 = p077f9.a.a(productTypeDto);
                        Integer parentId = productTypeDto.getParentId();
                        Integer numValueOf = Integer.valueOf(parentId != null ? parentId.intValue() : 0);
                        Object arrayList3 = linkedHashMap3.get(numValueOf);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap3.put(numValueOf, arrayList3);
                        }
                        List list2 = (List) arrayList3;
                        Integer num = (Integer) pairA2.getFirst();
                        Integer parentId2 = productTypeDto.getParentId();
                        int iIntValue3 = parentId2 != null ? parentId2.intValue() : 0;
                        String str3 = (String) pairA2.getSecond();
                        Integer id2 = productTypeDto.getId();
                        Integer numValueOf2 = Integer.valueOf(id2 != null ? id2.intValue() : 0);
                        Object arrayList4 = linkedHashMap4.get(numValueOf2);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            linkedHashMap4.put(numValueOf2, arrayList4);
                        }
                        List list3 = (List) arrayList4;
                        Integer sort2 = productTypeDto.getSort();
                        list2.add(new p022b9.h(num, iIntValue3, str3, list3, sort2 != null ? sort2.intValue() : 0));
                    }
                }
            }
            List<NewProductsGroup.ProductModelDto> productModelDtoList = newProductsGroup.getProductModelDtoList();
            if (productModelDtoList != null) {
                Iterator it2 = productModelDtoList.iterator();
                while (it2.hasNext()) {
                    NewProductsGroup.ProductModelDto productModelDto = (NewProductsGroup.ProductModelDto) it2.next();
                    if (productModelDto != null) {
                        List<NewProductsGroup.ProductModelDto.ProductModelLanguageDto> productModelLanguageDtoList = productModelDto.getProductModelLanguageDtoList();
                        String str4 = "";
                        if (productModelLanguageDtoList == null || (productModelLanguageDtoList.isEmpty() ^ z10) != z10) {
                            Integer id3 = productModelDto.getId();
                            iIntValue = id3 != null ? id3.intValue() : i12;
                            name = productModelDto.getName();
                            if (name == null) {
                                name = "";
                            }
                        } else {
                            List<NewProductsGroup.ProductModelDto.ProductModelLanguageDto> productModelLanguageDtoList2 = productModelDto.getProductModelLanguageDtoList();
                            NewProductsGroup.ProductModelDto.ProductModelLanguageDto productModelLanguageDto = productModelLanguageDtoList2 != null ? (NewProductsGroup.ProductModelDto.ProductModelLanguageDto) s.C0(productModelLanguageDtoList2) : null;
                            iIntValue = (productModelLanguageDto == null || (productModelId = productModelLanguageDto.getProductModelId()) == null) ? i12 : productModelId.intValue();
                            if (productModelLanguageDto == null || (name = productModelLanguageDto.getName()) == null) {
                                name = "";
                            }
                        }
                        String str5 = name;
                        int i13 = iIntValue;
                        Integer productTypeId = productModelDto.getProductTypeId();
                        List list4 = (List) linkedHashMap4.get(Integer.valueOf(productTypeId != null ? productTypeId.intValue() : i12));
                        if (list4 == null) {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it3.next();
                                int id4 = ((p022b9.f) next).getId();
                                Integer productTypeId2 = productModelDto.getProductTypeId();
                                if (productTypeId2 != null && id4 == productTypeId2.intValue()) {
                                    break;
                                }
                            }
                            p022b9.f fVar = (p022b9.f) next;
                            if (fVar != null) {
                                Integer numValueOf3 = Integer.valueOf(fVar.getId());
                                Object arrayList5 = linkedHashMap3.get(numValueOf3);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    linkedHashMap3.put(numValueOf3, arrayList5);
                                }
                                List list5 = (List) arrayList5;
                                Integer productTypeId3 = productModelDto.getProductTypeId();
                                Integer numValueOf4 = Integer.valueOf(productTypeId3 != null ? productTypeId3.intValue() : i12);
                                Object obj2 = linkedHashMap4.get(numValueOf4);
                                if (obj2 == null) {
                                    ArrayList arrayList6 = new ArrayList();
                                    Integer productTypeId4 = productModelDto.getProductTypeId();
                                    Integer productTypeId5 = productModelDto.getProductTypeId();
                                    int iIntValue4 = productTypeId5 != null ? productTypeId5.intValue() : i12;
                                    obj2 = arrayList6;
                                    list5.add(i12, new p022b9.h(productTypeId4, iIntValue4, "", arrayList6, 0));
                                    linkedHashMap4.put(numValueOf4, obj2);
                                }
                                list4 = (List) obj2;
                            } else {
                                list4 = null;
                            }
                        }
                        if (list4 != null) {
                            List<NewProductsGroup.ProductModelDto.ProductModelResourceDto> productModelResourceDtoList = productModelDto.getProductModelResourceDtoList();
                            if (productModelResourceDtoList != null) {
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj3 : productModelResourceDtoList) {
                                    Iterator it4 = it2;
                                    NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto = (NewProductsGroup.ProductModelDto.ProductModelResourceDto) obj3;
                                    if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "instructions-zh")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "instructions-en")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "PairingModeTitle")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "PairingModeContent")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "PairingModeImage")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "BluetoothNotFindDeviceImage")) {
                                        arrayList7.add(obj3);
                                    } else if (h.b(productModelResourceDto != null ? productModelResourceDto.getResourceKey() : null, "BluetoothNotFindDeviceContent")) {
                                        arrayList7.add(obj3);
                                    }
                                    str4 = str4;
                                    it2 = it4;
                                }
                                it = it2;
                                str = str4;
                                int iM = E.M(u.h0(arrayList7));
                                if (iM < 16) {
                                    iM = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iM);
                                for (Object obj4 : arrayList7) {
                                    NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto2 = (NewProductsGroup.ProductModelDto.ProductModelResourceDto) obj4;
                                    linkedHashMap.put(productModelResourceDto2 != null ? productModelResourceDto2.getResourceKey() : null, obj4);
                                }
                            } else {
                                it = it2;
                                str = "";
                                linkedHashMap = null;
                            }
                            List<NewProductsGroup.ProductModelDto.ProductModelConfigDtoList> productModelConfigDtoList = productModelDto.getProductModelConfigDtoList();
                            if (productModelConfigDtoList != null) {
                                int iM2 = E.M(u.h0(productModelConfigDtoList));
                                if (iM2 < 16) {
                                    iM2 = 16;
                                }
                                linkedHashMap2 = new LinkedHashMap(iM2);
                                for (Iterator it5 = productModelConfigDtoList.iterator(); it5.hasNext(); it5 = it5) {
                                    Object next2 = it5.next();
                                    NewProductsGroup.ProductModelDto.ProductModelConfigDtoList productModelConfigDtoList2 = (NewProductsGroup.ProductModelDto.ProductModelConfigDtoList) next2;
                                    linkedHashMap2.put(productModelConfigDtoList2 != null ? productModelConfigDtoList2.getConfKey() : null, next2);
                                }
                            } else {
                                linkedHashMap2 = null;
                            }
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto3 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("instructions-zh") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto4 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("instructions-en") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto5 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("PairingModeTitle") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto6 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("PairingModeContent") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto7 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("PairingModeImage") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto8 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("BluetoothNotFindDeviceImage") : null;
                            NewProductsGroup.ProductModelDto.ProductModelResourceDto productModelResourceDto9 = linkedHashMap != null ? (NewProductsGroup.ProductModelDto.ProductModelResourceDto) linkedHashMap.get("BluetoothNotFindDeviceContent") : null;
                            NewProductsGroup.ProductModelDto.ProductModelConfigDtoList productModelConfigDtoList3 = linkedHashMap2 != null ? (NewProductsGroup.ProductModelDto.ProductModelConfigDtoList) linkedHashMap2.get("enablePairModeGuide") : null;
                            Integer productTypeId6 = productModelDto.getProductTypeId();
                            int iIntValue5 = productTypeId6 != null ? productTypeId6.intValue() : 0;
                            String serialNo = productModelDto.getSerialNo();
                            String str6 = serialNo == null ? str : serialNo;
                            String image = productModelDto.getImage();
                            String str7 = image == null ? str : image;
                            Integer supportAppOffline = productModelDto.getSupportAppOffline();
                            int iIntValue6 = supportAppOffline != null ? supportAppOffline.intValue() : 0;
                            Integer supportIot = productModelDto.getSupportIot();
                            list4.add(new p022b9.g(i13, iIntValue5, str6, str5, str7, iIntValue6, supportIot != null ? supportIot.intValue() : 0, null, null, productModelResourceDto3 != null ? productModelResourceDto3.getResourceId() : null, productModelResourceDto3 != null ? productModelResourceDto3.getResourceLabel() : null, productModelResourceDto4 != null ? productModelResourceDto4.getResourceId() : null, productModelResourceDto4 != null ? productModelResourceDto4.getResourceLabel() : null, productModelResourceDto5 != null ? productModelResourceDto5.getResourceId() : null, productModelResourceDto5 != null ? productModelResourceDto5.getResourceKey() : null, productModelResourceDto5 != null ? productModelResourceDto5.getResourceLabel() : null, productModelResourceDto6 != null ? productModelResourceDto6.getResourceId() : null, productModelResourceDto6 != null ? productModelResourceDto6.getResourceKey() : null, productModelResourceDto6 != null ? productModelResourceDto6.getResourceLabel() : null, productModelResourceDto7 != null ? productModelResourceDto7.getResourceId() : null, productModelResourceDto7 != null ? productModelResourceDto7.getResourceKey() : null, productModelResourceDto7 != null ? productModelResourceDto7.getResourceLabel() : null, productModelResourceDto8 != null ? productModelResourceDto8.getResourceId() : null, productModelResourceDto8 != null ? productModelResourceDto8.getResourceKey() : null, productModelResourceDto8 != null ? productModelResourceDto8.getResourceLabel() : null, productModelResourceDto9 != null ? productModelResourceDto9.getResourceId() : null, productModelResourceDto9 != null ? productModelResourceDto9.getResourceKey() : null, productModelResourceDto9 != null ? productModelResourceDto9.getResourceLabel() : null, productModelConfigDtoList3 != null ? productModelConfigDtoList3.getConfValue() : null));
                        } else {
                            it = it2;
                            boolean z11 = l.f27667a;
                            Log.e("ProductNewMapper", "not exist subGroup,productTypeId= " + productModelDto.getProductTypeId() + "，item :" + productModelDto);
                        }
                    } else {
                        it = it2;
                    }
                    newProductsGroup = newProductsGroup;
                    linkedHashMap3 = linkedHashMap3;
                    linkedHashMap4 = linkedHashMap4;
                    it2 = it;
                    z10 = true;
                    i12 = 0;
                }
            }
            NewProductsGroup newProductsGroup2 = newProductsGroup;
            int i14 = 26;
            x.k0(arrayList, new F(new com.facebook.react.bridge.b(i14), 4));
            Iterator it6 = arrayList.iterator();
            while (true) {
                i3 = 27;
                if (!it6.hasNext()) {
                    break;
                }
                x.k0(((p022b9.f) it6.next()).getSubGroups(), new F(new com.facebook.react.bridge.b(i3), 5));
            }
            t tVar = this.f27499e;
            tVar.getClass();
            String baseUrl = tVar.f21527a;
            h.g(baseUrl, "baseUrl");
            w2.c cVar = com.ugreen.common.h.f27662b;
            com.ugreen.common.h.b(cVar.q(), baseUrl.concat("-info")).m(g.w, com.ugreen.common.utils.g.m(arrayList, true));
            List products = m.d0(m.a0(m.W(s.u0(arrayList), new F7.c(i14)), new F7.c(i3)));
            h.g(products, "products");
            com.ugreen.common.h.b(cVar.q(), baseUrl.concat("-info")).m(g.f27659v, com.ugreen.common.utils.g.m(products, true));
            U0 u3 = this.f27502h;
            u3.getClass();
            u3.l(null, arrayList);
            k();
            Result.m708constructorimpl(newProductsGroup2);
        } else {
            Result.m708constructorimpl(objA);
        }
        return Result.m708constructorimpl(kotlin.m.f33901a);
    }

    public final void k() {
        U0 u3 = this.f27502h;
        kotlin.sequences.i iVarW = m.W(s.u0((Iterable) u3.getValue()), new F7.c(19));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.sequences.f fVar = new kotlin.sequences.f(iVarW);
        while (fVar.hasNext()) {
            Object next = fVar.next();
            linkedHashMap.put(((p022b9.g) next).getName(), next);
        }
        this.j = linkedHashMap;
        kotlin.sequences.i iVarW2 = m.W(s.u0((Iterable) u3.getValue()), new F7.c(20));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        kotlin.sequences.f fVar2 = new kotlin.sequences.f(iVarW2);
        while (fVar2.hasNext()) {
            Object next2 = fVar2.next();
            linkedHashMap2.put(Integer.valueOf(((p022b9.g) next2).getId()), next2);
        }
        this.k = linkedHashMap2;
        kotlin.sequences.i iVarW3 = m.W(s.u0((Iterable) u3.getValue()), new F7.c(21));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        kotlin.sequences.f fVar3 = new kotlin.sequences.f(iVarW3);
        while (fVar3.hasNext()) {
            Object next3 = fVar3.next();
            linkedHashMap3.put(((p022b9.g) next3).getSerialNo(), next3);
        }
        this.f27504l = linkedHashMap3;
    }
}
