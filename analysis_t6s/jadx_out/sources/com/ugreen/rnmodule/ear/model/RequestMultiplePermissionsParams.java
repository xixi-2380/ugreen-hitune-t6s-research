package com.ugreen.rnmodule.ear.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/RequestMultiplePermissionsParams;", "", "types", "", "", "rationale", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTypes", "()Ljava/util/List;", "getRationale", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RequestMultiplePermissionsParams {
    private final String rationale;
    private final List<String> types;

    public RequestMultiplePermissionsParams(List<String> types, String str) {
        h.g(types, "types");
        this.types = types;
        this.rationale = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestMultiplePermissionsParams copy$default(RequestMultiplePermissionsParams requestMultiplePermissionsParams, List list, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = requestMultiplePermissionsParams.types;
        }
        if ((i3 & 2) != 0) {
            str = requestMultiplePermissionsParams.rationale;
        }
        return requestMultiplePermissionsParams.copy(list, str);
    }

    public final List<String> component1() {
        return this.types;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRationale() {
        return this.rationale;
    }

    public final RequestMultiplePermissionsParams copy(List<String> types, String rationale) {
        h.g(types, "types");
        return new RequestMultiplePermissionsParams(types, rationale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestMultiplePermissionsParams)) {
            return false;
        }
        RequestMultiplePermissionsParams requestMultiplePermissionsParams = (RequestMultiplePermissionsParams) other;
        return h.b(this.types, requestMultiplePermissionsParams.types) && h.b(this.rationale, requestMultiplePermissionsParams.rationale);
    }

    public final String getRationale() {
        return this.rationale;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int iHashCode = this.types.hashCode() * 31;
        String str = this.rationale;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RequestMultiplePermissionsParams(types=" + this.types + ", rationale=" + this.rationale + ")";
    }

    public /* synthetic */ RequestMultiplePermissionsParams(List list, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i3 & 2) != 0 ? null : str);
    }
}
