package com.ugreen.rnmodule.ear.model;

import com.baidu.platform.comapi.map.MapController;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/WhiteNoiseItemDownloadData;", "", "Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", MapController.ITEM_LAYER_TAG, "", "filePath", "<init>", "(Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;Ljava/lang/String;)V", "component1", "()Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;Ljava/lang/String;)Lcom/ugreen/rnmodule/ear/model/WhiteNoiseItemDownloadData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ugreen/rnmodule/ear/model/ApiWhiteNoiseDto;", "getItem", "Ljava/lang/String;", "getFilePath", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WhiteNoiseItemDownloadData {
    private final String filePath;
    private final ApiWhiteNoiseDto item;

    public WhiteNoiseItemDownloadData(ApiWhiteNoiseDto item, String filePath) {
        h.g(item, "item");
        h.g(filePath, "filePath");
        this.item = item;
        this.filePath = filePath;
    }

    public static /* synthetic */ WhiteNoiseItemDownloadData copy$default(WhiteNoiseItemDownloadData whiteNoiseItemDownloadData, ApiWhiteNoiseDto apiWhiteNoiseDto, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            apiWhiteNoiseDto = whiteNoiseItemDownloadData.item;
        }
        if ((i3 & 2) != 0) {
            str = whiteNoiseItemDownloadData.filePath;
        }
        return whiteNoiseItemDownloadData.copy(apiWhiteNoiseDto, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApiWhiteNoiseDto getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final WhiteNoiseItemDownloadData copy(ApiWhiteNoiseDto item, String filePath) {
        h.g(item, "item");
        h.g(filePath, "filePath");
        return new WhiteNoiseItemDownloadData(item, filePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhiteNoiseItemDownloadData)) {
            return false;
        }
        WhiteNoiseItemDownloadData whiteNoiseItemDownloadData = (WhiteNoiseItemDownloadData) other;
        return h.b(this.item, whiteNoiseItemDownloadData.item) && h.b(this.filePath, whiteNoiseItemDownloadData.filePath);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final ApiWhiteNoiseDto getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.filePath.hashCode() + (this.item.hashCode() * 31);
    }

    public String toString() {
        return "WhiteNoiseItemDownloadData(item=" + this.item + ", filePath=" + this.filePath + ")";
    }
}
