package p048d9;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.a;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0016\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ld9/b;", "Landroid/os/Parcelable;", "", "softwareSerialNo", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "", "fileSize", "J", "f", "()J", "fileMd5", az.aF, "eTag", "b", "fileUrl", "g", "resourceType", az.aC, "versionCode", "l", "downloadedSize", az.av, "", "state", "I", "k", "()I", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a(28);

    @SerializedName("downloadedSize")
    private final long downloadedSize;

    @SerializedName("eTag")
    private final String eTag;

    @SerializedName("fileMd5")
    private final String fileMd5;

    @SerializedName("fileSize")
    private final long fileSize;

    @SerializedName("fileUrl")
    private final String fileUrl;

    @SerializedName("resourceType")
    private final String resourceType;

    @SerializedName("softwareSerialNo")
    private final String softwareSerialNo;

    @SerializedName("state")
    private final int state;

    @SerializedName("versionCode")
    private final long versionCode;

    public b(String softwareSerialNo, long j, String fileMd5, String eTag, String fileUrl, String resourceType, long j2, long j3, int i3) {
        h.g(softwareSerialNo, "softwareSerialNo");
        h.g(fileMd5, "fileMd5");
        h.g(eTag, "eTag");
        h.g(fileUrl, "fileUrl");
        h.g(resourceType, "resourceType");
        this.softwareSerialNo = softwareSerialNo;
        this.fileSize = j;
        this.fileMd5 = fileMd5;
        this.eTag = eTag;
        this.fileUrl = fileUrl;
        this.resourceType = resourceType;
        this.versionCode = j2;
        this.downloadedSize = j3;
        this.state = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDownloadedSize() {
        return this.downloadedSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.softwareSerialNo, bVar.softwareSerialNo) && this.fileSize == bVar.fileSize && h.b(this.fileMd5, bVar.fileMd5) && h.b(this.eTag, bVar.eTag) && h.b(this.fileUrl, bVar.fileUrl) && h.b(this.resourceType, bVar.resourceType) && this.versionCode == bVar.versionCode && this.downloadedSize == bVar.downloadedSize && this.state == bVar.state;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final int hashCode() {
        return Integer.hashCode(this.state) + d1.d(d1.d(o.d(o.d(o.d(o.d(d1.d(this.softwareSerialNo.hashCode() * 31, 31, this.fileSize), 31, this.fileMd5), 31, this.eTag), 31, this.fileUrl), 31, this.resourceType), 31, this.versionCode), 31, this.downloadedSize);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getResourceType() {
        return this.resourceType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSoftwareSerialNo() {
        return this.softwareSerialNo;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String toString() {
        String str = this.softwareSerialNo;
        long j = this.fileSize;
        String str2 = this.fileMd5;
        String str3 = this.eTag;
        String str4 = this.fileUrl;
        String str5 = this.resourceType;
        long j2 = this.versionCode;
        long j3 = this.downloadedSize;
        int i3 = this.state;
        StringBuilder sb2 = new StringBuilder("ResourcePackage(softwareSerialNo=");
        sb2.append(str);
        sb2.append(", fileSize=");
        sb2.append(j);
        c.C(sb2, ", fileMd5=", str2, ", eTag=", str3);
        c.C(sb2, ", fileUrl=", str4, ", resourceType=", str5);
        d1.C(sb2, ", versionCode=", j2, ", downloadedSize=");
        sb2.append(j3);
        sb2.append(", state=");
        sb2.append(i3);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.softwareSerialNo);
        dest.writeLong(this.fileSize);
        dest.writeString(this.fileMd5);
        dest.writeString(this.eTag);
        dest.writeString(this.fileUrl);
        dest.writeString(this.resourceType);
        dest.writeLong(this.versionCode);
        dest.writeLong(this.downloadedSize);
        dest.writeInt(this.state);
    }
}
