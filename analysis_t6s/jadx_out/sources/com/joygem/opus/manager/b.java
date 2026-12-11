package com.joygem.opus.manager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OpusController f23684b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f23685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f23687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f23688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f23689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ OpusSwitchFileCallback f23690i;

    public /* synthetic */ b(OpusController opusController, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12) {
        this.f23683a = i12;
        this.f23684b = opusController;
        this.c = str;
        this.f23685d = str2;
        this.f23686e = j;
        this.f23687f = i3;
        this.f23688g = i10;
        this.f23689h = i11;
        this.f23690i = opusSwitchFileCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23683a) {
            case 0:
                OpusController.nativeEncodePcmFileToOpusFile$lambda$2(this.f23684b, this.c, this.f23685d, this.f23686e, this.f23687f, this.f23688g, this.f23689h, this.f23690i);
                break;
            case 1:
                OpusController.encodePcmFileToOpusFile$lambda$3(this.f23684b, this.c, this.f23685d, this.f23686e, this.f23687f, this.f23688g, this.f23689h, this.f23690i);
                break;
            case 2:
                OpusController.decodeOpusFileToPcmFile$lambda$5(this.f23684b, this.c, this.f23685d, this.f23686e, this.f23687f, this.f23688g, this.f23689h, this.f23690i);
                break;
            default:
                OpusController.nativeDecodeOpusFileToPcmFile$lambda$4(this.f23684b, this.c, this.f23685d, this.f23686e, this.f23687f, this.f23688g, this.f23689h, this.f23690i);
                break;
        }
    }
}
