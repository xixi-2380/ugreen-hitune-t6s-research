package R1;

import C4.G;
import N3.AbstractC0238c;
import N3.C0239d;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.provider.Settings;
import com.google.android.exoplayer2.AbstractC1135d;
import com.google.android.exoplayer2.b0;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4433b;

    public /* synthetic */ z(Context context, int i3) {
        this.f4432a = i3;
        this.f4433b = context;
    }

    @Override // R1.s
    public r C(x xVar) {
        switch (this.f4432a) {
            case 0:
                return new C0245b(this.f4433b, xVar.a(Integer.class, InputStream.class));
            default:
                return new n(this.f4433b, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    public AbstractC1135d[] a(Handler handler, b0 b0Var, b0 b0Var2, b0 b0Var3, b0 b0Var4) {
        C0239d c0239d;
        ArrayList arrayList = new ArrayList();
        Context context = this.f4433b;
        arrayList.add(new D4.i(context, handler, b0Var));
        C0239d c0239d2 = C0239d.c;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i3 = G.f575a;
        if (i3 >= 17) {
            String str = G.c;
            if (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                c0239d = C0239d.f3581d;
            } else if (i3 < 29 && G.q(context)) {
                c0239d = new C0239d(8, AbstractC0238c.a());
            } else if (intentRegisterReceiver != null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
                c0239d = C0239d.c;
            } else {
                c0239d = new C0239d(intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8), intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"));
            }
        } else if (i3 < 29) {
            if (intentRegisterReceiver != null) {
                c0239d = C0239d.c;
            } else {
                c0239d = C0239d.c;
            }
        } else if (intentRegisterReceiver != null) {
            c0239d = C0239d.c;
        } else {
            c0239d = C0239d.c;
        }
        arrayList.add(new N3.y(context, handler, b0Var2, new N3.w(c0239d, new com.ugreen.unisdk.h6magic.jl.operate.c(new N3.f[0]))));
        arrayList.add(new p182o4.k(b0Var3, handler.getLooper()));
        arrayList.add(new p044d4.g(b0Var4, handler.getLooper()));
        arrayList.add(new E4.b());
        return (AbstractC1135d[]) arrayList.toArray(new AbstractC1135d[0]);
    }
}
