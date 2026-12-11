package com.joygem.ai.callback;

import androidx.compose.foundation.text.o;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/joygem/ai/callback/AsrTranslateData;", "", "isDefinite", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "text", "", "(Ljava/lang/Boolean;ILjava/lang/String;)V", "getIndex", "()I", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;ILjava/lang/String;)Lcom/joygem/ai/callback/AsrTranslateData;", "equals", "other", "hashCode", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AsrTranslateData {
    private final int index;
    private final Boolean isDefinite;
    private final String text;

    public AsrTranslateData(Boolean bool, int i3, String text) {
        h.g(text, "text");
        this.isDefinite = bool;
        this.index = i3;
        this.text = text;
    }

    public static /* synthetic */ AsrTranslateData copy$default(AsrTranslateData asrTranslateData, Boolean bool, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = asrTranslateData.isDefinite;
        }
        if ((i10 & 2) != 0) {
            i3 = asrTranslateData.index;
        }
        if ((i10 & 4) != 0) {
            str = asrTranslateData.text;
        }
        return asrTranslateData.copy(bool, i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsDefinite() {
        return this.isDefinite;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final AsrTranslateData copy(Boolean isDefinite, int index, String text) {
        h.g(text, "text");
        return new AsrTranslateData(isDefinite, index, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AsrTranslateData)) {
            return false;
        }
        AsrTranslateData asrTranslateData = (AsrTranslateData) other;
        return h.b(this.isDefinite, asrTranslateData.isDefinite) && this.index == asrTranslateData.index && h.b(this.text, asrTranslateData.text);
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Boolean bool = this.isDefinite;
        return this.text.hashCode() + o.c(this.index, (bool == null ? 0 : bool.hashCode()) * 31, 31);
    }

    public final Boolean isDefinite() {
        return this.isDefinite;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AsrTranslateData(isDefinite=");
        sb2.append(this.isDefinite);
        sb2.append(", index=");
        sb2.append(this.index);
        sb2.append(", text=");
        return o.t(sb2, this.text, ')');
    }
}
