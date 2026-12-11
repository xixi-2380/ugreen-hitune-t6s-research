package p048d9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ld9/a;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", az.av, "()Ljava/lang/String;", "softwarePackageSerialNo", "f", "", "Ld9/b;", "resourcePackages", "Ljava/util/List;", az.aF, "()Ljava/util/List;", "", "state", "I", "g", "()I", ReactProgressBarViewManager.PROP_PROGRESS, "b", "", "isUpdate", "Z", "j", "()Z", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new androidx.activity.result.a(27);

    @SerializedName("isUpdate")
    private final boolean isUpdate;

    @SerializedName("name")
    private final String name;

    @SerializedName(ReactProgressBarViewManager.PROP_PROGRESS)
    private final int progress;

    @SerializedName("resourcePackages")
    private final List<b> resourcePackages;

    @SerializedName("softwarePackageSerialNo")
    private final String softwarePackageSerialNo;

    @SerializedName("state")
    private final int state;

    public a(String name, String softwarePackageSerialNo, ArrayList arrayList, int i3, int i10, boolean z10) {
        h.g(name, "name");
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        this.name = name;
        this.softwarePackageSerialNo = softwarePackageSerialNo;
        this.resourcePackages = arrayList;
        this.state = i3;
        this.progress = i10;
        this.isUpdate = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getResourcePackages() {
        return this.resourcePackages;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.name, aVar.name) && h.b(this.softwarePackageSerialNo, aVar.softwarePackageSerialNo) && h.b(this.resourcePackages, aVar.resourcePackages) && this.state == aVar.state && this.progress == aVar.progress && this.isUpdate == aVar.isUpdate;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isUpdate) + o.c(this.progress, o.c(this.state, o.e(this.resourcePackages, o.d(this.name.hashCode() * 31, 31, this.softwarePackageSerialNo), 31), 31), 31);
    }

    public final long i() {
        Iterator<T> it = this.resourcePackages.iterator();
        long fileSize = 0;
        while (it.hasNext()) {
            fileSize += ((b) it.next()).getFileSize();
        }
        return fileSize;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsUpdate() {
        return this.isUpdate;
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.softwarePackageSerialNo;
        List<b> list = this.resourcePackages;
        int i3 = this.state;
        int i10 = this.progress;
        boolean z10 = this.isUpdate;
        StringBuilder sbO = d.o("LanguagePackage(name=", str, ", softwarePackageSerialNo=", str2, ", resourcePackages=");
        sbO.append(list);
        sbO.append(", state=");
        sbO.append(i3);
        sbO.append(", progress=");
        sbO.append(i10);
        sbO.append(", isUpdate=");
        sbO.append(z10);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.softwarePackageSerialNo);
        List<b> list = this.resourcePackages;
        dest.writeInt(list.size());
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i3);
        }
        dest.writeInt(this.state);
        dest.writeInt(this.progress);
        dest.writeInt(this.isUpdate ? 1 : 0);
    }
}
