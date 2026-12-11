package io.mimi.sdk.testflow.steps.setup.headphones;

import Db.M;
import Db.l0;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.ux.flow.ButtonFooterSection;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import java.util.ArrayList;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Hb.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f32400t = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TestFlowActivity f32401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ib.c f32402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ib.c f32403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.mimi.sdk.testflow.util.f f32404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x0 f32405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC1944d f32406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SetUpHeadphonesCheckContentSection f32407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ButtonFooterSection f32408s;

    public d(TestFlowActivity testFlowActivity, Ib.c cVar, Ib.c cVar2) {
        String string = testFlowActivity.getString(R.string.mimi_flow_setup_headphonecheck_description);
        String string2 = testFlowActivity.getString(R.string.mimi_flow_setup_title);
        h.f(string2, "context.getString(R.string.mimi_flow_setup_title)");
        q qVar = new q(string2, 4);
        String string3 = testFlowActivity.getString(R.string.mimi_flow_setup_headphonecheck_header);
        h.f(string3, "context.getString(R.stri…up_headphonecheck_header)");
        String string4 = testFlowActivity.getString(R.string.mimi_generic_action_next);
        h.f(string4, "context.getString(R.stri…mimi_generic_action_next)");
        n nVar = new n(qVar, string3, string4, 24);
        h.f(string, "getString(R.string.mimi_…adphonecheck_description)");
        super(new Hb.b(nVar, string));
        this.f32401l = testFlowActivity;
        this.f32402m = cVar;
        this.f32403n = cVar2;
        this.f32404o = new io.mimi.sdk.testflow.util.f(testFlowActivity);
        this.f32406q = k.f33897a.b(SetUpHeadphonesCheckContentSection.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object p(d dVar, ContinuationImpl continuationImpl) {
        SetUpHeadphonesCheckStep$waitForAudioStream$1 setUpHeadphonesCheckStep$waitForAudioStream$1;
        AudioManager audioManager;
        dVar.getClass();
        if (continuationImpl instanceof SetUpHeadphonesCheckStep$waitForAudioStream$1) {
            setUpHeadphonesCheckStep$waitForAudioStream$1 = (SetUpHeadphonesCheckStep$waitForAudioStream$1) continuationImpl;
            int i3 = setUpHeadphonesCheckStep$waitForAudioStream$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                setUpHeadphonesCheckStep$waitForAudioStream$1.label = i3 - Integer.MIN_VALUE;
            } else {
                setUpHeadphonesCheckStep$waitForAudioStream$1 = new SetUpHeadphonesCheckStep$waitForAudioStream$1(dVar, continuationImpl);
            }
        } else {
            setUpHeadphonesCheckStep$waitForAudioStream$1 = new SetUpHeadphonesCheckStep$waitForAudioStream$1(dVar, continuationImpl);
        }
        Object obj = setUpHeadphonesCheckStep$waitForAudioStream$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = setUpHeadphonesCheckStep$waitForAudioStream$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Object systemService = dVar.c().getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            audioManager = (AudioManager) systemService;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AudioManager audioManager2 = (AudioManager) setUpHeadphonesCheckStep$waitForAudioStream$1.L$1;
            d dVar2 = (d) setUpHeadphonesCheckStep$waitForAudioStream$1.L$0;
            kotlin.f.b(obj);
            audioManager = audioManager2;
            dVar = dVar2;
        }
        do {
            Object systemService2 = dVar.f32401l.getSystemService("bluetooth");
            h.e(systemService2, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
            BluetoothManager bluetoothManager = (BluetoothManager) systemService2;
            if (!audioManager.isSpeakerphoneOn()) {
                if (!R5.a.E(audioManager)) {
                    AudioDeviceInfo[] devices = audioManager.getDevices(2);
                    h.f(devices, "getDevices(AudioManager.GET_DEVICES_OUTPUTS)");
                    ArrayList arrayList = new ArrayList(devices.length);
                    for (AudioDeviceInfo audioDeviceInfo : devices) {
                        arrayList.add(Integer.valueOf(audioDeviceInfo.getType()));
                    }
                    if (!arrayList.contains(8) && !arrayList.contains(7)) {
                        BluetoothAdapter adapter = bluetoothManager.getAdapter();
                        h.f(adapter, "bluetoothManager.adapter");
                        if (R5.a.C(adapter)) {
                        }
                    }
                }
                return m.f33901a;
            }
            setUpHeadphonesCheckStep$waitForAudioStream$1.L$0 = dVar;
            setUpHeadphonesCheckStep$waitForAudioStream$1.L$1 = audioManager;
            setUpHeadphonesCheckStep$waitForAudioStream$1.label = 1;
        } while (D.m(250L, setUpHeadphonesCheckStep$waitForAudioStream$1) != coroutineSingletons);
        return coroutineSingletons;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32406q;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        super.h(activity, aVar, aVar2, aVar3);
        h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesCheckContentSection");
        SetUpHeadphonesCheckContentSection setUpHeadphonesCheckContentSection = (SetUpHeadphonesCheckContentSection) aVar2;
        this.f32407r = setUpHeadphonesCheckContentSection;
        View viewB = setUpHeadphonesCheckContentSection.b();
        int i3 = R.id.setUpEnvironmentImage;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.setUpEnvironmentImage, viewB);
        if (imageView != null) {
            i3 = R.id.setUpEnvironmentStatusText;
            TextView textView = (TextView) p095h3.d.t(R.id.setUpEnvironmentStatusText, viewB);
            if (textView != null) {
                setUpHeadphonesCheckContentSection.c = new Eb.b((ViewGroup) viewB, (View) imageView, textView, 1);
                h.e(aVar3, "null cannot be cast to non-null type io.mimi.sdk.ux.flow.ButtonFooterSection");
                ButtonFooterSection buttonFooterSection = (ButtonFooterSection) aVar3;
                this.f32408s = buttonFooterSection;
                buttonFooterSection.f(io.mimi.sdk.ux.flow.view.b.f32603e);
                buttonFooterSection.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.headphones.SetUpHeadphonesCheckStep$setupViews$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m676invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m676invoke() {
                        d dVar = this.this$0;
                        int i10 = d.f32400t;
                        dVar.d().j(i.f32578a);
                        dVar.f32403n.a();
                    }
                });
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(i3)));
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void m() {
        this.f32404o.f();
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        this.f32404o.e(new c(this));
        Ib.c cVar = this.f32402m;
        cVar.getClass();
        M m2 = new M(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) cVar.c;
        dVar.getClass();
        dVar.a(m2, m2.c);
    }
}
