package p085g5;

import J1.d;
import Nb.o;
import Nb.r;
import Nb.s;
import android.bluetooth.BluetoothDevice;
import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.result.c;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0867d;
import androidx.core.view.C0871f;
import androidx.core.view.InterfaceC0869e;
import com.airbnb.lottie.G;
import com.jieli.jl_rcsp.impl.RcspAuth;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.fragment.TestFlowInitializationFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.y;
import okhttp3.AsyncDns;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.internal._UtilJvmKt;
import p082g1.a;
import p182o4.i;
import p193p4.h;
import p204q0.f;
import p235s8.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements f, c, d, Dns, EventListener.Factory, RcspAuth.IRcspAuthOp, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30506b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f30505a = i3;
        this.f30506b = obj;
    }

    public boolean a(a aVar, int i3, Bundle bundle) {
        InterfaceC0869e c0867d;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.f30506b;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 25 && (i3 & 1) != 0) {
            try {
                ((p190p0.f) aVar.f30455b).c();
                Parcelable parcelable = (Parcelable) ((p190p0.f) aVar.f30455b).a();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
                return false;
            }
        }
        p190p0.f fVar = (p190p0.f) aVar.f30455b;
        ClipData clipData = new ClipData(fVar.getDescription(), new ClipData.Item(fVar.b()));
        if (i10 >= 31) {
            c0867d = new C0867d(clipData, 2);
        } else {
            C0871f c0871f = new C0871f();
            c0871f.f12741b = clipData;
            c0871f.c = 2;
            c0867d = c0871f;
        }
        c0867d.a(fVar.d());
        c0867d.setExtras(bundle);
        return AbstractC0872f0.k(appCompatEditText, c0867d.build()) == null;
    }

    public void b(i iVar) {
        switch (this.f30505a) {
            case 5:
                p182o4.c cVar = (p182o4.c) this.f30506b;
                synchronized (cVar.f36264b) {
                    iVar.f3874b = 0;
                    iVar.f36275d = null;
                    i[] iVarArr = cVar.f36267f;
                    int i3 = cVar.f36269h;
                    cVar.f36269h = i3 + 1;
                    iVarArr[i3] = iVar;
                    if (!cVar.c.isEmpty() && cVar.f36269h > 0) {
                        cVar.f36264b.notify();
                    }
                    break;
                }
                return;
            default:
                p193p4.i iVar2 = (p193p4.i) this.f30506b;
                h hVar = (h) iVar;
                hVar.f3874b = 0;
                hVar.f36275d = null;
                iVar2.f37044b.add(hVar);
                return;
        }
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return _UtilJvmKt.asFactory$lambda$9((EventListener) this.f30506b, call);
    }

    @Override // J1.d
    public G getValue() {
        TestFlowInitializationFragment testFlowInitializationFragment = (TestFlowInitializationFragment) this.f30506b;
        y[] yVarArr = TestFlowInitializationFragment.f32078h;
        Context contextRequireContext = testFlowInitializationFragment.requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext()");
        return new G(io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, contextRequireContext));
    }

    @Override // Nb.s
    public r l(o oVar) {
        return oVar.k(new p235s8.j((k) this.f30506b, 1));
    }

    @Override // okhttp3.Dns
    public List lookup(String str) {
        return AsyncDns.Companion.toDns$lambda$2((AsyncDns[]) this.f30506b, str);
    }

    @Override // androidx.activity.result.c
    public void onActivityResult(Object obj) {
        Function1 onResult = (Function1) this.f30506b;
        kotlin.jvm.internal.h.g(onResult, "$onResult");
        onResult.invoke((String) obj);
    }

    @Override // com.jieli.jl_rcsp.impl.RcspAuth.IRcspAuthOp
    public boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return ((p199pa.d) this.f30506b).f37156b.sendDataToDevice(bluetoothDevice, bArr);
    }
}
