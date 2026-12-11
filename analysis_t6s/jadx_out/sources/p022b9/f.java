package p022b9;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.hermes.intl.Constants;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lb9/f;", "", "", "id", "I", az.av, "()I", "", "name", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lb9/h;", "subGroups", "Ljava/util/List;", LinkFormat.DOMAIN, "()Ljava/util/List;", Constants.SORT, az.aF, "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class f {

    @SerializedName("id")
    private final int id;

    @SerializedName("name")
    private final String name;

    @SerializedName(Constants.SORT)
    private final int sort;

    @SerializedName("subGroups")
    private final List<h> subGroups;

    public f(int i3, int i10, String name, List list) {
        h.g(name, "name");
        this.id = i3;
        this.name = name;
        this.subGroups = list;
        this.sort = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getSubGroups() {
        return this.subGroups;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.id == fVar.id && h.b(this.name, fVar.name) && h.b(this.subGroups, fVar.subGroups) && this.sort == fVar.sort;
    }

    public final int hashCode() {
        return Integer.hashCode(this.sort) + o.e(this.subGroups, o.d(Integer.hashCode(this.id) * 31, 31, this.name), 31);
    }

    public final String toString() {
        int i3 = this.id;
        String str = this.name;
        List<h> list = this.subGroups;
        int i10 = this.sort;
        StringBuilder sbN = d.n("ProductGroup(id=", i3, ", name=", str, ", subGroups=");
        sbN.append(list);
        sbN.append(", sort=");
        sbN.append(i10);
        sbN.append(")");
        return sbN.toString();
    }
}
