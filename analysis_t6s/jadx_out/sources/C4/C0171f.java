package C4;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C0326g;
import androidx.appcompat.widget.C0338m;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.AbstractC0508a;
import androidx.compose.foundation.text.selection.AbstractC0526t;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.core.view.I0;
import androidx.core.view.L0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jieli.lib.gif.GifError;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.iot.R;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlinx.coroutines.flow.C2074e;
import p107i.H;

/* JADX INFO: renamed from: C4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0171f implements com.google.android.material.internal.n, androidx.compose.foundation.text2.input.internal.selection.c, p229s2.a, p167n.u, Ob.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f598d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f600b;
    public Object c;

    public /* synthetic */ C0171f(int i3, boolean z10) {
        this.f599a = i3;
    }

    public static Animation j(int i3, Context context) {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(AnimationUtils.loadAnimation(context, i3));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.e("ZytBottomDialogAnimation", "load bottom animation error: " + thM711exceptionOrNullimpl.getMessage(), thM711exceptionOrNullimpl);
        }
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = null;
        }
        return (Animation) objM708constructorimpl;
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.c
    public void a(long j) {
        androidx.compose.foundation.text2.input.internal.selection.l lVar = (androidx.compose.foundation.text2.input.internal.selection.l) this.c;
        InterfaceC0759p interfaceC0759pP = lVar.p();
        lVar.k.setValue(new F.c(interfaceC0759pP != null ? AbstractC0508a.C(interfaceC0759pP).f() : F.c.f1551d));
        boolean z10 = this.f600b;
        androidx.compose.foundation.text2.input.internal.selection.l.e(lVar, z10 ? Handle.SelectionStart : Handle.SelectionEnd, AbstractC0526t.a(lVar.o(z10)));
    }

    @Override // Ob.g
    public void accept(Object obj) {
        p210q8.b it = (p210q8.b) obj;
        kotlin.jvm.internal.h.g(it, "it");
        Ne.b bVar = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar, "SpeechAigcFeature", "dfu progress=");
        sbM.append(it.f37431b);
        sbM.append(" state=");
        sbM.append(it.f37430a);
        bVar.e(sbM.toString(), new Object[0]);
        if (this.f600b) {
            return;
        }
        SpeechAigcFeature.access$getAiCallback$p((SpeechAigcFeature) this.c);
    }

    @Override // p167n.u
    public void b(p167n.j jVar, boolean z10) {
        C0338m c0338m;
        H h10 = (H) this.c;
        if (this.f600b) {
            return;
        }
        this.f600b = true;
        ActionMenuView actionMenuView = h10.f30868a.f7967a.f7748a;
        if (actionMenuView != null && (c0338m = actionMenuView.f7597t) != null) {
            c0338m.l();
            C0326g c0326g = c0338m.f7906u;
            if (c0326g != null && c0326g.b()) {
                c0326g.f36090i.dismiss();
            }
        }
        h10.f30869b.onPanelClosed(GifError.ERR_D_DATA_TOO_BIG, jVar);
        this.f600b = false;
    }

    public void c(int i3) {
        AbstractC0166a.i(!this.f600b);
        ((SparseBooleanArray) this.c).append(i3, true);
    }

    @Override // p229s2.a
    public void d(File file) {
        com.facebook.cache.disk.c cVar = (com.facebook.cache.disk.c) this.c;
        if (!cVar.f19883a.equals(file) && !this.f600b) {
            file.delete();
        }
        if (this.f600b && file.equals(cVar.c)) {
            this.f600b = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    @Override // com.google.android.material.internal.n
    public L0 e(View view, L0 l3, com.google.android.material.internal.o oVar) {
        boolean z10;
        I0 i3 = l3.f12715a;
        p093h0.c cVarG = i3.g(519);
        p093h0.c cVarG2 = i3.g(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.c;
        int i10 = cVarG.f30716b;
        int i11 = cVarG.c;
        int i12 = cVarG.f30715a;
        bottomSheetBehavior.w = i10;
        boolean zG = com.google.android.material.internal.k.g(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z11 = bottomSheetBehavior.f21101o;
        if (z11) {
            int iA = l3.a();
            bottomSheetBehavior.f21108v = iA;
            paddingBottom = iA + oVar.f21332d;
        }
        if (bottomSheetBehavior.f21102p) {
            paddingLeft = (zG ? oVar.c : oVar.f21330a) + i12;
        }
        if (bottomSheetBehavior.f21103q) {
            paddingRight = (zG ? oVar.f21330a : oVar.c) + i11;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z12 = true;
        if (!bottomSheetBehavior.f21105s || marginLayoutParams.leftMargin == i12) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i12;
            z10 = true;
        }
        if (bottomSheetBehavior.f21106t && marginLayoutParams.rightMargin != i11) {
            marginLayoutParams.rightMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.f21107u) {
            int i13 = marginLayoutParams.topMargin;
            int i14 = cVarG.f30716b;
            if (i13 != i14) {
                marginLayoutParams.topMargin = i14;
            } else {
                z12 = z10;
            }
        } else {
            z12 = z10;
        }
        if (z12) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z13 = this.f600b;
        if (z13) {
            bottomSheetBehavior.f21099m = cVarG2.f30717d;
        }
        if (!z11 && !z13) {
            return l3;
        }
        bottomSheetBehavior.U();
        return l3;
    }

    public C0172g f() {
        AbstractC0166a.i(!this.f600b);
        this.f600b = true;
        return new C0172g((SparseBooleanArray) this.c);
    }

    public boolean g() {
        return this.f600b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    public boolean h(CharSequence charSequence, int i3) {
        if (charSequence == null || i3 < 0 || charSequence.length() - i3 < 0) {
            throw new IllegalArgumentException();
        }
        n0.e eVar = (n0.e) this.c;
        if (eVar == null) {
            return g();
        }
        eVar.getClass();
        char c = 0;
        c = 2;
        for (int i10 = 0; i10 < i3 && c == 2; i10++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i10));
            C0171f c0171f = n0.f.f36103a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return g();
        }
        return false;
    }

    @Override // p229s2.a
    public void i(File file) {
        com.facebook.cache.disk.c cVar;
        C1.i iVarH;
        if (this.f600b && (iVarH = com.facebook.cache.disk.c.h((cVar = (com.facebook.cache.disk.c) this.c), file)) != null) {
            String str = iVarH.f553b;
            if (str != DiskFileUpload.postfix) {
                p242t2.g.e(str == ".cnt");
                return;
            }
            long jLastModified = file.lastModified();
            cVar.f19886e.getClass();
            if (jLastModified > System.currentTimeMillis() - com.facebook.cache.disk.c.f19881f) {
                return;
            }
        }
        file.delete();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public boolean k(g6.h hVar) {
        ParcelUuid parcelUuid;
        int i3;
        p126j6.a[] aVarArr = (p126j6.a[]) this.c;
        if (aVarArr.length == 0) {
            return true;
        }
        for (p126j6.a aVar : aVarArr) {
            byte[] bArr = aVar.f33452h;
            byte[] bArr2 = aVar.k;
            ParcelUuid parcelUuid2 = aVar.c;
            String str = aVar.f33446a;
            BluetoothDevice bluetoothDevice = hVar.f30598a;
            String address = bluetoothDevice.getAddress();
            String str2 = aVar.f33447b;
            if (str2 == null || str2.equals(address)) {
                p126j6.b bVar = hVar.f30600d;
                if (str == null || str.equals(bluetoothDevice.getName()) || (bVar != null && str.equals(bVar.getDeviceName()))) {
                    if (bVar != null) {
                        if (parcelUuid2 != null) {
                            ParcelUuid parcelUuid3 = aVar.f33448d;
                            List listD = bVar.d();
                            if (listD != null) {
                                Iterator it = listD.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (p126j6.a.f(parcelUuid2.getUuid(), parcelUuid3 == null ? null : parcelUuid3.getUuid(), ((ParcelUuid) it.next()).getUuid())) {
                                        }
                                    }
                                }
                            }
                        }
                        ParcelUuid parcelUuid4 = aVar.f33449e;
                        if (parcelUuid4 == null) {
                            parcelUuid = aVar.f33451g;
                            return parcelUuid != null ? true : true;
                        }
                        ParcelUuid parcelUuid5 = aVar.f33450f;
                        List listE = bVar.e();
                        if (listE == null) {
                            continue;
                        } else {
                            Iterator it2 = listE.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (p126j6.a.f(parcelUuid4.getUuid(), parcelUuid5 == null ? null : parcelUuid5.getUuid(), ((ParcelUuid) it2.next()).getUuid())) {
                                        parcelUuid = aVar.f33451g;
                                        if ((parcelUuid != null || p126j6.a.c(bArr, aVar.f33453i, bVar.f(parcelUuid))) && ((i3 = aVar.j) < 0 || p126j6.a.c(bArr2, aVar.f33454l, bVar.a(i3)))) {
                                            return true;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else if (parcelUuid2 == null && bArr2 == null && bArr == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void l() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(new p158m5.b());
        mediaPlayer.setOnErrorListener(new p158m5.c());
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = ((Context) this.c).getResources().openRawResourceFd(R.raw.zxing_beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
            } catch (Throwable th) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th;
            }
        } catch (IOException e10) {
            Log.w("f", e10);
            mediaPlayer.release();
        }
    }

    @Override // p229s2.a
    public void m(File file) {
        if (this.f600b || !file.equals(((com.facebook.cache.disk.c) this.c).c)) {
            return;
        }
        this.f600b = true;
    }

    public synchronized void n(com.bumptech.glide.load.engine.A a2, boolean z10) {
        try {
            if (this.f600b || z10) {
                ((Handler) this.c).obtainMessage(1, a2).sendToTarget();
            } else {
                this.f600b = true;
                a2.recycle();
                this.f600b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p167n.u
    public boolean p(p167n.j jVar) {
        ((H) this.c).f30869b.onMenuOpened(GifError.ERR_D_DATA_TOO_BIG, jVar);
        return true;
    }

    public String toString() {
        switch (this.f599a) {
            case 9:
                return "emulatedFilters=" + Arrays.toString((p126j6.a[]) this.c);
            case 13:
                return this.f600b ? "FALL_THROUGH" : String.valueOf(this.c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0171f(Object obj, int i3) {
        this.f599a = i3;
        this.c = obj;
    }

    public /* synthetic */ C0171f(Object obj, boolean z10, int i3) {
        this.f599a = i3;
        this.c = obj;
        this.f600b = z10;
    }

    public /* synthetic */ C0171f(boolean z10, Object obj, int i3) {
        this.f599a = i3;
        this.f600b = z10;
        this.c = obj;
    }

    public C0171f(ArrayList arrayList) {
        com.ugreen.aiaudio.contract.G f10;
        this.f599a = 7;
        this.c = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.ugreen.aiaudio.core.b factory = (com.ugreen.aiaudio.core.b) it.next();
            synchronized (this) {
                kotlin.jvm.internal.h.g(factory, "factory");
                if (this.f600b) {
                    f10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("AI adapter registry is already frozen"));
                } else if (((LinkedHashMap) this.c).containsKey(new N(factory.a()))) {
                    f10 = new com.ugreen.aiaudio.contract.E(new C1464q("Duplicate AI adapter type: " + factory.a()));
                } else {
                    ((LinkedHashMap) this.c).put(new N(factory.a()), factory);
                    f10 = new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
                }
            }
            if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
                throw new IllegalStateException(D0.c.k("Duplicate AI adapter factory: ", factory.a()).toString());
            }
        }
    }

    public C0171f(C2074e c2074e) {
        this.f599a = 11;
        this.f600b = true;
    }

    public C0171f(p126j6.a[] aVarArr) {
        boolean z10;
        this.f599a = 9;
        this.c = aVarArr;
        if (aVarArr.length != 0) {
            z10 = false;
            for (p126j6.a aVar : aVarArr) {
                if (aVar.equals(p126j6.a.f33445m)) {
                }
            }
            z10 = true;
        } else {
            z10 = true;
        }
        this.f600b = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0171f(int i3) {
        this((Object) null, false, 6);
        this.f599a = i3;
        switch (i3) {
            case 4:
                this.c = new Handler(Looper.getMainLooper(), new com.bumptech.glide.load.engine.D(0));
                break;
            case 5:
            default:
                this.c = new SparseBooleanArray();
                break;
            case 6:
                break;
        }
    }

    public C0171f(CaptureActivity captureActivity) {
        this.f599a = 14;
        this.f600b = true;
        captureActivity.setVolumeControlStream(3);
        this.c = captureActivity.getApplicationContext();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0171f(n0.e eVar, boolean z10) {
        this(eVar, 15);
        this.f599a = 15;
        this.f600b = z10;
    }

    public C0171f(List descriptors, boolean z10) {
        this.f599a = 12;
        kotlin.jvm.internal.h.g(descriptors, "descriptors");
        this.c = descriptors;
        this.f600b = z10;
    }
}
