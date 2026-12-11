package com.joygem.ai;

import androidx.compose.foundation.text.o;
import com.joygem.ai.callback.AsrTranslateCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/joygem/ai/CurrentDeviceRecordParam;", "", "recordType", "", "asrTranslateCallback", "Lcom/joygem/ai/callback/AsrTranslateCallback;", "saveFilePath", "", "(ILcom/joygem/ai/callback/AsrTranslateCallback;Ljava/lang/String;)V", "getAsrTranslateCallback", "()Lcom/joygem/ai/callback/AsrTranslateCallback;", "getRecordType", "()I", "getSaveFilePath", "()Ljava/lang/String;", "setSaveFilePath", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CurrentDeviceRecordParam {
    private final AsrTranslateCallback asrTranslateCallback;
    private final int recordType;
    private String saveFilePath;

    public CurrentDeviceRecordParam(int i3, AsrTranslateCallback asrTranslateCallback, String str) {
        h.g(asrTranslateCallback, "asrTranslateCallback");
        this.recordType = i3;
        this.asrTranslateCallback = asrTranslateCallback;
        this.saveFilePath = str;
    }

    public static /* synthetic */ CurrentDeviceRecordParam copy$default(CurrentDeviceRecordParam currentDeviceRecordParam, int i3, AsrTranslateCallback asrTranslateCallback, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = currentDeviceRecordParam.recordType;
        }
        if ((i10 & 2) != 0) {
            asrTranslateCallback = currentDeviceRecordParam.asrTranslateCallback;
        }
        if ((i10 & 4) != 0) {
            str = currentDeviceRecordParam.saveFilePath;
        }
        return currentDeviceRecordParam.copy(i3, asrTranslateCallback, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecordType() {
        return this.recordType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AsrTranslateCallback getAsrTranslateCallback() {
        return this.asrTranslateCallback;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSaveFilePath() {
        return this.saveFilePath;
    }

    public final CurrentDeviceRecordParam copy(int recordType, AsrTranslateCallback asrTranslateCallback, String saveFilePath) {
        h.g(asrTranslateCallback, "asrTranslateCallback");
        return new CurrentDeviceRecordParam(recordType, asrTranslateCallback, saveFilePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentDeviceRecordParam)) {
            return false;
        }
        CurrentDeviceRecordParam currentDeviceRecordParam = (CurrentDeviceRecordParam) other;
        return this.recordType == currentDeviceRecordParam.recordType && h.b(this.asrTranslateCallback, currentDeviceRecordParam.asrTranslateCallback) && h.b(this.saveFilePath, currentDeviceRecordParam.saveFilePath);
    }

    public final AsrTranslateCallback getAsrTranslateCallback() {
        return this.asrTranslateCallback;
    }

    public final int getRecordType() {
        return this.recordType;
    }

    public final String getSaveFilePath() {
        return this.saveFilePath;
    }

    public int hashCode() {
        int iHashCode = (this.asrTranslateCallback.hashCode() + (Integer.hashCode(this.recordType) * 31)) * 31;
        String str = this.saveFilePath;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setSaveFilePath(String str) {
        this.saveFilePath = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CurrentDeviceRecordParam(recordType=");
        sb2.append(this.recordType);
        sb2.append(", asrTranslateCallback=");
        sb2.append(this.asrTranslateCallback);
        sb2.append(", saveFilePath=");
        return o.t(sb2, this.saveFilePath, ')');
    }

    public /* synthetic */ CurrentDeviceRecordParam(int i3, AsrTranslateCallback asrTranslateCallback, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, asrTranslateCallback, (i10 & 4) != 0 ? null : str);
    }
}
