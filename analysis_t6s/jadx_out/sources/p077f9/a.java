package p077f9;

import com.ugreen.data.NewProductsGroup;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:18:0x0039 A[PHI: r2 r4
  0x0039: PHI (r2v4 int) = (r2v1 int), (r2v5 int) binds: [B:23:0x0049, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v7 java.lang.String) binds: [B:23:0x0049, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Pair a(NewProductsGroup.ProductTypeDto productTypeDto) {
        String name;
        Integer productTypeId;
        h.g(productTypeDto, "<this>");
        List<NewProductsGroup.ProductTypeDto.ProductTypeLanguageDto> productTypeLanguageDtoList = productTypeDto.getProductTypeLanguageDtoList();
        String str = "";
        int iIntValue = 0;
        if (productTypeLanguageDtoList == null || !(!productTypeLanguageDtoList.isEmpty())) {
            Integer id2 = productTypeDto.getId();
            iIntValue = id2 != null ? id2.intValue() : 0;
            name = productTypeDto.getName();
            if (name != null) {
                str = name;
            }
        } else {
            List<NewProductsGroup.ProductTypeDto.ProductTypeLanguageDto> productTypeLanguageDtoList2 = productTypeDto.getProductTypeLanguageDtoList();
            NewProductsGroup.ProductTypeDto.ProductTypeLanguageDto productTypeLanguageDto = productTypeLanguageDtoList2 != null ? (NewProductsGroup.ProductTypeDto.ProductTypeLanguageDto) s.C0(productTypeLanguageDtoList2) : null;
            if (productTypeLanguageDto != null && (productTypeId = productTypeLanguageDto.getProductTypeId()) != null) {
                iIntValue = productTypeId.intValue();
            }
            if (productTypeLanguageDto != null && (name = productTypeLanguageDto.getName()) != null) {
                str = name;
            }
        }
        return new Pair(Integer.valueOf(iIntValue), str);
    }
}
