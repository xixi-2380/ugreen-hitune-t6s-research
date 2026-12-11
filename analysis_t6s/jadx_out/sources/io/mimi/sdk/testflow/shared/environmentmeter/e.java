package io.mimi.sdk.testflow.shared.environmentmeter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.O;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ugreen.iot.R;
import io.mimi.hte.AmbientLoudnessRating;
import io.mimi.sdk.testflow.shared.Interruption;
import io.mimi.sdk.testflow.shared.k;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f32144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f32145b;
    public final AmbientLoudnessRating c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.g f32146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Eb.f f32147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f32148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f32149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f32150h;

    /* JADX WARN: Type inference failed for: r7v7, types: [io.mimi.sdk.testflow.shared.environmentmeter.c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [io.mimi.sdk.testflow.shared.environmentmeter.c] */
    /* JADX WARN: Type inference failed for: r7v9, types: [io.mimi.sdk.testflow.shared.environmentmeter.c] */
    public e(M m2, C c, b meterController, AmbientLoudnessRating ambientLoudnessRating, com.ugreen.unisdk.h6magic.utlis.g listener) {
        h.g(meterController, "meterController");
        h.g(listener, "listener");
        this.f32144a = m2;
        this.f32145b = meterController;
        this.c = ambientLoudnessRating;
        this.f32146d = listener;
        View viewInflate = LayoutInflater.from(m2).inflate(R.layout.mimi_dialog_environment_meter, (ViewGroup) null, false);
        int i3 = R.id.actionButton;
        TextView textView = (TextView) p095h3.d.t(R.id.actionButton, viewInflate);
        if (textView != null) {
            i3 = R.id.environmentMeterInc;
            View viewT = p095h3.d.t(R.id.environmentMeterInc, viewInflate);
            if (viewT != null) {
                Eb.e eVarA = Eb.e.a(viewT);
                i3 = R.id.message;
                TextView textView2 = (TextView) p095h3.d.t(R.id.message, viewInflate);
                if (textView2 != null) {
                    i3 = R.id.title;
                    TextView textView3 = (TextView) p095h3.d.t(R.id.title, viewInflate);
                    if (textView3 != null) {
                        this.f32147e = new Eb.f((ConstraintLayout) viewInflate, textView, eVarA, textView2, textView3);
                        textView.setOnClickListener(new J7.b(this, 21));
                        final int i10 = 0;
                        this.f32148f = new O(this) { // from class: io.mimi.sdk.testflow.shared.environmentmeter.c

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ e f32142b;

                            {
                                this.f32142b = this;
                            }

                            @Override // androidx.p011lifecycle.O
                            public final void a(Object obj) {
                                int iA;
                                switch (i10) {
                                    case 0:
                                        float fFloatValue = ((Float) obj).floatValue();
                                        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ((Eb.e) this.f32142b.f32147e.c).f1372d;
                                        linearProgressIndicator.postOnAnimation(new E5.f(linearProgressIndicator, fFloatValue, 2));
                                        return;
                                    case 1:
                                        AmbientLoudnessRating it = (AmbientLoudnessRating) obj;
                                        h.g(it, "it");
                                        e eVar = this.f32142b;
                                        Eb.f fVar = eVar.f32147e;
                                        M m3 = eVar.f32144a;
                                        int[] iArr = d.f32143a;
                                        int i11 = iArr[it.ordinal()];
                                        if (i11 == 1) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3);
                                        } else if (i11 == 2) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3);
                                        } else {
                                            if (i11 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3);
                                        }
                                        Eb.e eVar2 = (Eb.e) fVar.c;
                                        int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, m3);
                                        Eb.e eVar3 = (Eb.e) fVar.c;
                                        TextView textView4 = (TextView) eVar3.f1373e;
                                        TextView textView5 = eVar3.f1374f;
                                        TextView textView6 = (TextView) eVar3.f1375g;
                                        int i12 = iArr[it.ordinal()];
                                        if (i12 == 1) {
                                            textView6.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3));
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(iA2);
                                        } else if (i12 == 2) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3));
                                            textView4.setTextColor(iA2);
                                        } else if (i12 == 3) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3));
                                        }
                                        ((LinearProgressIndicator) eVar2.f1372d).setIndicatorColor(iA);
                                        return;
                                    default:
                                        AmbientLoudnessRating it2 = (AmbientLoudnessRating) obj;
                                        e eVar4 = this.f32142b;
                                        Eb.f fVar2 = eVar4.f32147e;
                                        h.g(it2, "it");
                                        if (it2.getValue() <= eVar4.c.getValue()) {
                                            eVar4.a();
                                            M m10 = eVar4.f32144a;
                                            int i13 = d.f32143a[it2.ordinal()];
                                            if (i13 == 1) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_quiet));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_quiet));
                                            } else if (i13 == 2 || i13 == 3) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_loud));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_loud));
                                            }
                                            TextView textView7 = (TextView) fVar2.f1380d;
                                            textView7.setAlpha(0.5f);
                                            textView7.setEnabled(false);
                                            textView7.setClickable(false);
                                            ((k) eVar4.f32146d.f29948b).g(Interruption.LOUDNESS);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        final int i11 = 1;
                        this.f32149g = new O(this) { // from class: io.mimi.sdk.testflow.shared.environmentmeter.c

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ e f32142b;

                            {
                                this.f32142b = this;
                            }

                            @Override // androidx.p011lifecycle.O
                            public final void a(Object obj) {
                                int iA;
                                switch (i11) {
                                    case 0:
                                        float fFloatValue = ((Float) obj).floatValue();
                                        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ((Eb.e) this.f32142b.f32147e.c).f1372d;
                                        linearProgressIndicator.postOnAnimation(new E5.f(linearProgressIndicator, fFloatValue, 2));
                                        return;
                                    case 1:
                                        AmbientLoudnessRating it = (AmbientLoudnessRating) obj;
                                        h.g(it, "it");
                                        e eVar = this.f32142b;
                                        Eb.f fVar = eVar.f32147e;
                                        M m3 = eVar.f32144a;
                                        int[] iArr = d.f32143a;
                                        int i12 = iArr[it.ordinal()];
                                        if (i12 == 1) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3);
                                        } else if (i12 == 2) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3);
                                        } else {
                                            if (i12 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3);
                                        }
                                        Eb.e eVar2 = (Eb.e) fVar.c;
                                        int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, m3);
                                        Eb.e eVar3 = (Eb.e) fVar.c;
                                        TextView textView4 = (TextView) eVar3.f1373e;
                                        TextView textView5 = eVar3.f1374f;
                                        TextView textView6 = (TextView) eVar3.f1375g;
                                        int i13 = iArr[it.ordinal()];
                                        if (i13 == 1) {
                                            textView6.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3));
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(iA2);
                                        } else if (i13 == 2) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3));
                                            textView4.setTextColor(iA2);
                                        } else if (i13 == 3) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3));
                                        }
                                        ((LinearProgressIndicator) eVar2.f1372d).setIndicatorColor(iA);
                                        return;
                                    default:
                                        AmbientLoudnessRating it2 = (AmbientLoudnessRating) obj;
                                        e eVar4 = this.f32142b;
                                        Eb.f fVar2 = eVar4.f32147e;
                                        h.g(it2, "it");
                                        if (it2.getValue() <= eVar4.c.getValue()) {
                                            eVar4.a();
                                            M m10 = eVar4.f32144a;
                                            int i14 = d.f32143a[it2.ordinal()];
                                            if (i14 == 1) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_quiet));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_quiet));
                                            } else if (i14 == 2 || i14 == 3) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_loud));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_loud));
                                            }
                                            TextView textView7 = (TextView) fVar2.f1380d;
                                            textView7.setAlpha(0.5f);
                                            textView7.setEnabled(false);
                                            textView7.setClickable(false);
                                            ((k) eVar4.f32146d.f29948b).g(Interruption.LOUDNESS);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        final int i12 = 2;
                        this.f32150h = new O(this) { // from class: io.mimi.sdk.testflow.shared.environmentmeter.c

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ e f32142b;

                            {
                                this.f32142b = this;
                            }

                            @Override // androidx.p011lifecycle.O
                            public final void a(Object obj) {
                                int iA;
                                switch (i12) {
                                    case 0:
                                        float fFloatValue = ((Float) obj).floatValue();
                                        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ((Eb.e) this.f32142b.f32147e.c).f1372d;
                                        linearProgressIndicator.postOnAnimation(new E5.f(linearProgressIndicator, fFloatValue, 2));
                                        return;
                                    case 1:
                                        AmbientLoudnessRating it = (AmbientLoudnessRating) obj;
                                        h.g(it, "it");
                                        e eVar = this.f32142b;
                                        Eb.f fVar = eVar.f32147e;
                                        M m3 = eVar.f32144a;
                                        int[] iArr = d.f32143a;
                                        int i13 = iArr[it.ordinal()];
                                        if (i13 == 1) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3);
                                        } else if (i13 == 2) {
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3);
                                        } else {
                                            if (i13 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            iA = io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3);
                                        }
                                        Eb.e eVar2 = (Eb.e) fVar.c;
                                        int iA2 = io.mimi.sdk.ux.util.f.a(R.attr.mimiTertiaryTintColorNormal, m3);
                                        Eb.e eVar3 = (Eb.e) fVar.c;
                                        TextView textView4 = (TextView) eVar3.f1373e;
                                        TextView textView5 = eVar3.f1374f;
                                        TextView textView6 = (TextView) eVar3.f1375g;
                                        int i14 = iArr[it.ordinal()];
                                        if (i14 == 1) {
                                            textView6.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiSuccessColor, m3));
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(iA2);
                                        } else if (i14 == 2) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiWarningColor, m3));
                                            textView4.setTextColor(iA2);
                                        } else if (i14 == 3) {
                                            textView6.setTextColor(iA2);
                                            textView5.setTextColor(iA2);
                                            textView4.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiErrorColor, m3));
                                        }
                                        ((LinearProgressIndicator) eVar2.f1372d).setIndicatorColor(iA);
                                        return;
                                    default:
                                        AmbientLoudnessRating it2 = (AmbientLoudnessRating) obj;
                                        e eVar4 = this.f32142b;
                                        Eb.f fVar2 = eVar4.f32147e;
                                        h.g(it2, "it");
                                        if (it2.getValue() <= eVar4.c.getValue()) {
                                            eVar4.a();
                                            M m10 = eVar4.f32144a;
                                            int i15 = d.f32143a[it2.ordinal()];
                                            if (i15 == 1) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_quiet));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_quiet));
                                            } else if (i15 == 2 || i15 == 3) {
                                                ((TextView) fVar2.f1382f).setText(m10.getString(R.string.mimi_interruption_ambient_noise_title_loud));
                                                ((TextView) fVar2.f1381e).setText(m10.getString(R.string.mimi_interruption_ambient_noise_message_loud));
                                            }
                                            TextView textView7 = (TextView) fVar2.f1380d;
                                            textView7.setAlpha(0.5f);
                                            textView7.setEnabled(false);
                                            textView7.setClickable(false);
                                            ((k) eVar4.f32146d.f29948b).g(Interruption.LOUDNESS);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public final void a() {
        b bVar = this.f32145b;
        bVar.f32137d.g(this.f32148f);
        bVar.f32138e.g(this.f32149g);
        bVar.f32139f.g(this.f32150h);
    }
}
