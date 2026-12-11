package l9;

import com.ugreen.common.map.CoordType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35657a;

    static {
        int[] iArr = new int[CoordType.values().length];
        try {
            iArr[CoordType.GCJ02.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CoordType.BD09.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CoordType.WGS84.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f35657a = iArr;
    }
}
