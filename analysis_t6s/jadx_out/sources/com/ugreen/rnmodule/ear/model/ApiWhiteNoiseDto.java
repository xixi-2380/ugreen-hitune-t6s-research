package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.facebook.hermes.intl.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J¡\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\tHÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019¨\u0006="}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", "", "id", "", "serialNo", "", "name", "remark", "status", "", Constants.SORT, "type", "audioFile", "isRecommend", "recommendSort", "whiteNoiseLanguageDtoList", "", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseLanguageItem;", "whiteNoiseImageDtoList", "Lcom/ugreen/rnmodule/ear/model/ApiNoiseImageItem;", "createTime", "updateTime", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;IILjava/util/List;Ljava/util/List;JJ)V", "getId", "()J", "getSerialNo", "()Ljava/lang/String;", "getName", "getRemark", "getStatus", "()I", "getSort", "getType", "getAudioFile", "getRecommendSort", "getWhiteNoiseLanguageDtoList", "()Ljava/util/List;", "getWhiteNoiseImageDtoList", "getCreateTime", "getUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApiWhiteNoiseDto {
    private final String audioFile;
    private final long createTime;
    private final long id;
    private final int isRecommend;
    private final String name;
    private final int recommendSort;
    private final String remark;
    private final String serialNo;
    private final int sort;
    private final int status;
    private final int type;
    private final long updateTime;
    private final List<ApiNoiseImageItem> whiteNoiseImageDtoList;
    private final List<ApiNoiseLanguageItem> whiteNoiseLanguageDtoList;

    public ApiWhiteNoiseDto(long j, String serialNo, String name, String remark, int i3, int i10, int i11, String audioFile, int i12, int i13, List<ApiNoiseLanguageItem> whiteNoiseLanguageDtoList, List<ApiNoiseImageItem> whiteNoiseImageDtoList, long j2, long j3) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(remark, "remark");
        h.g(audioFile, "audioFile");
        h.g(whiteNoiseLanguageDtoList, "whiteNoiseLanguageDtoList");
        h.g(whiteNoiseImageDtoList, "whiteNoiseImageDtoList");
        this.id = j;
        this.serialNo = serialNo;
        this.name = name;
        this.remark = remark;
        this.status = i3;
        this.sort = i10;
        this.type = i11;
        this.audioFile = audioFile;
        this.isRecommend = i12;
        this.recommendSort = i13;
        this.whiteNoiseLanguageDtoList = whiteNoiseLanguageDtoList;
        this.whiteNoiseImageDtoList = whiteNoiseImageDtoList;
        this.createTime = j2;
        this.updateTime = j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiWhiteNoiseDto copy$default(ApiWhiteNoiseDto apiWhiteNoiseDto, long j, String str, String str2, String str3, int i3, int i10, int i11, String str4, int i12, int i13, List list, List list2, long j2, long j3, int i14, Object obj) {
        long j9;
        long j10;
        long j11 = (i14 & 1) != 0 ? apiWhiteNoiseDto.id : j;
        String str5 = (i14 & 2) != 0 ? apiWhiteNoiseDto.serialNo : str;
        String str6 = (i14 & 4) != 0 ? apiWhiteNoiseDto.name : str2;
        String str7 = (i14 & 8) != 0 ? apiWhiteNoiseDto.remark : str3;
        int i15 = (i14 & 16) != 0 ? apiWhiteNoiseDto.status : i3;
        int i16 = (i14 & 32) != 0 ? apiWhiteNoiseDto.sort : i10;
        int i17 = (i14 & 64) != 0 ? apiWhiteNoiseDto.type : i11;
        String str8 = (i14 & 128) != 0 ? apiWhiteNoiseDto.audioFile : str4;
        int i18 = (i14 & 256) != 0 ? apiWhiteNoiseDto.isRecommend : i12;
        int i19 = (i14 & 512) != 0 ? apiWhiteNoiseDto.recommendSort : i13;
        List list3 = (i14 & 1024) != 0 ? apiWhiteNoiseDto.whiteNoiseLanguageDtoList : list;
        List list4 = (i14 & 2048) != 0 ? apiWhiteNoiseDto.whiteNoiseImageDtoList : list2;
        long j12 = (i14 & 4096) != 0 ? apiWhiteNoiseDto.createTime : j2;
        if ((i14 & 8192) != 0) {
            j10 = j12;
            j9 = apiWhiteNoiseDto.updateTime;
        } else {
            j9 = j3;
            j10 = j12;
        }
        return apiWhiteNoiseDto.copy(j11, str5, str6, str7, i15, i16, i17, str8, i18, i19, list3, list4, j10, j9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getRecommendSort() {
        return this.recommendSort;
    }

    public final List<ApiNoiseLanguageItem> component11() {
        return this.whiteNoiseLanguageDtoList;
    }

    public final List<ApiNoiseImageItem> component12() {
        return this.whiteNoiseImageDtoList;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAudioFile() {
        return this.audioFile;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getIsRecommend() {
        return this.isRecommend;
    }

    public final ApiWhiteNoiseDto copy(long id2, String serialNo, String name, String remark, int status, int sort, int type, String audioFile, int isRecommend, int recommendSort, List<ApiNoiseLanguageItem> whiteNoiseLanguageDtoList, List<ApiNoiseImageItem> whiteNoiseImageDtoList, long createTime, long updateTime) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(remark, "remark");
        h.g(audioFile, "audioFile");
        h.g(whiteNoiseLanguageDtoList, "whiteNoiseLanguageDtoList");
        h.g(whiteNoiseImageDtoList, "whiteNoiseImageDtoList");
        return new ApiWhiteNoiseDto(id2, serialNo, name, remark, status, sort, type, audioFile, isRecommend, recommendSort, whiteNoiseLanguageDtoList, whiteNoiseImageDtoList, createTime, updateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiWhiteNoiseDto)) {
            return false;
        }
        ApiWhiteNoiseDto apiWhiteNoiseDto = (ApiWhiteNoiseDto) other;
        return this.id == apiWhiteNoiseDto.id && h.b(this.serialNo, apiWhiteNoiseDto.serialNo) && h.b(this.name, apiWhiteNoiseDto.name) && h.b(this.remark, apiWhiteNoiseDto.remark) && this.status == apiWhiteNoiseDto.status && this.sort == apiWhiteNoiseDto.sort && this.type == apiWhiteNoiseDto.type && h.b(this.audioFile, apiWhiteNoiseDto.audioFile) && this.isRecommend == apiWhiteNoiseDto.isRecommend && this.recommendSort == apiWhiteNoiseDto.recommendSort && h.b(this.whiteNoiseLanguageDtoList, apiWhiteNoiseDto.whiteNoiseLanguageDtoList) && h.b(this.whiteNoiseImageDtoList, apiWhiteNoiseDto.whiteNoiseImageDtoList) && this.createTime == apiWhiteNoiseDto.createTime && this.updateTime == apiWhiteNoiseDto.updateTime;
    }

    public final String getAudioFile() {
        return this.audioFile;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRecommendSort() {
        return this.recommendSort;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSerialNo() {
        return this.serialNo;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final List<ApiNoiseImageItem> getWhiteNoiseImageDtoList() {
        return this.whiteNoiseImageDtoList;
    }

    public final List<ApiNoiseLanguageItem> getWhiteNoiseLanguageDtoList() {
        return this.whiteNoiseLanguageDtoList;
    }

    public int hashCode() {
        return Long.hashCode(this.updateTime) + d1.d(o.e(this.whiteNoiseImageDtoList, o.e(this.whiteNoiseLanguageDtoList, o.c(this.recommendSort, o.c(this.isRecommend, o.d(o.c(this.type, o.c(this.sort, o.c(this.status, o.d(o.d(o.d(Long.hashCode(this.id) * 31, 31, this.serialNo), 31, this.name), 31, this.remark), 31), 31), 31), 31, this.audioFile), 31), 31), 31), 31), 31, this.createTime);
    }

    public final int isRecommend() {
        return this.isRecommend;
    }

    public String toString() {
        long j = this.id;
        String str = this.serialNo;
        String str2 = this.name;
        String str3 = this.remark;
        int i3 = this.status;
        int i10 = this.sort;
        int i11 = this.type;
        String str4 = this.audioFile;
        int i12 = this.isRecommend;
        int i13 = this.recommendSort;
        List<ApiNoiseLanguageItem> list = this.whiteNoiseLanguageDtoList;
        List<ApiNoiseImageItem> list2 = this.whiteNoiseImageDtoList;
        long j2 = this.createTime;
        long j3 = this.updateTime;
        StringBuilder sb2 = new StringBuilder("ApiWhiteNoiseDto(id=");
        sb2.append(j);
        sb2.append(", serialNo=");
        sb2.append(str);
        c.C(sb2, ", name=", str2, ", remark=", str3);
        sb2.append(", status=");
        sb2.append(i3);
        sb2.append(", sort=");
        sb2.append(i10);
        sb2.append(", type=");
        sb2.append(i11);
        sb2.append(", audioFile=");
        sb2.append(str4);
        sb2.append(", isRecommend=");
        sb2.append(i12);
        sb2.append(", recommendSort=");
        sb2.append(i13);
        sb2.append(", whiteNoiseLanguageDtoList=");
        sb2.append(list);
        sb2.append(", whiteNoiseImageDtoList=");
        sb2.append(list2);
        d1.C(sb2, ", createTime=", j2, ", updateTime=");
        return c.n(sb2, ")", j3);
    }
}
