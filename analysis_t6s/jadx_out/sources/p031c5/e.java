package p031c5;

import A3.d;
import Ce.a;
import L7.c;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.font.x;
import bleshadow.dagger.internal.b;
import com.bumptech.glide.load.resource.bitmap.C;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.z;
import com.polidea.rxandroidble3.internal.serialization.RxBleThreadFactory;
import com.quick.qt.analytics.QtTrackAgent;
import com.quick.qt.commonsdk.QtConfigure;
import com.ugreen.download.g;
import io.reactivex.rxjava3.internal.schedulers.u;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p107i.InterfaceC1749b;
import p146l4.H;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class e implements d, a, c, b, Y9.a, x, C0.b, coil.network.e, C, g, Ob.g, p083g2.c, InterfaceC1749b, H {
    public static final Qa.a t(String str, int i3, Object obj, Throwable th) {
        String string;
        e eVar = Qa.b.f4319b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj);
        if (th != null) {
            try {
                string = Log.getStackTraceString(th);
            } catch (Exception unused) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            }
            if (string == null) {
                string = "No stacktrace available";
            }
            sb2.append('\n');
            sb2.append(th);
            sb2.append('\n');
            sb2.append(string);
        }
        String string2 = sb2.toString();
        h.f(string2, "StringBuilder().apply {\n…             }.toString()");
        e eVar2 = Qa.b.f4319b;
        return new Qa.a(i3, str, string2);
    }

    public static Typeface w(String str, s sVar, int i3) {
        if (i3 == 0 && h.b(sVar, s.c) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iZ = p289y3.a.z(sVar, i3);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iZ) : Typeface.create(str, iZ);
    }

    public static Path x(float f10, float f11, float f12, float f13) {
        Path path = new Path();
        path.moveTo(f10, f11);
        path.lineTo(f12, f13);
        return path;
    }

    public static Qa.b y(Object thisRef, y property) {
        h.g(thisRef, "thisRef");
        h.g(property, "property");
        return new Qa.b(ve.a.C(k.f33897a.b(thisRef.getClass())).getSimpleName().concat("::class"));
    }

    @Override // p146l4.H
    public int a(com.bumptech.glide.load.resource.bitmap.y yVar, O3.c cVar, int i3) {
        cVar.f3874b = 4;
        return -4;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        p019b6.g.b((Throwable) obj, "Failed to monitor adapter state.", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    @Override // androidx.compose.ui.text.font.x
    public Typeface b(t tVar, s sVar, int i3) {
        String str;
        tVar.getClass();
        int i10 = sVar.f12268a / 100;
        if (i10 >= 0 && i10 < 2) {
            str = "sans-serif-thin";
        } else if (2 <= i10 && i10 < 4) {
            str = "sans-serif-light";
        } else if (i10 == 4) {
            str = "sans-serif";
        } else if (i10 == 5) {
            str = "sans-serif-medium";
        } else if ((6 > i10 || i10 >= 8) && 8 <= i10 && i10 < 11) {
            str = "sans-serif-black";
        } else {
            str = "sans-serif";
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface typefaceW = w(str, sVar, i3);
            if (!h.b(typefaceW, Typeface.create(Typeface.DEFAULT, p289y3.a.z(sVar, i3))) && !h.b(typefaceW, w(null, sVar, i3))) {
                typeface = typefaceW;
            }
        }
        return typeface == null ? w("sans-serif", sVar, i3) : typeface;
    }

    @Override // com.ugreen.download.g
    public void c(String zipFilePath) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // Y9.a
    public void d(String str) {
        QtTrackAgent.onProfileSignIn(str);
    }

    @Override // com.ugreen.download.g
    public void e(String zipFilePath, Throwable th) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // p083g2.c
    public void g(Object obj) {
        ((List) obj).clear();
    }

    @Override // p123j1.a
    public Object get() {
        return new u(new RxBleThreadFactory());
    }

    @Override // L7.c
    public String getEventName() {
        return "topDidDisappear";
    }

    @Override // com.ugreen.download.g
    public void h(String zipFilePath, String str) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // Y9.a
    public void i(Context context, Y9.d dVar) {
        String str = dVar.f6371b;
        if (str != null) {
            QtConfigure.setCustomDomain(str, null);
        }
        String str2 = dVar.f6370a;
        if (str2 == null) {
            str2 = "1hvnpctze854wyiivjqpgsky";
        }
        String str3 = dVar.f6372d;
        if (str3 == null) {
            str3 = "";
        }
        QtConfigure.preInit(context, str2, str3);
    }

    @Override // p146l4.H
    public boolean isReady() {
        return true;
    }

    @Override // Y9.a
    public void j(Context context, String eventName, LinkedHashMap linkedHashMap) {
        h.g(context, "context");
        h.g(eventName, "eventName");
        QtTrackAgent.onEventObject(context, eventName, linkedHashMap, "");
    }

    @Override // androidx.compose.ui.text.font.x
    public Typeface k(s sVar, int i3) {
        return w(null, sVar, i3);
    }

    @Override // coil.network.e
    public boolean l() {
        return true;
    }

    @Override // L7.c
    public String m() {
        return "onDidDisappear";
    }

    @Override // p146l4.H
    public int n(long j) {
        return 0;
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, com.facebook.soloader.u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/data missing libraries.");
        boolean z10 = false;
        for (com.facebook.soloader.u uVar : uVarArr) {
            if ((uVar instanceof z) && !(uVar instanceof com.facebook.soloader.b)) {
                z zVar = (z) uVar;
                try {
                    for (com.facebook.soloader.x xVar : zVar.f()) {
                        File file = new File(zVar.f20423a, xVar.f20443a);
                        if (!file.exists()) {
                            file = null;
                        }
                        if (file == null) {
                            Log.e("SoLoader", "Missing " + xVar.f20443a + " from " + zVar.b() + ", will force prepare.");
                            zVar.d(2);
                            z10 = true;
                            break;
                        }
                    }
                } catch (Exception e10) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/data failure ", e10);
                    return false;
                }
            }
        }
        if (z10) {
            Log.e("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        Log.e("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void p(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void q(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // Y9.a
    public void r(Context context, Y9.d dVar) {
        QtConfigure.init(context, "1hvnpctze854wyiivjqpgsky", dVar.c, 1, "");
    }

    @Override // com.ugreen.download.g
    public void s(String zipFilePath, String destDir) {
        h.g(zipFilePath, "zipFilePath");
        h.g(destDir, "destDir");
    }

    public T0.b u(com.google.common.reflect.x xVar) {
        return new androidx.sqlite.db.framework.g((Context) xVar.f22065b, (String) xVar.c, (Y6.a) xVar.f22066d);
    }

    @Override // com.ugreen.download.g
    public void v(String zipFilePath) {
        h.g(zipFilePath, "zipFilePath");
    }

    public void z(kotlin.reflect.jvm.internal.impl.load.java.z zVar, float f10) {
        p226s.a aVar = (p226s.a) ((Drawable) zVar.f34331b);
        CardView cardView = (CardView) zVar.c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f10 != aVar.f37565e || aVar.f37566f != useCompatPadding || aVar.f37567g != preventCornerOverlap) {
            aVar.f37565e = f10;
            aVar.f37566f = useCompatPadding;
            aVar.f37567g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            zVar.m0(0, 0, 0, 0);
            return;
        }
        p226s.a aVar2 = (p226s.a) ((Drawable) zVar.f34331b);
        float f11 = aVar2.f37565e;
        float f12 = aVar2.f37562a;
        int iCeil = (int) Math.ceil(p226s.b.a(f11, f12, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(p226s.b.b(f11, f12, cardView.getPreventCornerOverlap()));
        zVar.m0(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // p146l4.H
    public void f() {
    }

    @Override // coil.network.e
    public void shutdown() {
    }
}
