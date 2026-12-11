package p022b9;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.modules.dialog.AlertFragment;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lb9/h;", "", "", "id", "Ljava/lang/Integer;", az.av, "()Ljava/lang/Integer;", "parentId", "I", "getParentId", "()I", "", "name", "Ljava/lang/String;", az.aF, "()Ljava/lang/String;", "", "Lb9/g;", AlertFragment.ARG_ITEMS, "Ljava/util/List;", "b", "()Ljava/util/List;", Constants.SORT, LinkFormat.DOMAIN, "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class h {

    @SerializedName("id")
    private final Integer id;

    @SerializedName(AlertFragment.ARG_ITEMS)
    private final List<g> items;

    @SerializedName("name")
    private final String name;

    @SerializedName("parentId")
    private final int parentId;

    @SerializedName(Constants.SORT)
    private final int sort;

    public h(Integer num, int i3, String str, List list, int i10) {
        this.id = num;
        this.parentId = i3;
        this.name = str;
        this.items = list;
        this.sort = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.h.b(this.id, hVar.id) && this.parentId == hVar.parentId && kotlin.jvm.internal.h.b(this.name, hVar.name) && kotlin.jvm.internal.h.b(this.items, hVar.items) && this.sort == hVar.sort;
    }

    public final int hashCode() {
        Integer num = this.id;
        int iC = o.c(this.parentId, (num == null ? 0 : num.hashCode()) * 31, 31);
        String str = this.name;
        return Integer.hashCode(this.sort) + o.e(this.items, (iC + (str != null ? str.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        Integer num = this.id;
        int i3 = this.parentId;
        String str = this.name;
        List<g> list = this.items;
        int i10 = this.sort;
        StringBuilder sb2 = new StringBuilder("ProductSubGroup(id=");
        sb2.append(num);
        sb2.append(", parentId=");
        sb2.append(i3);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", items=");
        sb2.append(list);
        sb2.append(", sort=");
        return o.p(sb2, i10, ")");
    }
}
