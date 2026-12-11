package com.ugreen.data;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.hermes.intl.Constants;
import com.google.gson.annotations.SerializedName;
import com.iflytek.sparkchain.utils.DataUtil;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002#$B+\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J8\u0010\u0015\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0013R$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0013¨\u0006%"}, d2 = {"Lcom/ugreen/data/NewProductsGroup;", "Landroid/os/Parcelable;", "", "Lcom/ugreen/data/NewProductsGroup$ProductModelDto;", "productModelDtoList", "Lcom/ugreen/data/NewProductsGroup$ProductTypeDto;", "productTypeDtoList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/ugreen/data/NewProductsGroup;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getProductModelDtoList", "getProductTypeDtoList", "ProductModelDto", "ProductTypeDto", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NewProductsGroup implements Parcelable {
    public static final Parcelable.Creator<NewProductsGroup> CREATOR = new Creator();

    @SerializedName("productModelDtoList")
    private final List<ProductModelDto> productModelDtoList;

    @SerializedName("productTypeDtoList")
    private final List<ProductTypeDto> productTypeDtoList;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NewProductsGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NewProductsGroup createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            h.g(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i10 = 0; i10 != i3; i10++) {
                    arrayList.add(parcel.readInt() == 0 ? null : ProductModelDto.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList3.add(parcel.readInt() == 0 ? null : ProductTypeDto.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new NewProductsGroup(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NewProductsGroup[] newArray(int i3) {
            return new NewProductsGroup[i3];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003YZ[Bå\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000b\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010(J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010(J\u001a\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b0\u0010/J\u001a\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010&J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010(J\u001a\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b4\u0010/J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u0010(J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u0010(J\u0094\u0002\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000b2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b=\u0010(J\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010$J\u001a\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bB\u0010CR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010F\u001a\u0004\bG\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010D\u001a\u0004\bH\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bI\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010F\u001a\u0004\bJ\u0010(R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010D\u001a\u0004\b\t\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bK\u0010(R$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bM\u0010/R$\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bN\u0010/R$\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\bO\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bP\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bQ\u0010(R$\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\bR\u0010/R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010F\u001a\u0004\bS\u0010(R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010D\u001a\u0004\bT\u0010&R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010D\u001a\u0004\bU\u0010&R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010D\u001a\u0004\bV\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010D\u001a\u0004\bW\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bX\u0010(¨\u0006\\"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductModelDto;", "Landroid/os/Parcelable;", "", "id", "", "name", "createBy", "createTime", PictureMimeType.MIME_TYPE_PREFIX_IMAGE, "isForbidden", "productKey", "", "Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelConfigDtoList;", "productModelConfigDtoList", "Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelResourceDto;", "productModelResourceDtoList", "Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelLanguageDto;", "productModelLanguageDtoList", "productTypeId", "remark", "saleCountries", "serialNo", "status", "supportAppOffline", "supportIot", "updateBy", "updateTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductModelDto;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getId", "Ljava/lang/String;", "getName", "getCreateBy", "getCreateTime", "getImage", "getProductKey", "Ljava/util/List;", "getProductModelConfigDtoList", "getProductModelResourceDtoList", "getProductModelLanguageDtoList", "getProductTypeId", "getRemark", "getSaleCountries", "getSerialNo", "getStatus", "getSupportAppOffline", "getSupportIot", "getUpdateBy", "getUpdateTime", "ProductModelConfigDtoList", "ProductModelResourceDto", "ProductModelLanguageDto", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ProductModelDto implements Parcelable {
        public static final Parcelable.Creator<ProductModelDto> CREATOR = new Creator();

        @SerializedName("createBy")
        private final Integer createBy;

        @SerializedName("createTime")
        private final String createTime;

        @SerializedName("id")
        private final Integer id;

        @SerializedName(PictureMimeType.MIME_TYPE_PREFIX_IMAGE)
        private final String image;

        @SerializedName("isForbidden")
        private final Integer isForbidden;

        @SerializedName("name")
        private final String name;

        @SerializedName("productKey")
        private final String productKey;

        @SerializedName("productModelConfigDtoList")
        private final List<ProductModelConfigDtoList> productModelConfigDtoList;

        @SerializedName("productModelLanguageDtoList")
        private final List<ProductModelLanguageDto> productModelLanguageDtoList;

        @SerializedName("productModelResourceDtoList")
        private final List<ProductModelResourceDto> productModelResourceDtoList;

        @SerializedName("productTypeId")
        private final Integer productTypeId;

        @SerializedName("remark")
        private final String remark;

        @SerializedName("saleCountries")
        private final List<String> saleCountries;

        @SerializedName("serialNo")
        private final String serialNo;

        @SerializedName("status")
        private final Integer status;

        @SerializedName("supportAppOffline")
        private final Integer supportAppOffline;

        @SerializedName("supportIot")
        private final Integer supportIot;

        @SerializedName("updateBy")
        private final Integer updateBy;

        @SerializedName("updateTime")
        private final String updateTime;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ProductModelDto> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductModelDto createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                h.g(parcel, "parcel");
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string = parcel.readString();
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string4 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i3 = parcel.readInt();
                    arrayList = new ArrayList(i3);
                    for (int i10 = 0; i10 != i3; i10++) {
                        arrayList.add(parcel.readInt() == 0 ? null : ProductModelConfigDtoList.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() == 0) {
                    arrayList2 = null;
                } else {
                    int i11 = parcel.readInt();
                    arrayList2 = new ArrayList(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        arrayList2.add(parcel.readInt() == 0 ? null : ProductModelResourceDto.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() == 0) {
                    arrayList3 = null;
                } else {
                    int i13 = parcel.readInt();
                    arrayList3 = new ArrayList(i13);
                    for (int i14 = 0; i14 != i13; i14++) {
                        arrayList3.add(parcel.readInt() == 0 ? null : ProductModelLanguageDto.CREATOR.createFromParcel(parcel));
                    }
                }
                return new ProductModelDto(numValueOf, string, numValueOf2, string2, string3, numValueOf3, string4, arrayList, arrayList2, arrayList3, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductModelDto[] newArray(int i3) {
                return new ProductModelDto[i3];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelConfigDtoList;", "Landroid/os/Parcelable;", "", "productModelId", "", "confName", "confKey", "confValue", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelConfigDtoList;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getProductModelId", "Ljava/lang/String;", "getConfName", "getConfKey", "getConfValue", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ProductModelConfigDtoList implements Parcelable {
            public static final Parcelable.Creator<ProductModelConfigDtoList> CREATOR = new Creator();

            @SerializedName("confKey")
            private final String confKey;

            @SerializedName("confName")
            private final String confName;

            @SerializedName("confValue")
            private final String confValue;

            @SerializedName("productModelId")
            private final Integer productModelId;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ProductModelConfigDtoList> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelConfigDtoList createFromParcel(Parcel parcel) {
                    h.g(parcel, "parcel");
                    return new ProductModelConfigDtoList(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelConfigDtoList[] newArray(int i3) {
                    return new ProductModelConfigDtoList[i3];
                }
            }

            public ProductModelConfigDtoList(Integer num, String str, String str2, String str3) {
                this.productModelId = num;
                this.confName = str;
                this.confKey = str2;
                this.confValue = str3;
            }

            public static /* synthetic */ ProductModelConfigDtoList copy$default(ProductModelConfigDtoList productModelConfigDtoList, Integer num, String str, String str2, String str3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    num = productModelConfigDtoList.productModelId;
                }
                if ((i3 & 2) != 0) {
                    str = productModelConfigDtoList.confName;
                }
                if ((i3 & 4) != 0) {
                    str2 = productModelConfigDtoList.confKey;
                }
                if ((i3 & 8) != 0) {
                    str3 = productModelConfigDtoList.confValue;
                }
                return productModelConfigDtoList.copy(num, str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Integer getProductModelId() {
                return this.productModelId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getConfName() {
                return this.confName;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getConfKey() {
                return this.confKey;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getConfValue() {
                return this.confValue;
            }

            public final ProductModelConfigDtoList copy(Integer productModelId, String confName, String confKey, String confValue) {
                return new ProductModelConfigDtoList(productModelId, confName, confKey, confValue);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductModelConfigDtoList)) {
                    return false;
                }
                ProductModelConfigDtoList productModelConfigDtoList = (ProductModelConfigDtoList) other;
                return h.b(this.productModelId, productModelConfigDtoList.productModelId) && h.b(this.confName, productModelConfigDtoList.confName) && h.b(this.confKey, productModelConfigDtoList.confKey) && h.b(this.confValue, productModelConfigDtoList.confValue);
            }

            public final String getConfKey() {
                return this.confKey;
            }

            public final String getConfName() {
                return this.confName;
            }

            public final String getConfValue() {
                return this.confValue;
            }

            public final Integer getProductModelId() {
                return this.productModelId;
            }

            public int hashCode() {
                Integer num = this.productModelId;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.confName;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.confKey;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.confValue;
                return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.productModelId;
                String str = this.confName;
                String str2 = this.confKey;
                String str3 = this.confValue;
                StringBuilder sb2 = new StringBuilder("ProductModelConfigDtoList(productModelId=");
                sb2.append(num);
                sb2.append(", confName=");
                sb2.append(str);
                sb2.append(", confKey=");
                return d.k(sb2, str2, ", confValue=", str3, ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                h.g(dest, "dest");
                Integer num = this.productModelId;
                if (num == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num);
                }
                dest.writeString(this.confName);
                dest.writeString(this.confKey);
                dest.writeString(this.confValue);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006$"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelLanguageDto;", "Landroid/os/Parcelable;", "", "id", "productModelId", "", "name", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelLanguageDto;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getId", "getProductModelId", "Ljava/lang/String;", "getName", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ProductModelLanguageDto implements Parcelable {
            public static final Parcelable.Creator<ProductModelLanguageDto> CREATOR = new Creator();

            @SerializedName("id")
            private final Integer id;

            @SerializedName("name")
            private final String name;

            @SerializedName("productModelId")
            private final Integer productModelId;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ProductModelLanguageDto> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelLanguageDto createFromParcel(Parcel parcel) {
                    h.g(parcel, "parcel");
                    return new ProductModelLanguageDto(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelLanguageDto[] newArray(int i3) {
                    return new ProductModelLanguageDto[i3];
                }
            }

            public ProductModelLanguageDto(Integer num, Integer num2, String str) {
                this.id = num;
                this.productModelId = num2;
                this.name = str;
            }

            public static /* synthetic */ ProductModelLanguageDto copy$default(ProductModelLanguageDto productModelLanguageDto, Integer num, Integer num2, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    num = productModelLanguageDto.id;
                }
                if ((i3 & 2) != 0) {
                    num2 = productModelLanguageDto.productModelId;
                }
                if ((i3 & 4) != 0) {
                    str = productModelLanguageDto.name;
                }
                return productModelLanguageDto.copy(num, num2, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getProductModelId() {
                return this.productModelId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final ProductModelLanguageDto copy(Integer id2, Integer productModelId, String name) {
                return new ProductModelLanguageDto(id2, productModelId, name);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductModelLanguageDto)) {
                    return false;
                }
                ProductModelLanguageDto productModelLanguageDto = (ProductModelLanguageDto) other;
                return h.b(this.id, productModelLanguageDto.id) && h.b(this.productModelId, productModelLanguageDto.productModelId) && h.b(this.name, productModelLanguageDto.name);
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final Integer getProductModelId() {
                return this.productModelId;
            }

            public int hashCode() {
                Integer num = this.id;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.productModelId;
                int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str = this.name;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.id;
                Integer num2 = this.productModelId;
                String str = this.name;
                StringBuilder sb2 = new StringBuilder("ProductModelLanguageDto(id=");
                sb2.append(num);
                sb2.append(", productModelId=");
                sb2.append(num2);
                sb2.append(", name=");
                return d1.p(str, ")", sb2);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                h.g(dest, "dest");
                Integer num = this.id;
                if (num == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num);
                }
                Integer num2 = this.productModelId;
                if (num2 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num2);
                }
                dest.writeString(this.name);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0088\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001bJ\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0017J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b3\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b4\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b5\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b6\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b7\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b8\u0010\u001b¨\u00069"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelResourceDto;", "Landroid/os/Parcelable;", "", "createBy", "", "createTime", "id", "productModelId", "resourceId", "resourceKey", "resourceLabel", "resourceType", "updateBy", "updateTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductModelDto$ProductModelResourceDto;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCreateBy", "Ljava/lang/String;", "getCreateTime", "getId", "getProductModelId", "getResourceId", "getResourceKey", "getResourceLabel", "getResourceType", "getUpdateBy", "getUpdateTime", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ProductModelResourceDto implements Parcelable {
            public static final Parcelable.Creator<ProductModelResourceDto> CREATOR = new Creator();

            @SerializedName("createBy")
            private final Integer createBy;

            @SerializedName("createTime")
            private final String createTime;

            @SerializedName("id")
            private final Integer id;

            @SerializedName("productModelId")
            private final Integer productModelId;

            @SerializedName("resourceId")
            private final String resourceId;

            @SerializedName("resourceKey")
            private final String resourceKey;

            @SerializedName("resourceLabel")
            private final String resourceLabel;

            @SerializedName("resourceType")
            private final Integer resourceType;

            @SerializedName("updateBy")
            private final Integer updateBy;

            @SerializedName("updateTime")
            private final String updateTime;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ProductModelResourceDto> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelResourceDto createFromParcel(Parcel parcel) {
                    h.g(parcel, "parcel");
                    return new ProductModelResourceDto(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductModelResourceDto[] newArray(int i3) {
                    return new ProductModelResourceDto[i3];
                }
            }

            public ProductModelResourceDto(Integer num, String str, Integer num2, Integer num3, String str2, String str3, String str4, Integer num4, Integer num5, String str5) {
                this.createBy = num;
                this.createTime = str;
                this.id = num2;
                this.productModelId = num3;
                this.resourceId = str2;
                this.resourceKey = str3;
                this.resourceLabel = str4;
                this.resourceType = num4;
                this.updateBy = num5;
                this.updateTime = str5;
            }

            public static /* synthetic */ ProductModelResourceDto copy$default(ProductModelResourceDto productModelResourceDto, Integer num, String str, Integer num2, Integer num3, String str2, String str3, String str4, Integer num4, Integer num5, String str5, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    num = productModelResourceDto.createBy;
                }
                if ((i3 & 2) != 0) {
                    str = productModelResourceDto.createTime;
                }
                if ((i3 & 4) != 0) {
                    num2 = productModelResourceDto.id;
                }
                if ((i3 & 8) != 0) {
                    num3 = productModelResourceDto.productModelId;
                }
                if ((i3 & 16) != 0) {
                    str2 = productModelResourceDto.resourceId;
                }
                if ((i3 & 32) != 0) {
                    str3 = productModelResourceDto.resourceKey;
                }
                if ((i3 & 64) != 0) {
                    str4 = productModelResourceDto.resourceLabel;
                }
                if ((i3 & 128) != 0) {
                    num4 = productModelResourceDto.resourceType;
                }
                if ((i3 & 256) != 0) {
                    num5 = productModelResourceDto.updateBy;
                }
                if ((i3 & 512) != 0) {
                    str5 = productModelResourceDto.updateTime;
                }
                Integer num6 = num5;
                String str6 = str5;
                String str7 = str4;
                Integer num7 = num4;
                String str8 = str2;
                String str9 = str3;
                return productModelResourceDto.copy(num, str, num2, num3, str8, str9, str7, num7, num6, str6);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Integer getCreateBy() {
                return this.createBy;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getUpdateTime() {
                return this.updateTime;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCreateTime() {
                return this.createTime;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Integer getProductModelId() {
                return this.productModelId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getResourceId() {
                return this.resourceId;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getResourceKey() {
                return this.resourceKey;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getResourceLabel() {
                return this.resourceLabel;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final Integer getResourceType() {
                return this.resourceType;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final Integer getUpdateBy() {
                return this.updateBy;
            }

            public final ProductModelResourceDto copy(Integer createBy, String createTime, Integer id2, Integer productModelId, String resourceId, String resourceKey, String resourceLabel, Integer resourceType, Integer updateBy, String updateTime) {
                return new ProductModelResourceDto(createBy, createTime, id2, productModelId, resourceId, resourceKey, resourceLabel, resourceType, updateBy, updateTime);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductModelResourceDto)) {
                    return false;
                }
                ProductModelResourceDto productModelResourceDto = (ProductModelResourceDto) other;
                return h.b(this.createBy, productModelResourceDto.createBy) && h.b(this.createTime, productModelResourceDto.createTime) && h.b(this.id, productModelResourceDto.id) && h.b(this.productModelId, productModelResourceDto.productModelId) && h.b(this.resourceId, productModelResourceDto.resourceId) && h.b(this.resourceKey, productModelResourceDto.resourceKey) && h.b(this.resourceLabel, productModelResourceDto.resourceLabel) && h.b(this.resourceType, productModelResourceDto.resourceType) && h.b(this.updateBy, productModelResourceDto.updateBy) && h.b(this.updateTime, productModelResourceDto.updateTime);
            }

            public final Integer getCreateBy() {
                return this.createBy;
            }

            public final String getCreateTime() {
                return this.createTime;
            }

            public final Integer getId() {
                return this.id;
            }

            public final Integer getProductModelId() {
                return this.productModelId;
            }

            public final String getResourceId() {
                return this.resourceId;
            }

            public final String getResourceKey() {
                return this.resourceKey;
            }

            public final String getResourceLabel() {
                return this.resourceLabel;
            }

            public final Integer getResourceType() {
                return this.resourceType;
            }

            public final Integer getUpdateBy() {
                return this.updateBy;
            }

            public final String getUpdateTime() {
                return this.updateTime;
            }

            public int hashCode() {
                Integer num = this.createBy;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.createTime;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Integer num2 = this.id;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.productModelId;
                int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str2 = this.resourceId;
                int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.resourceKey;
                int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.resourceLabel;
                int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Integer num4 = this.resourceType;
                int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
                Integer num5 = this.updateBy;
                int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
                String str5 = this.updateTime;
                return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.createBy;
                String str = this.createTime;
                Integer num2 = this.id;
                Integer num3 = this.productModelId;
                String str2 = this.resourceId;
                String str3 = this.resourceKey;
                String str4 = this.resourceLabel;
                Integer num4 = this.resourceType;
                Integer num5 = this.updateBy;
                String str5 = this.updateTime;
                StringBuilder sb2 = new StringBuilder("ProductModelResourceDto(createBy=");
                sb2.append(num);
                sb2.append(", createTime=");
                sb2.append(str);
                sb2.append(", id=");
                sb2.append(num2);
                sb2.append(", productModelId=");
                sb2.append(num3);
                sb2.append(", resourceId=");
                c.C(sb2, str2, ", resourceKey=", str3, ", resourceLabel=");
                sb2.append(str4);
                sb2.append(", resourceType=");
                sb2.append(num4);
                sb2.append(", updateBy=");
                sb2.append(num5);
                sb2.append(", updateTime=");
                sb2.append(str5);
                sb2.append(")");
                return sb2.toString();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                h.g(dest, "dest");
                Integer num = this.createBy;
                if (num == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num);
                }
                dest.writeString(this.createTime);
                Integer num2 = this.id;
                if (num2 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num2);
                }
                Integer num3 = this.productModelId;
                if (num3 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num3);
                }
                dest.writeString(this.resourceId);
                dest.writeString(this.resourceKey);
                dest.writeString(this.resourceLabel);
                Integer num4 = this.resourceType;
                if (num4 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num4);
                }
                Integer num5 = this.updateBy;
                if (num5 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num5);
                }
                dest.writeString(this.updateTime);
            }
        }

        public ProductModelDto(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, List<ProductModelConfigDtoList> list, List<ProductModelResourceDto> list2, List<ProductModelLanguageDto> list3, Integer num4, String str5, List<String> list4, String str6, Integer num5, Integer num6, Integer num7, Integer num8, String str7) {
            this.id = num;
            this.name = str;
            this.createBy = num2;
            this.createTime = str2;
            this.image = str3;
            this.isForbidden = num3;
            this.productKey = str4;
            this.productModelConfigDtoList = list;
            this.productModelResourceDtoList = list2;
            this.productModelLanguageDtoList = list3;
            this.productTypeId = num4;
            this.remark = str5;
            this.saleCountries = list4;
            this.serialNo = str6;
            this.status = num5;
            this.supportAppOffline = num6;
            this.supportIot = num7;
            this.updateBy = num8;
            this.updateTime = str7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductModelDto copy$default(ProductModelDto productModelDto, Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, List list, List list2, List list3, Integer num4, String str5, List list4, String str6, Integer num5, Integer num6, Integer num7, Integer num8, String str7, int i3, Object obj) {
            String str8;
            Integer num9;
            Integer num10 = (i3 & 1) != 0 ? productModelDto.id : num;
            String str9 = (i3 & 2) != 0 ? productModelDto.name : str;
            Integer num11 = (i3 & 4) != 0 ? productModelDto.createBy : num2;
            String str10 = (i3 & 8) != 0 ? productModelDto.createTime : str2;
            String str11 = (i3 & 16) != 0 ? productModelDto.image : str3;
            Integer num12 = (i3 & 32) != 0 ? productModelDto.isForbidden : num3;
            String str12 = (i3 & 64) != 0 ? productModelDto.productKey : str4;
            List list5 = (i3 & 128) != 0 ? productModelDto.productModelConfigDtoList : list;
            List list6 = (i3 & 256) != 0 ? productModelDto.productModelResourceDtoList : list2;
            List list7 = (i3 & 512) != 0 ? productModelDto.productModelLanguageDtoList : list3;
            Integer num13 = (i3 & 1024) != 0 ? productModelDto.productTypeId : num4;
            String str13 = (i3 & 2048) != 0 ? productModelDto.remark : str5;
            List list8 = (i3 & 4096) != 0 ? productModelDto.saleCountries : list4;
            String str14 = (i3 & 8192) != 0 ? productModelDto.serialNo : str6;
            Integer num14 = num10;
            Integer num15 = (i3 & 16384) != 0 ? productModelDto.status : num5;
            Integer num16 = (i3 & 32768) != 0 ? productModelDto.supportAppOffline : num6;
            Integer num17 = (i3 & DataUtil.SIZE_64K) != 0 ? productModelDto.supportIot : num7;
            Integer num18 = (i3 & 131072) != 0 ? productModelDto.updateBy : num8;
            if ((i3 & 262144) != 0) {
                num9 = num18;
                str8 = productModelDto.updateTime;
            } else {
                str8 = str7;
                num9 = num18;
            }
            return productModelDto.copy(num14, str9, num11, str10, str11, num12, str12, list5, list6, list7, num13, str13, list8, str14, num15, num16, num17, num9, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        public final List<ProductModelLanguageDto> component10() {
            return this.productModelLanguageDtoList;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getProductTypeId() {
            return this.productTypeId;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getRemark() {
            return this.remark;
        }

        public final List<String> component13() {
            return this.saleCountries;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getSerialNo() {
            return this.serialNo;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Integer getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final Integer getSupportAppOffline() {
            return this.supportAppOffline;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Integer getSupportIot() {
            return this.supportIot;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Integer getUpdateBy() {
            return this.updateBy;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getUpdateTime() {
            return this.updateTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getCreateBy() {
            return this.createBy;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getIsForbidden() {
            return this.isForbidden;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getProductKey() {
            return this.productKey;
        }

        public final List<ProductModelConfigDtoList> component8() {
            return this.productModelConfigDtoList;
        }

        public final List<ProductModelResourceDto> component9() {
            return this.productModelResourceDtoList;
        }

        public final ProductModelDto copy(Integer id2, String name, Integer createBy, String createTime, String image, Integer isForbidden, String productKey, List<ProductModelConfigDtoList> productModelConfigDtoList, List<ProductModelResourceDto> productModelResourceDtoList, List<ProductModelLanguageDto> productModelLanguageDtoList, Integer productTypeId, String remark, List<String> saleCountries, String serialNo, Integer status, Integer supportAppOffline, Integer supportIot, Integer updateBy, String updateTime) {
            return new ProductModelDto(id2, name, createBy, createTime, image, isForbidden, productKey, productModelConfigDtoList, productModelResourceDtoList, productModelLanguageDtoList, productTypeId, remark, saleCountries, serialNo, status, supportAppOffline, supportIot, updateBy, updateTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductModelDto)) {
                return false;
            }
            ProductModelDto productModelDto = (ProductModelDto) other;
            return h.b(this.id, productModelDto.id) && h.b(this.name, productModelDto.name) && h.b(this.createBy, productModelDto.createBy) && h.b(this.createTime, productModelDto.createTime) && h.b(this.image, productModelDto.image) && h.b(this.isForbidden, productModelDto.isForbidden) && h.b(this.productKey, productModelDto.productKey) && h.b(this.productModelConfigDtoList, productModelDto.productModelConfigDtoList) && h.b(this.productModelResourceDtoList, productModelDto.productModelResourceDtoList) && h.b(this.productModelLanguageDtoList, productModelDto.productModelLanguageDtoList) && h.b(this.productTypeId, productModelDto.productTypeId) && h.b(this.remark, productModelDto.remark) && h.b(this.saleCountries, productModelDto.saleCountries) && h.b(this.serialNo, productModelDto.serialNo) && h.b(this.status, productModelDto.status) && h.b(this.supportAppOffline, productModelDto.supportAppOffline) && h.b(this.supportIot, productModelDto.supportIot) && h.b(this.updateBy, productModelDto.updateBy) && h.b(this.updateTime, productModelDto.updateTime);
        }

        public final Integer getCreateBy() {
            return this.createBy;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final Integer getId() {
            return this.id;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getName() {
            return this.name;
        }

        public final String getProductKey() {
            return this.productKey;
        }

        public final List<ProductModelConfigDtoList> getProductModelConfigDtoList() {
            return this.productModelConfigDtoList;
        }

        public final List<ProductModelLanguageDto> getProductModelLanguageDtoList() {
            return this.productModelLanguageDtoList;
        }

        public final List<ProductModelResourceDto> getProductModelResourceDtoList() {
            return this.productModelResourceDtoList;
        }

        public final Integer getProductTypeId() {
            return this.productTypeId;
        }

        public final String getRemark() {
            return this.remark;
        }

        public final List<String> getSaleCountries() {
            return this.saleCountries;
        }

        public final String getSerialNo() {
            return this.serialNo;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final Integer getSupportAppOffline() {
            return this.supportAppOffline;
        }

        public final Integer getSupportIot() {
            return this.supportIot;
        }

        public final Integer getUpdateBy() {
            return this.updateBy;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num2 = this.createBy;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.createTime;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.image;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num3 = this.isForbidden;
            int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str4 = this.productKey;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<ProductModelConfigDtoList> list = this.productModelConfigDtoList;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            List<ProductModelResourceDto> list2 = this.productModelResourceDtoList;
            int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<ProductModelLanguageDto> list3 = this.productModelLanguageDtoList;
            int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
            Integer num4 = this.productTypeId;
            int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
            String str5 = this.remark;
            int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
            List<String> list4 = this.saleCountries;
            int iHashCode13 = (iHashCode12 + (list4 == null ? 0 : list4.hashCode())) * 31;
            String str6 = this.serialNo;
            int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num5 = this.status;
            int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.supportAppOffline;
            int iHashCode16 = (iHashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.supportIot;
            int iHashCode17 = (iHashCode16 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Integer num8 = this.updateBy;
            int iHashCode18 = (iHashCode17 + (num8 == null ? 0 : num8.hashCode())) * 31;
            String str7 = this.updateTime;
            return iHashCode18 + (str7 != null ? str7.hashCode() : 0);
        }

        public final Integer isForbidden() {
            return this.isForbidden;
        }

        public String toString() {
            Integer num = this.id;
            String str = this.name;
            Integer num2 = this.createBy;
            String str2 = this.createTime;
            String str3 = this.image;
            Integer num3 = this.isForbidden;
            String str4 = this.productKey;
            List<ProductModelConfigDtoList> list = this.productModelConfigDtoList;
            List<ProductModelResourceDto> list2 = this.productModelResourceDtoList;
            List<ProductModelLanguageDto> list3 = this.productModelLanguageDtoList;
            Integer num4 = this.productTypeId;
            String str5 = this.remark;
            List<String> list4 = this.saleCountries;
            String str6 = this.serialNo;
            Integer num5 = this.status;
            Integer num6 = this.supportAppOffline;
            Integer num7 = this.supportIot;
            Integer num8 = this.updateBy;
            String str7 = this.updateTime;
            StringBuilder sb2 = new StringBuilder("ProductModelDto(id=");
            sb2.append(num);
            sb2.append(", name=");
            sb2.append(str);
            sb2.append(", createBy=");
            sb2.append(num2);
            sb2.append(", createTime=");
            sb2.append(str2);
            sb2.append(", image=");
            sb2.append(str3);
            sb2.append(", isForbidden=");
            sb2.append(num3);
            sb2.append(", productKey=");
            sb2.append(str4);
            sb2.append(", productModelConfigDtoList=");
            sb2.append(list);
            sb2.append(", productModelResourceDtoList=");
            sb2.append(list2);
            sb2.append(", productModelLanguageDtoList=");
            sb2.append(list3);
            sb2.append(", productTypeId=");
            sb2.append(num4);
            sb2.append(", remark=");
            sb2.append(str5);
            sb2.append(", saleCountries=");
            sb2.append(list4);
            sb2.append(", serialNo=");
            sb2.append(str6);
            sb2.append(", status=");
            sb2.append(num5);
            sb2.append(", supportAppOffline=");
            sb2.append(num6);
            sb2.append(", supportIot=");
            sb2.append(num7);
            sb2.append(", updateBy=");
            sb2.append(num8);
            sb2.append(", updateTime=");
            return d1.p(str7, ")", sb2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            h.g(dest, "dest");
            Integer num = this.id;
            if (num == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num);
            }
            dest.writeString(this.name);
            Integer num2 = this.createBy;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num2);
            }
            dest.writeString(this.createTime);
            dest.writeString(this.image);
            Integer num3 = this.isForbidden;
            if (num3 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num3);
            }
            dest.writeString(this.productKey);
            List<ProductModelConfigDtoList> list = this.productModelConfigDtoList;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                for (ProductModelConfigDtoList productModelConfigDtoList : list) {
                    if (productModelConfigDtoList == null) {
                        dest.writeInt(0);
                    } else {
                        dest.writeInt(1);
                        productModelConfigDtoList.writeToParcel(dest, flags);
                    }
                }
            }
            List<ProductModelResourceDto> list2 = this.productModelResourceDtoList;
            if (list2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list2.size());
                for (ProductModelResourceDto productModelResourceDto : list2) {
                    if (productModelResourceDto == null) {
                        dest.writeInt(0);
                    } else {
                        dest.writeInt(1);
                        productModelResourceDto.writeToParcel(dest, flags);
                    }
                }
            }
            List<ProductModelLanguageDto> list3 = this.productModelLanguageDtoList;
            if (list3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list3.size());
                for (ProductModelLanguageDto productModelLanguageDto : list3) {
                    if (productModelLanguageDto == null) {
                        dest.writeInt(0);
                    } else {
                        dest.writeInt(1);
                        productModelLanguageDto.writeToParcel(dest, flags);
                    }
                }
            }
            Integer num4 = this.productTypeId;
            if (num4 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num4);
            }
            dest.writeString(this.remark);
            dest.writeStringList(this.saleCountries);
            dest.writeString(this.serialNo);
            Integer num5 = this.status;
            if (num5 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num5);
            }
            Integer num6 = this.supportAppOffline;
            if (num6 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num6);
            }
            Integer num7 = this.supportIot;
            if (num7 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num7);
            }
            Integer num8 = this.updateBy;
            if (num8 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num8);
            }
            dest.writeString(this.updateTime);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0001IB\u009b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001fJ\u001a\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001fJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001fJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010!JÀ\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b1\u0010!J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b6\u00107R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b<\u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b=\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b>\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b?\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b@\u0010\u001fR$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\bC\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\bD\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\bE\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\bF\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\bG\u0010\u001fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010:\u001a\u0004\bH\u0010!¨\u0006J"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductTypeDto;", "Landroid/os/Parcelable;", "", "createBy", "", "createTime", "icon", "id", MapBundleKey.MapObjKey.OBJ_LEVEL, "name", "parentId", "", "Lcom/ugreen/data/NewProductsGroup$ProductTypeDto$ProductTypeLanguageDto;", "productTypeLanguageDtoList", "remark", "showInApp", Constants.SORT, "status", "updateBy", "updateTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductTypeDto;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCreateBy", "Ljava/lang/String;", "getCreateTime", "getIcon", "getId", "getLevel", "getName", "getParentId", "Ljava/util/List;", "getProductTypeLanguageDtoList", "getRemark", "getShowInApp", "getSort", "getStatus", "getUpdateBy", "getUpdateTime", "ProductTypeLanguageDto", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ProductTypeDto implements Parcelable {
        public static final Parcelable.Creator<ProductTypeDto> CREATOR = new Creator();

        @SerializedName("createBy")
        private final Integer createBy;

        @SerializedName("createTime")
        private final String createTime;

        @SerializedName("icon")
        private final String icon;

        @SerializedName("id")
        private final Integer id;

        @SerializedName(MapBundleKey.MapObjKey.OBJ_LEVEL)
        private final Integer level;

        @SerializedName("name")
        private final String name;

        @SerializedName("parentId")
        private final Integer parentId;

        @SerializedName("productTypeLanguageDtoList")
        private final List<ProductTypeLanguageDto> productTypeLanguageDtoList;

        @SerializedName("remark")
        private final String remark;

        @SerializedName("showInApp")
        private final Integer showInApp;

        @SerializedName(Constants.SORT)
        private final Integer sort;

        @SerializedName("status")
        private final Integer status;

        @SerializedName("updateBy")
        private final Integer updateBy;

        @SerializedName("updateTime")
        private final String updateTime;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ProductTypeDto> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductTypeDto createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                h.g(parcel, "parcel");
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string = parcel.readString();
                String string2 = parcel.readString();
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string3 = parcel.readString();
                Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i3 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i3);
                    for (int i10 = 0; i10 != i3; i10++) {
                        arrayList2.add(parcel.readInt() == 0 ? null : ProductTypeLanguageDto.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new ProductTypeDto(numValueOf, string, string2, numValueOf2, numValueOf3, string3, numValueOf4, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductTypeDto[] newArray(int i3) {
                return new ProductTypeDto[i3];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ|\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b0\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b1\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b3\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b4\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b5\u0010\u001a¨\u00066"}, d2 = {"Lcom/ugreen/data/NewProductsGroup$ProductTypeDto$ProductTypeLanguageDto;", "Landroid/os/Parcelable;", "", "createBy", "", "createTime", "id", "languageCode", "name", "productTypeId", "remark", "updateBy", "updateTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Lkotlin/m;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/data/NewProductsGroup$ProductTypeDto$ProductTypeLanguageDto;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCreateBy", "Ljava/lang/String;", "getCreateTime", "getId", "getLanguageCode", "getName", "getProductTypeId", "getRemark", "getUpdateBy", "getUpdateTime", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ProductTypeLanguageDto implements Parcelable {
            public static final Parcelable.Creator<ProductTypeLanguageDto> CREATOR = new Creator();

            @SerializedName("createBy")
            private final Integer createBy;

            @SerializedName("createTime")
            private final String createTime;

            @SerializedName("id")
            private final Integer id;

            @SerializedName("languageCode")
            private final String languageCode;

            @SerializedName("name")
            private final String name;

            @SerializedName("productTypeId")
            private final Integer productTypeId;

            @SerializedName("remark")
            private final String remark;

            @SerializedName("updateBy")
            private final Integer updateBy;

            @SerializedName("updateTime")
            private final String updateTime;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ProductTypeLanguageDto> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductTypeLanguageDto createFromParcel(Parcel parcel) {
                    h.g(parcel, "parcel");
                    return new ProductTypeLanguageDto(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ProductTypeLanguageDto[] newArray(int i3) {
                    return new ProductTypeLanguageDto[i3];
                }
            }

            public ProductTypeLanguageDto(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, Integer num4, String str5) {
                this.createBy = num;
                this.createTime = str;
                this.id = num2;
                this.languageCode = str2;
                this.name = str3;
                this.productTypeId = num3;
                this.remark = str4;
                this.updateBy = num4;
                this.updateTime = str5;
            }

            public static /* synthetic */ ProductTypeLanguageDto copy$default(ProductTypeLanguageDto productTypeLanguageDto, Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, Integer num4, String str5, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    num = productTypeLanguageDto.createBy;
                }
                if ((i3 & 2) != 0) {
                    str = productTypeLanguageDto.createTime;
                }
                if ((i3 & 4) != 0) {
                    num2 = productTypeLanguageDto.id;
                }
                if ((i3 & 8) != 0) {
                    str2 = productTypeLanguageDto.languageCode;
                }
                if ((i3 & 16) != 0) {
                    str3 = productTypeLanguageDto.name;
                }
                if ((i3 & 32) != 0) {
                    num3 = productTypeLanguageDto.productTypeId;
                }
                if ((i3 & 64) != 0) {
                    str4 = productTypeLanguageDto.remark;
                }
                if ((i3 & 128) != 0) {
                    num4 = productTypeLanguageDto.updateBy;
                }
                if ((i3 & 256) != 0) {
                    str5 = productTypeLanguageDto.updateTime;
                }
                Integer num5 = num4;
                String str6 = str5;
                Integer num6 = num3;
                String str7 = str4;
                String str8 = str3;
                Integer num7 = num2;
                return productTypeLanguageDto.copy(num, str, num7, str2, str8, num6, str7, num5, str6);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Integer getCreateBy() {
                return this.createBy;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCreateTime() {
                return this.createTime;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getLanguageCode() {
                return this.languageCode;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Integer getProductTypeId() {
                return this.productTypeId;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getRemark() {
                return this.remark;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final Integer getUpdateBy() {
                return this.updateBy;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getUpdateTime() {
                return this.updateTime;
            }

            public final ProductTypeLanguageDto copy(Integer createBy, String createTime, Integer id2, String languageCode, String name, Integer productTypeId, String remark, Integer updateBy, String updateTime) {
                return new ProductTypeLanguageDto(createBy, createTime, id2, languageCode, name, productTypeId, remark, updateBy, updateTime);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductTypeLanguageDto)) {
                    return false;
                }
                ProductTypeLanguageDto productTypeLanguageDto = (ProductTypeLanguageDto) other;
                return h.b(this.createBy, productTypeLanguageDto.createBy) && h.b(this.createTime, productTypeLanguageDto.createTime) && h.b(this.id, productTypeLanguageDto.id) && h.b(this.languageCode, productTypeLanguageDto.languageCode) && h.b(this.name, productTypeLanguageDto.name) && h.b(this.productTypeId, productTypeLanguageDto.productTypeId) && h.b(this.remark, productTypeLanguageDto.remark) && h.b(this.updateBy, productTypeLanguageDto.updateBy) && h.b(this.updateTime, productTypeLanguageDto.updateTime);
            }

            public final Integer getCreateBy() {
                return this.createBy;
            }

            public final String getCreateTime() {
                return this.createTime;
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getLanguageCode() {
                return this.languageCode;
            }

            public final String getName() {
                return this.name;
            }

            public final Integer getProductTypeId() {
                return this.productTypeId;
            }

            public final String getRemark() {
                return this.remark;
            }

            public final Integer getUpdateBy() {
                return this.updateBy;
            }

            public final String getUpdateTime() {
                return this.updateTime;
            }

            public int hashCode() {
                Integer num = this.createBy;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.createTime;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Integer num2 = this.id;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str2 = this.languageCode;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.name;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Integer num3 = this.productTypeId;
                int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str4 = this.remark;
                int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Integer num4 = this.updateBy;
                int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
                String str5 = this.updateTime;
                return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.createBy;
                String str = this.createTime;
                Integer num2 = this.id;
                String str2 = this.languageCode;
                String str3 = this.name;
                Integer num3 = this.productTypeId;
                String str4 = this.remark;
                Integer num4 = this.updateBy;
                String str5 = this.updateTime;
                StringBuilder sb2 = new StringBuilder("ProductTypeLanguageDto(createBy=");
                sb2.append(num);
                sb2.append(", createTime=");
                sb2.append(str);
                sb2.append(", id=");
                sb2.append(num2);
                sb2.append(", languageCode=");
                sb2.append(str2);
                sb2.append(", name=");
                sb2.append(str3);
                sb2.append(", productTypeId=");
                sb2.append(num3);
                sb2.append(", remark=");
                sb2.append(str4);
                sb2.append(", updateBy=");
                sb2.append(num4);
                sb2.append(", updateTime=");
                return d1.p(str5, ")", sb2);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                h.g(dest, "dest");
                Integer num = this.createBy;
                if (num == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num);
                }
                dest.writeString(this.createTime);
                Integer num2 = this.id;
                if (num2 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num2);
                }
                dest.writeString(this.languageCode);
                dest.writeString(this.name);
                Integer num3 = this.productTypeId;
                if (num3 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num3);
                }
                dest.writeString(this.remark);
                Integer num4 = this.updateBy;
                if (num4 == null) {
                    dest.writeInt(0);
                } else {
                    c.y(dest, 1, num4);
                }
                dest.writeString(this.updateTime);
            }
        }

        public ProductTypeDto(Integer num, String str, String str2, Integer num2, Integer num3, String str3, Integer num4, List<ProductTypeLanguageDto> list, String str4, Integer num5, Integer num6, Integer num7, Integer num8, String str5) {
            this.createBy = num;
            this.createTime = str;
            this.icon = str2;
            this.id = num2;
            this.level = num3;
            this.name = str3;
            this.parentId = num4;
            this.productTypeLanguageDtoList = list;
            this.remark = str4;
            this.showInApp = num5;
            this.sort = num6;
            this.status = num7;
            this.updateBy = num8;
            this.updateTime = str5;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCreateBy() {
            return this.createBy;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Integer getShowInApp() {
            return this.showInApp;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getSort() {
            return this.sort;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getUpdateBy() {
            return this.updateBy;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getUpdateTime() {
            return this.updateTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getParentId() {
            return this.parentId;
        }

        public final List<ProductTypeLanguageDto> component8() {
            return this.productTypeLanguageDtoList;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getRemark() {
            return this.remark;
        }

        public final ProductTypeDto copy(Integer createBy, String createTime, String icon, Integer id2, Integer level, String name, Integer parentId, List<ProductTypeLanguageDto> productTypeLanguageDtoList, String remark, Integer showInApp, Integer sort, Integer status, Integer updateBy, String updateTime) {
            return new ProductTypeDto(createBy, createTime, icon, id2, level, name, parentId, productTypeLanguageDtoList, remark, showInApp, sort, status, updateBy, updateTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductTypeDto)) {
                return false;
            }
            ProductTypeDto productTypeDto = (ProductTypeDto) other;
            return h.b(this.createBy, productTypeDto.createBy) && h.b(this.createTime, productTypeDto.createTime) && h.b(this.icon, productTypeDto.icon) && h.b(this.id, productTypeDto.id) && h.b(this.level, productTypeDto.level) && h.b(this.name, productTypeDto.name) && h.b(this.parentId, productTypeDto.parentId) && h.b(this.productTypeLanguageDtoList, productTypeDto.productTypeLanguageDtoList) && h.b(this.remark, productTypeDto.remark) && h.b(this.showInApp, productTypeDto.showInApp) && h.b(this.sort, productTypeDto.sort) && h.b(this.status, productTypeDto.status) && h.b(this.updateBy, productTypeDto.updateBy) && h.b(this.updateTime, productTypeDto.updateTime);
        }

        public final Integer getCreateBy() {
            return this.createBy;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final Integer getId() {
            return this.id;
        }

        public final Integer getLevel() {
            return this.level;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getParentId() {
            return this.parentId;
        }

        public final List<ProductTypeLanguageDto> getProductTypeLanguageDtoList() {
            return this.productTypeLanguageDtoList;
        }

        public final String getRemark() {
            return this.remark;
        }

        public final Integer getShowInApp() {
            return this.showInApp;
        }

        public final Integer getSort() {
            return this.sort;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final Integer getUpdateBy() {
            return this.updateBy;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public int hashCode() {
            Integer num = this.createBy;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.createTime;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.icon;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.id;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.level;
            int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str3 = this.name;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num4 = this.parentId;
            int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
            List<ProductTypeLanguageDto> list = this.productTypeLanguageDtoList;
            int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
            String str4 = this.remark;
            int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num5 = this.showInApp;
            int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.sort;
            int iHashCode11 = (iHashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Integer num7 = this.status;
            int iHashCode12 = (iHashCode11 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Integer num8 = this.updateBy;
            int iHashCode13 = (iHashCode12 + (num8 == null ? 0 : num8.hashCode())) * 31;
            String str5 = this.updateTime;
            return iHashCode13 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "ProductTypeDto(createBy=" + this.createBy + ", createTime=" + this.createTime + ", icon=" + this.icon + ", id=" + this.id + ", level=" + this.level + ", name=" + this.name + ", parentId=" + this.parentId + ", productTypeLanguageDtoList=" + this.productTypeLanguageDtoList + ", remark=" + this.remark + ", showInApp=" + this.showInApp + ", sort=" + this.sort + ", status=" + this.status + ", updateBy=" + this.updateBy + ", updateTime=" + this.updateTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            h.g(dest, "dest");
            Integer num = this.createBy;
            if (num == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num);
            }
            dest.writeString(this.createTime);
            dest.writeString(this.icon);
            Integer num2 = this.id;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num2);
            }
            Integer num3 = this.level;
            if (num3 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num3);
            }
            dest.writeString(this.name);
            Integer num4 = this.parentId;
            if (num4 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num4);
            }
            List<ProductTypeLanguageDto> list = this.productTypeLanguageDtoList;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                for (ProductTypeLanguageDto productTypeLanguageDto : list) {
                    if (productTypeLanguageDto == null) {
                        dest.writeInt(0);
                    } else {
                        dest.writeInt(1);
                        productTypeLanguageDto.writeToParcel(dest, flags);
                    }
                }
            }
            dest.writeString(this.remark);
            Integer num5 = this.showInApp;
            if (num5 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num5);
            }
            Integer num6 = this.sort;
            if (num6 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num6);
            }
            Integer num7 = this.status;
            if (num7 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num7);
            }
            Integer num8 = this.updateBy;
            if (num8 == null) {
                dest.writeInt(0);
            } else {
                c.y(dest, 1, num8);
            }
            dest.writeString(this.updateTime);
        }
    }

    public NewProductsGroup(List<ProductModelDto> list, List<ProductTypeDto> list2) {
        this.productModelDtoList = list;
        this.productTypeDtoList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewProductsGroup copy$default(NewProductsGroup newProductsGroup, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = newProductsGroup.productModelDtoList;
        }
        if ((i3 & 2) != 0) {
            list2 = newProductsGroup.productTypeDtoList;
        }
        return newProductsGroup.copy(list, list2);
    }

    public final List<ProductModelDto> component1() {
        return this.productModelDtoList;
    }

    public final List<ProductTypeDto> component2() {
        return this.productTypeDtoList;
    }

    public final NewProductsGroup copy(List<ProductModelDto> productModelDtoList, List<ProductTypeDto> productTypeDtoList) {
        return new NewProductsGroup(productModelDtoList, productTypeDtoList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewProductsGroup)) {
            return false;
        }
        NewProductsGroup newProductsGroup = (NewProductsGroup) other;
        return h.b(this.productModelDtoList, newProductsGroup.productModelDtoList) && h.b(this.productTypeDtoList, newProductsGroup.productTypeDtoList);
    }

    public final List<ProductModelDto> getProductModelDtoList() {
        return this.productModelDtoList;
    }

    public final List<ProductTypeDto> getProductTypeDtoList() {
        return this.productTypeDtoList;
    }

    public int hashCode() {
        List<ProductModelDto> list = this.productModelDtoList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ProductTypeDto> list2 = this.productTypeDtoList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "NewProductsGroup(productModelDtoList=" + this.productModelDtoList + ", productTypeDtoList=" + this.productTypeDtoList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        h.g(dest, "dest");
        List<ProductModelDto> list = this.productModelDtoList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (ProductModelDto productModelDto : list) {
                if (productModelDto == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    productModelDto.writeToParcel(dest, flags);
                }
            }
        }
        List<ProductTypeDto> list2 = this.productTypeDtoList;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        for (ProductTypeDto productTypeDto : list2) {
            if (productTypeDto == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                productTypeDto.writeToParcel(dest, flags);
            }
        }
    }
}
