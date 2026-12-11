package b3;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.Selection;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.compose.ui.text.font.w;
import com.facebook.soloader.SoLoader;
import com.ugreen.device.device.ipc.IPCCmd;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class s implements v, Ce.a, L7.c, p083g2.a, Z3.h, Y9.a, w, kotlin.coroutines.g, bleshadow.dagger.internal.b, com.bumptech.glide.load.resource.bitmap.n, com.facebook.imagepipeline.cache.o, p289y3.b, Ob.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static s f13828b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13829a;

    public /* synthetic */ s(int i3) {
        this.f13829a = i3;
    }

    public static final void g(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        kotlin.jvm.internal.h.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    public static com.ugreen.device.device.ipc.a k(IPCCmd iPCCmd, byte[] bArr) {
        return new com.ugreen.device.device.ipc.a(iPCCmd, (byte) com.ugreen.device.device.ipc.f.f28171a.getAndUpdate(new com.ugreen.device.device.ipc.d()), bArr);
    }

    public static synchronized s o() {
        try {
            if (f13828b == null) {
                f13828b = new s(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13828b;
    }

    public static boolean p(p275x0.b bVar, Editable editable, int i3, int i10, boolean z10) {
        int iMin;
        if (editable != null && i3 >= 0 && i10 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z10) {
                    int iMax = Math.max(i3, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z11 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z11) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z11) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z11 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i10, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z12 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z12) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z12) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z12 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i3, 0);
                    iMin = Math.min(selectionEnd + i10, editable.length());
                }
                p268w0.u[] uVarArr = (p268w0.u[]) editable.getSpans(selectionStart, iMin, p268w0.u.class);
                if (uVarArr != null && uVarArr.length > 0) {
                    for (p268w0.u uVar : uVarArr) {
                        int spanStart = editable.getSpanStart(uVar);
                        int spanEnd = editable.getSpanEnd(uVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.cache.o
    public int b(Object obj) {
        return ((Z2.b) obj).D();
    }

    @Override // Z3.h
    public long c(R3.k kVar) {
        return -1L;
    }

    @Override // p083g2.a
    public Object create() {
        switch (this.f13829a) {
            case 5:
                try {
                    return new P1.g(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256));
                } catch (NoSuchAlgorithmException e10) {
                    throw new RuntimeException(e10);
                }
            default:
                return new ArrayList();
        }
    }

    @Override // Z3.h
    public R3.s e() {
        return new R3.n(-9223372036854775807L);
    }

    @Override // p123j1.a
    public Object get() {
        return new p032c6.b();
    }

    @Override // L7.c
    public String getEventName() {
        return "topDidAppear";
    }

    public float h(float f10, float f11) {
        return 1.0f;
    }

    @Override // Y9.a
    public void j(Context context, String eventName, LinkedHashMap linkedHashMap) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(eventName, "eventName");
    }

    public com.facebook.cache.disk.h l(com.facebook.cache.disk.e eVar) {
        int i3 = eVar.f19888a;
        com.facebook.cache.disk.d dVar = eVar.c;
        String str = eVar.f19889b;
        p192p2.c cVar = eVar.f19894h;
        com.facebook.cache.disk.i iVar = new com.facebook.cache.disk.i(i3, dVar, str, cVar);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        return new com.facebook.cache.disk.h(iVar, eVar.f19893g, new com.facebook.cache.disk.g(eVar.f19892f, eVar.f19891e, eVar.f19890d), eVar.f19895i, cVar, executorServiceNewSingleThreadExecutor);
    }

    @Override // p289y3.b
    public boolean loadLibrary(String str) {
        return SoLoader.n(0, str);
    }

    @Override // L7.c
    public String m() {
        return "onDidAppear";
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((List) obj).size() > 0;
    }

    public String toString() {
        switch (this.f13829a) {
            case 26:
                StringBuilder sb2 = new StringBuilder("RtkConfigure {");
                Boolean bool = Boolean.TRUE;
                sb2.append(String.format("\n\tdebugEnabled=%b, printLog=%b, logTag=%s, globalLogLevel=0x%02X, rxData=%b", bool, bool, "OTA", 1, Boolean.FALSE));
                sb2.append("\n}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public s(p095h3.c cVar) {
        this.f13829a = 24;
        if (cVar != null) {
            new p118ib.a((p118ib.c) cVar.f30783b, (io.mimi.sdk.processing.d) cVar.c, null, null, "ambient");
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.n
    public void n() {
    }

    @Override // Y9.a
    public void d(String str) {
    }

    @Override // Z3.h
    public void f(long j) {
    }

    @Override // com.bumptech.glide.load.resource.bitmap.n
    public void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.a aVar) {
    }

    @Override // Y9.a
    public void i(Context context, Y9.d dVar) {
    }

    @Override // Y9.a
    public void r(Context context, Y9.d dVar) {
    }
}
