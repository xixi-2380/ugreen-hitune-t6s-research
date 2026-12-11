package p022b9;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.a;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import com.luck.picture.lib.config.PictureMimeType;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\rR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\rR\u001c\u0010 \u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\rR\u001c\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR\u001c\u0010$\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b%\u0010\rR\u001c\u0010&\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\rR\u001c\u0010(\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u000b\u001a\u0004\b)\u0010\rR\u001c\u0010*\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR\u001c\u0010,\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u000b\u001a\u0004\b-\u0010\rR\u001c\u0010.\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u000b\u001a\u0004\b/\u0010\rR\u001c\u00100\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u000b\u001a\u0004\b1\u0010\rR\u001c\u00102\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\b3\u0010\rR\u001c\u00104\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b5\u0010\rR\u001c\u00106\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010\u000b\u001a\u0004\b7\u0010\rR\u001c\u00108\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u000b\u001a\u0004\b9\u0010\rR\u001c\u0010:\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010\u000b\u001a\u0004\b;\u0010\rR\u001c\u0010<\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b=\u0010\rR\u001c\u0010>\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b?\u0010\rR\u001c\u0010@\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u000b\u001a\u0004\bA\u0010\rR\u001c\u0010B\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010\u000b\u001a\u0004\bC\u0010\r¨\u0006D"}, d2 = {"Lb9/g;", "Landroid/os/Parcelable;", "", "id", "I", "g", "()I", "categoryId", az.aF, "", "serialNo", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "name", "n", PictureMimeType.MIME_TYPE_PREFIX_IMAGE, az.aC, "supportAppOffline", "getSupportAppOffline", "supportIot", "getSupportIot", "productType", "Ljava/lang/Integer;", "r", "()Ljava/lang/Integer;", "deviceType", "getDeviceType", "instructionZhSid", "m", "instructionZhName", "l", "instructionEnSid", "k", "instructionEnName", "j", "pairingModeTitleSid", "q", "pairingModeTitleKey", "getPairingModeTitleKey", "pairingModeTitleName", "getPairingModeTitleName", "pairingModeContentSid", "o", "pairingModeContentKey", "getPairingModeContentKey", "pairingModeContentName", "getPairingModeContentName", "pairingModeImageSid", "p", "pairingModeImageKey", "getPairingModeImageKey", "pairingModeImageName", "getPairingModeImageName", "btNotFindDeviceImageSid", "b", "btNotFindDeviceImageKey", "getBtNotFindDeviceImageKey", "btNotFindDeviceImageName", "getBtNotFindDeviceImageName", "btNotFindDeviceContentSid", az.av, "btNotFindDeviceContentKey", "getBtNotFindDeviceContentKey", "btNotFindDeviceContentName", "getBtNotFindDeviceContentName", "enablePairModeGuide", "f", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a(10);

    @SerializedName("btNotFindDeviceContentKey")
    private final String btNotFindDeviceContentKey;

    @SerializedName("btNotFindDeviceContentName")
    private final String btNotFindDeviceContentName;

    @SerializedName("btNotFindDeviceContentSid")
    private final String btNotFindDeviceContentSid;

    @SerializedName("btNotFindDeviceImageKey")
    private final String btNotFindDeviceImageKey;

    @SerializedName("btNotFindDeviceImageName")
    private final String btNotFindDeviceImageName;

    @SerializedName("btNotFindDeviceImageSid")
    private final String btNotFindDeviceImageSid;

    @SerializedName("categoryId")
    private final int categoryId;

    @SerializedName("deviceType")
    private final String deviceType;

    @SerializedName("enablePairModeGuide")
    private final String enablePairModeGuide;

    @SerializedName("id")
    private final int id;

    @SerializedName(PictureMimeType.MIME_TYPE_PREFIX_IMAGE)
    private final String image;

    @SerializedName("instructionEnName")
    private final String instructionEnName;

    @SerializedName("instructionEnSid")
    private final String instructionEnSid;

    @SerializedName("instructionZhName")
    private final String instructionZhName;

    @SerializedName("instructionZhSid")
    private final String instructionZhSid;

    @SerializedName("name")
    private final String name;

    @SerializedName("pairingModeContentKey")
    private final String pairingModeContentKey;

    @SerializedName("pairingModeContentName")
    private final String pairingModeContentName;

    @SerializedName("pairingModeContentSid")
    private final String pairingModeContentSid;

    @SerializedName("pairingModeImageKey")
    private final String pairingModeImageKey;

    @SerializedName("pairingModeImageName")
    private final String pairingModeImageName;

    @SerializedName("pairingModeImageSid")
    private final String pairingModeImageSid;

    @SerializedName("pairingModeTitleKey")
    private final String pairingModeTitleKey;

    @SerializedName("pairingModeTitleName")
    private final String pairingModeTitleName;

    @SerializedName("pairingModeTitleSid")
    private final String pairingModeTitleSid;

    @SerializedName("productType")
    private final Integer productType;

    @SerializedName("serialNo")
    private final String serialNo;

    @SerializedName("supportAppOffline")
    private final int supportAppOffline;

    @SerializedName("supportIot")
    private final int supportIot;

    public g(int i3, int i10, String serialNo, String name, String image, int i11, int i12, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(image, "image");
        this.id = i3;
        this.categoryId = i10;
        this.serialNo = serialNo;
        this.name = name;
        this.image = image;
        this.supportAppOffline = i11;
        this.supportIot = i12;
        this.productType = num;
        this.deviceType = str;
        this.instructionZhSid = str2;
        this.instructionZhName = str3;
        this.instructionEnSid = str4;
        this.instructionEnName = str5;
        this.pairingModeTitleSid = str6;
        this.pairingModeTitleKey = str7;
        this.pairingModeTitleName = str8;
        this.pairingModeContentSid = str9;
        this.pairingModeContentKey = str10;
        this.pairingModeContentName = str11;
        this.pairingModeImageSid = str12;
        this.pairingModeImageKey = str13;
        this.pairingModeImageName = str14;
        this.btNotFindDeviceImageSid = str15;
        this.btNotFindDeviceImageKey = str16;
        this.btNotFindDeviceImageName = str17;
        this.btNotFindDeviceContentSid = str18;
        this.btNotFindDeviceContentKey = str19;
        this.btNotFindDeviceContentName = str20;
        this.enablePairModeGuide = str21;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBtNotFindDeviceContentSid() {
        return this.btNotFindDeviceContentSid;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBtNotFindDeviceImageSid() {
        return this.btNotFindDeviceImageSid;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCategoryId() {
        return this.categoryId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.id == gVar.id && this.categoryId == gVar.categoryId && h.b(this.serialNo, gVar.serialNo) && h.b(this.name, gVar.name) && h.b(this.image, gVar.image) && this.supportAppOffline == gVar.supportAppOffline && this.supportIot == gVar.supportIot && h.b(this.productType, gVar.productType) && h.b(this.deviceType, gVar.deviceType) && h.b(this.instructionZhSid, gVar.instructionZhSid) && h.b(this.instructionZhName, gVar.instructionZhName) && h.b(this.instructionEnSid, gVar.instructionEnSid) && h.b(this.instructionEnName, gVar.instructionEnName) && h.b(this.pairingModeTitleSid, gVar.pairingModeTitleSid) && h.b(this.pairingModeTitleKey, gVar.pairingModeTitleKey) && h.b(this.pairingModeTitleName, gVar.pairingModeTitleName) && h.b(this.pairingModeContentSid, gVar.pairingModeContentSid) && h.b(this.pairingModeContentKey, gVar.pairingModeContentKey) && h.b(this.pairingModeContentName, gVar.pairingModeContentName) && h.b(this.pairingModeImageSid, gVar.pairingModeImageSid) && h.b(this.pairingModeImageKey, gVar.pairingModeImageKey) && h.b(this.pairingModeImageName, gVar.pairingModeImageName) && h.b(this.btNotFindDeviceImageSid, gVar.btNotFindDeviceImageSid) && h.b(this.btNotFindDeviceImageKey, gVar.btNotFindDeviceImageKey) && h.b(this.btNotFindDeviceImageName, gVar.btNotFindDeviceImageName) && h.b(this.btNotFindDeviceContentSid, gVar.btNotFindDeviceContentSid) && h.b(this.btNotFindDeviceContentKey, gVar.btNotFindDeviceContentKey) && h.b(this.btNotFindDeviceContentName, gVar.btNotFindDeviceContentName) && h.b(this.enablePairModeGuide, gVar.enablePairModeGuide);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEnablePairModeGuide() {
        return this.enablePairModeGuide;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final int hashCode() {
        int iC = o.c(this.supportIot, o.c(this.supportAppOffline, o.d(o.d(o.d(o.c(this.categoryId, Integer.hashCode(this.id) * 31, 31), 31, this.serialNo), 31, this.name), 31, this.image), 31), 31);
        Integer num = this.productType;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.deviceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.instructionZhSid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instructionZhName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instructionEnSid;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.instructionEnName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pairingModeTitleSid;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pairingModeTitleKey;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pairingModeTitleName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pairingModeContentSid;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pairingModeContentKey;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pairingModeContentName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.pairingModeImageSid;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pairingModeImageKey;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.pairingModeImageName;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.btNotFindDeviceImageSid;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.btNotFindDeviceImageKey;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.btNotFindDeviceImageName;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.btNotFindDeviceContentSid;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.btNotFindDeviceContentKey;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.btNotFindDeviceContentName;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.enablePairModeGuide;
        return iHashCode21 + (str21 != null ? str21.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getInstructionEnName() {
        return this.instructionEnName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getInstructionEnSid() {
        return this.instructionEnSid;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getInstructionZhName() {
        return this.instructionZhName;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getInstructionZhSid() {
        return this.instructionZhSid;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getPairingModeContentSid() {
        return this.pairingModeContentSid;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getPairingModeImageSid() {
        return this.pairingModeImageSid;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getPairingModeTitleSid() {
        return this.pairingModeTitleSid;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Integer getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    public final String toString() {
        int i3 = this.id;
        int i10 = this.categoryId;
        String str = this.serialNo;
        String str2 = this.name;
        String str3 = this.image;
        int i11 = this.supportAppOffline;
        int i12 = this.supportIot;
        Integer num = this.productType;
        String str4 = this.deviceType;
        String str5 = this.instructionZhSid;
        String str6 = this.instructionZhName;
        String str7 = this.instructionEnSid;
        String str8 = this.instructionEnName;
        String str9 = this.pairingModeTitleSid;
        String str10 = this.pairingModeTitleKey;
        String str11 = this.pairingModeTitleName;
        String str12 = this.pairingModeContentSid;
        String str13 = this.pairingModeContentKey;
        String str14 = this.pairingModeContentName;
        String str15 = this.pairingModeImageSid;
        String str16 = this.pairingModeImageKey;
        String str17 = this.pairingModeImageName;
        String str18 = this.btNotFindDeviceImageSid;
        String str19 = this.btNotFindDeviceImageKey;
        String str20 = this.btNotFindDeviceImageName;
        String str21 = this.btNotFindDeviceContentSid;
        String str22 = this.btNotFindDeviceContentKey;
        String str23 = this.btNotFindDeviceContentName;
        String str24 = this.enablePairModeGuide;
        StringBuilder sbL = d.l(i3, i10, "ProductItem(id=", ", categoryId=", ", serialNo=");
        c.C(sbL, str, ", name=", str2, ", image=");
        c.v(i11, str3, ", supportAppOffline=", ", supportIot=", sbL);
        sbL.append(i12);
        sbL.append(", productType=");
        sbL.append(num);
        sbL.append(", deviceType=");
        c.C(sbL, str4, ", instructionZhSid=", str5, ", instructionZhName=");
        c.C(sbL, str6, ", instructionEnSid=", str7, ", instructionEnName=");
        c.C(sbL, str8, ", pairingModeTitleSid=", str9, ", pairingModeTitleKey=");
        c.C(sbL, str10, ", pairingModeTitleName=", str11, ", pairingModeContentSid=");
        c.C(sbL, str12, ", pairingModeContentKey=", str13, ", pairingModeContentName=");
        c.C(sbL, str14, ", pairingModeImageSid=", str15, ", pairingModeImageKey=");
        c.C(sbL, str16, ", pairingModeImageName=", str17, ", btNotFindDeviceImageSid=");
        c.C(sbL, str18, ", btNotFindDeviceImageKey=", str19, ", btNotFindDeviceImageName=");
        c.C(sbL, str20, ", btNotFindDeviceContentSid=", str21, ", btNotFindDeviceContentKey=");
        c.C(sbL, str22, ", btNotFindDeviceContentName=", str23, ", enablePairModeGuide=");
        return d1.p(str24, ")", sbL);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeInt(this.id);
        dest.writeInt(this.categoryId);
        dest.writeString(this.serialNo);
        dest.writeString(this.name);
        dest.writeString(this.image);
        dest.writeInt(this.supportAppOffline);
        dest.writeInt(this.supportIot);
        Integer num = this.productType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            c.y(dest, 1, num);
        }
        dest.writeString(this.deviceType);
        dest.writeString(this.instructionZhSid);
        dest.writeString(this.instructionZhName);
        dest.writeString(this.instructionEnSid);
        dest.writeString(this.instructionEnName);
        dest.writeString(this.pairingModeTitleSid);
        dest.writeString(this.pairingModeTitleKey);
        dest.writeString(this.pairingModeTitleName);
        dest.writeString(this.pairingModeContentSid);
        dest.writeString(this.pairingModeContentKey);
        dest.writeString(this.pairingModeContentName);
        dest.writeString(this.pairingModeImageSid);
        dest.writeString(this.pairingModeImageKey);
        dest.writeString(this.pairingModeImageName);
        dest.writeString(this.btNotFindDeviceImageSid);
        dest.writeString(this.btNotFindDeviceImageKey);
        dest.writeString(this.btNotFindDeviceImageName);
        dest.writeString(this.btNotFindDeviceContentSid);
        dest.writeString(this.btNotFindDeviceContentKey);
        dest.writeString(this.btNotFindDeviceContentName);
        dest.writeString(this.enablePairModeGuide);
    }
}
