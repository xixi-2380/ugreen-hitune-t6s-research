package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f19533b = new m(2);
    public static final m c = new m(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f19534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f19535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f19536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N1.f f19537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f19538h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19539a;

    static {
        m mVar = new m(1);
        f19534d = mVar;
        f19535e = new m(3);
        f19536f = mVar;
        f19537g = N1.f.a(mVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f19538h = true;
    }

    public /* synthetic */ m(int i3) {
        this.f19539a = i3;
    }

    public final DownsampleStrategy$SampleSizeRounding a(int i3, int i10, int i11, int i12) {
        switch (this.f19539a) {
            case 0:
                return b(i3, i10, i11, i12) == 1.0f ? DownsampleStrategy$SampleSizeRounding.QUALITY : f19533b.a(i3, i10, i11, i12);
            case 1:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
            case 2:
                return f19538h ? DownsampleStrategy$SampleSizeRounding.QUALITY : DownsampleStrategy$SampleSizeRounding.MEMORY;
            default:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
        }
    }

    public final float b(int i3, int i10, int i11, int i12) {
        switch (this.f19539a) {
            case 0:
                return Math.min(1.0f, f19533b.b(i3, i10, i11, i12));
            case 1:
                return Math.max(i11 / i3, i12 / i10);
            case 2:
                if (f19538h) {
                    return Math.min(i11 / i3, i12 / i10);
                }
                int iMax = Math.max(i10 / i12, i3 / i11);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
