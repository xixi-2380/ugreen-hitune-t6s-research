package Y9;

import com.ugreen.track.adapter.TrackAdapterType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6366a;

    static {
        int[] iArr = new int[TrackAdapterType.values().length];
        try {
            iArr[TrackAdapterType.QT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TrackAdapterType.NO_OP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f6366a = iArr;
    }
}
