package B4;

import android.graphics.SurfaceTexture;
import android.media.AudioRecord;
import android.os.Process;
import android.view.Surface;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.google.android.exoplayer2.b0;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.common.collect.AbstractC1187a2;
import com.google.common.collect.ImmutableList;
import com.jieli.lib.gif.GifConverter;
import com.jieli.lib.gif.GifError;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.zip.ZipInputStream;
import okhttp3.Call;
import okio.ByteString;

/* JADX INFO: renamed from: B4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0163c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f230b;

    public /* synthetic */ RunnableC0163c(C0164d c0164d, int i3, long j, long j2) {
        this.f229a = 0;
        this.f230b = c0164d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        org.bouncycastle.jcajce.util.a aVar;
        switch (this.f229a) {
            case 0:
                M3.b bVar = ((C0164d) this.f230b).f232b;
                He.d dVar = bVar.c;
                bVar.F(bVar.C(((ImmutableList) dVar.f2553b).isEmpty() ? null : (p146l4.q) AbstractC1187a2.C((ImmutableList) dVar.f2553b)), 1006, new M3.a(7));
                break;
            case 1:
                E4.l lVar = (E4.l) this.f230b;
                Surface surface = lVar.f1293h;
                if (surface != null) {
                    Iterator it = lVar.f1287a.iterator();
                    while (it.hasNext()) {
                        ((b0) it.next()).f20738a.I1(null);
                    }
                }
                SurfaceTexture surfaceTexture = lVar.f1292g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                lVar.f1292g = null;
                lVar.f1293h = null;
                break;
            case 2:
                Ee.l lVar2 = (Ee.l) this.f230b;
                int i3 = Ee.l.j;
                try {
                    byte[] bArr = new byte[i3];
                    lVar2.f1489a.startRecording();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (lVar2.c) {
                        lVar2.f1489a.read(bArr, 0, i3);
                        byteArrayOutputStream.write(bArr);
                        lVar2.f1494g.write(bArr, 0, i3);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        p169n2.a.b("audioRecord", "byteArray--" + byteArray.length);
                        if (byteArray.length >= lVar2.f1496i) {
                            byteArrayOutputStream.reset();
                            p070f1.a aVar2 = lVar2.f1491d;
                            if (aVar2 != null) {
                                aVar2.onVoiceRecord(byteArray);
                            }
                        }
                    }
                    int size = byteArrayOutputStream.size();
                    if (lVar2.f1491d != null && size > 0) {
                        lVar2.f1491d.onVoiceRecord(byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.reset();
                    }
                    lVar2.f1489a.stop();
                    lVar2.f1494g.close();
                    Thread.sleep(1000L);
                    p070f1.a aVar3 = lVar2.f1491d;
                    if (aVar3 != null) {
                        aVar3.c();
                        p169n2.a.a("on record stop...");
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            case 3:
                ((G7.b) this.f230b).m();
                break;
            case 4:
                ((G7.h) this.f230b).J();
                break;
            case 5:
                ((G7.i) this.f230b).a(false);
                break;
            case 6:
                ((G7.q) this.f230b).a(false);
                break;
            case 7:
                ((G7.x) this.f230b).m();
                break;
            case 8:
                ((GifConverter.ResultCallback) this.f230b).onError(302, GifError.getErrDesc(302));
                break;
            case 9:
                RNGestureHandlerModule.install$lambda$1((RNGestureHandlerModule) this.f230b);
                break;
            case 10:
                H7.j jVar = ((H7.k) this.f230b).c;
                if (jVar != null && jVar.f2173f == 2) {
                    jVar.a(false);
                    jVar.k();
                    break;
                }
                break;
            case 11:
                ((M3.b) this.f230b).f3349e.c();
                break;
            case 12:
                Me.a aVar4 = (Me.a) this.f230b;
                ((AudioRecord) aVar4.c).startRecording();
                int i10 = aVar4.f3484a;
                byte[] bArr2 = new byte[i10];
                int i11 = 0;
                while (i11 >= 0) {
                    i11 = ((AudioRecord) aVar4.c).read(bArr2, 0, aVar4.f3484a);
                    p167n.B.i(i11, "startRecording--", "AudioCloneRecorderMan");
                    if (i11 >= 0 && (aVar = (org.bouncycastle.jcajce.util.a) aVar4.f3487e) != null) {
                        Ee.m mVar = (Ee.m) aVar.f36565b;
                        if (mVar.f1503g && mVar.f1507m) {
                            F0.a.c(i10, "data--ws--", "VoiceCloneWs");
                            mVar.f1502f.send(ByteString.of(bArr2));
                            mVar.f1505i = p078fc.b.j(mVar.f1505i, bArr2);
                        }
                    }
                }
                break;
            case 13:
                ((Me.c) this.f230b).c();
                break;
            case 14:
                N7.m mVar2 = (N7.m) this.f230b;
                N7.h hVar = mVar2.f3779A;
                if (!mVar2.j && hVar != null) {
                    mVar2.j = true;
                    ReactChoreographer.INSTANCE.getInstance().postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, hVar);
                    break;
                }
                break;
            case 15:
                N7.k kVar = (N7.k) this.f230b;
                if (kVar.f3773a) {
                    N7.m mVar3 = (N7.m) kVar.f3775d;
                    kVar.f3773a = false;
                    if (kVar.f3774b) {
                        kVar.f3774b = false;
                        N7.m.c(mVar3);
                    }
                    if (kVar.c) {
                        kVar.c = false;
                        N7.m.a(mVar3);
                    }
                }
                break;
            case 16:
                ((CarouselLayoutManager) this.f230b).requestLayout();
                break;
            case 17:
                P5.c cVar = ((P5.b) this.f230b).f4032a;
                cVar.f4035b = false;
                cVar.a();
                break;
            case 18:
                ((Call) this.f230b).cancel();
                break;
            case 19:
                ((p051dc.a) this.f230b).invoke();
                break;
            case 20:
                Runnable runnable = (Runnable) this.f230b;
                try {
                    Process.setThreadPriority(-1);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                break;
            case 21:
                androidx.compose.material.ripple.k.setRippleState$lambda$2((androidx.compose.material.ripple.k) this.f230b);
                break;
            case 22:
                I1.l.b((InputStream) this.f230b);
                break;
            case 23:
                I1.l.b((ZipInputStream) this.f230b);
                break;
            case 24:
                ((com.airbnb.lottie.C) this.f230b).c();
                break;
            case 25:
                ((SurfaceMountingManager) this.f230b).lambda$stopSurface$0();
                break;
            case 26:
                DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0((DefaultHardwareBackBtnHandler) this.f230b);
                break;
            case 27:
                ReactChoreographer.postFrameCallbackOnChoreographer$lambda$6((ReactChoreographer) this.f230b);
                break;
            case 28:
                DevMenuModule.reload$lambda$0((DevMenuModule) this.f230b);
                break;
            default:
                DevSettingsModule.reload$lambda$0((DevSettingsModule) this.f230b);
                break;
        }
    }

    public /* synthetic */ RunnableC0163c(Object obj, int i3) {
        this.f229a = i3;
        this.f230b = obj;
    }
}
