package androidx.recyclerview.widget;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0968a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13442b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13443d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C0968a)) {
                return false;
            }
            C0968a c0968a = (C0968a) obj;
            int i3 = this.f13441a;
            if (i3 != c0968a.f13441a) {
                return false;
            }
            if (i3 != 8 || Math.abs(this.f13443d - this.f13442b) != 1 || this.f13443d != c0968a.f13442b || this.f13442b != c0968a.f13443d) {
                if (this.f13443d != c0968a.f13443d || this.f13442b != c0968a.f13442b) {
                    return false;
                }
                Object obj2 = this.c;
                if (obj2 != null) {
                    if (!obj2.equals(c0968a.c)) {
                        return false;
                    }
                } else if (c0968a.c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f13441a * 31) + this.f13442b) * 31) + this.f13443d;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[");
        int i3 = this.f13441a;
        if (i3 == 1) {
            str = TmpConstant.GROUP_OP_ADD;
        } else if (i3 == 2) {
            str = "rm";
        } else if (i3 != 4) {
            str = i3 != 8 ? "??" : "mv";
        } else {
            str = MapBundleKey.OfflineMapKey.OFFLINE_UPDATE;
        }
        sb2.append(str);
        sb2.append(",s:");
        sb2.append(this.f13442b);
        sb2.append("c:");
        sb2.append(this.f13443d);
        sb2.append(",p:");
        return androidx.compose.foundation.text.o.s(sb2, this.c, "]");
    }
}
