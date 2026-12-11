package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/ugreen/data/productModelConfigBean;", "", "id", "", "confName", "", "confKey", "confValue", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getConfName", "()Ljava/lang/String;", "getConfKey", "getConfValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class productModelConfigBean {
    private final String confKey;
    private final String confName;
    private final String confValue;
    private final int id;

    public productModelConfigBean(int i3, String confName, String confKey, String confValue) {
        h.g(confName, "confName");
        h.g(confKey, "confKey");
        h.g(confValue, "confValue");
        this.id = i3;
        this.confName = confName;
        this.confKey = confKey;
        this.confValue = confValue;
    }

    public static /* synthetic */ productModelConfigBean copy$default(productModelConfigBean productmodelconfigbean, int i3, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = productmodelconfigbean.id;
        }
        if ((i10 & 2) != 0) {
            str = productmodelconfigbean.confName;
        }
        if ((i10 & 4) != 0) {
            str2 = productmodelconfigbean.confKey;
        }
        if ((i10 & 8) != 0) {
            str3 = productmodelconfigbean.confValue;
        }
        return productmodelconfigbean.copy(i3, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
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

    public final productModelConfigBean copy(int id2, String confName, String confKey, String confValue) {
        h.g(confName, "confName");
        h.g(confKey, "confKey");
        h.g(confValue, "confValue");
        return new productModelConfigBean(id2, confName, confKey, confValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof productModelConfigBean)) {
            return false;
        }
        productModelConfigBean productmodelconfigbean = (productModelConfigBean) other;
        return this.id == productmodelconfigbean.id && h.b(this.confName, productmodelconfigbean.confName) && h.b(this.confKey, productmodelconfigbean.confKey) && h.b(this.confValue, productmodelconfigbean.confValue);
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

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return this.confValue.hashCode() + o.d(o.d(Integer.hashCode(this.id) * 31, 31, this.confName), 31, this.confKey);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.confName;
        return d.k(d.n("productModelConfigBean(id=", i3, ", confName=", str, ", confKey="), this.confKey, ", confValue=", this.confValue, ")");
    }
}
