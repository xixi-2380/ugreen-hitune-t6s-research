package io.mimi.sdk.profile.personalized;

import B4.C0164d;
import B4.RunnableC0163c;
import B4.p;
import C4.AbstractC0166a;
import C4.B;
import C4.C;
import C4.G;
import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.google.android.exoplayer2.A;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.AbstractC1153w;
import com.google.android.exoplayer2.C1134c;
import com.google.android.exoplayer2.C1145n;
import com.google.android.exoplayer2.C1146o;
import com.google.android.exoplayer2.C1147p;
import com.google.android.exoplayer2.C1152v;
import com.google.android.exoplayer2.C1156z;
import com.google.android.exoplayer2.E;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.L;
import com.google.android.exoplayer2.N;
import com.google.android.exoplayer2.X;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;
import com.google.android.exoplayer2.r;
import com.google.common.collect.ImmutableList;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import p146l4.AbstractC2137a;
import p146l4.D;
import p146l4.I;
import p146l4.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\t\u0010\n*\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lio/mimi/sdk/profile/personalized/MimiPlayerView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "", "Lkotlin/m;", "onPlaySelected", "setOnPlaySelected", "(Lkotlin/jvm/functions/Function1;)V", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/profile/personalized/MimiPlayerView;)Ljava/lang/Object;", "log", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MimiPlayerView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31840f = {k.f33897a.h(new PropertyReference1Impl(MimiPlayerView.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Eb.a f31841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i f31842b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f31844e;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.personalized.MimiPlayerView$setOnPlaySelected$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/m;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    final class AnonymousClass1 extends Lambda implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        public final void invoke(boolean z10) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return m.f33901a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiPlayerView(Context context, AttributeSet attributeSet) {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar;
        super(context, attributeSet, 0, 0);
        kotlin.jvm.internal.h.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.mimi_view_player, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = R.id.mimiPlayPauseBtn;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.mimiPlayPauseBtn, viewInflate);
        if (imageView != null) {
            i3 = R.id.mimiPlayerDescription;
            TextView textView = (TextView) p095h3.d.t(R.id.mimiPlayerDescription, viewInflate);
            if (textView != null) {
                i3 = R.id.mimi_player_group;
                if (((Group) p095h3.d.t(R.id.mimi_player_group, viewInflate)) != null) {
                    i3 = R.id.mimiPlayerTitle;
                    TextView textView2 = (TextView) p095h3.d.t(R.id.mimiPlayerTitle, viewInflate);
                    if (textView2 != null) {
                        this.f31841a = new Eb.a((ConstraintLayout) viewInflate, imageView, textView, textView2, 13);
                        if (isInEditMode()) {
                            iVar = null;
                        } else {
                            Context applicationContext = context.getApplicationContext();
                            kotlin.jvm.internal.h.f(applicationContext, "context.applicationContext");
                            iVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(applicationContext);
                            d0 d0Var = (d0) iVar.f34682b;
                            d0Var.L1();
                            C1146o c1146o = d0Var.f20758e;
                            C4.m mVar = c1146o.f20843h;
                            if (c1146o.f20850q != 1) {
                                c1146o.f20850q = 1;
                                C c = c1146o.f20842g.f20913g;
                                c.getClass();
                                B b10 = C.b();
                                b10.f563a = c.f565a.obtainMessage(11, 1, 0);
                                b10.b();
                                mVar.b(9, new C1041c(11));
                                c1146o.K1();
                                mVar.a();
                            }
                            d0Var.L1();
                            C1134c c1134c = d0Var.f20764m;
                            d0Var.L1();
                            int iC = c1134c.c(c1146o.f20856y.f20676e, true);
                            d0Var.K1(iC, iC != 1 ? 2 : 1, true);
                            iVar.c = new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.MimiPlayerView$mimiPlayer$1$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m597invoke();
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m597invoke() {
                                    MimiPlayerView mimiPlayerView = this.this$0;
                                    y[] yVarArr = MimiPlayerView.f31840f;
                                    mimiPlayerView.b();
                                }
                            };
                            iVar.f34683d = new Function1() { // from class: io.mimi.sdk.profile.personalized.MimiPlayerView$mimiPlayer$1$2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Exception) obj);
                                    return m.f33901a;
                                }

                                public final void invoke(Exception it) {
                                    kotlin.jvm.internal.h.g(it, "it");
                                    this.this$0.c();
                                }
                            };
                        }
                        this.f31842b = iVar;
                        this.f31843d = "example_audio.mp3";
                        this.f31844e = new Function1() { // from class: io.mimi.sdk.profile.personalized.MimiPlayerView$playerOnPlaySelected$1
                            public final void invoke(boolean z10) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Boolean) obj).booleanValue());
                                return m.f33901a;
                            }
                        };
                        p031c5.e eVar = Qa.b.f4319b;
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Qa.b getLog() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f31840f[0]);
    }

    public final void b() {
        ((ImageView) this.f31841a.c).setImageResource(this.c ? R.drawable.mimi_ic_small_media_pause : R.drawable.mimi_ic_small_media_play);
    }

    public final void c() {
        this.c = false;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = this.f31842b;
        if (iVar != null) {
            ((d0) iVar.f34682b).J1();
            p051dc.a aVar = (p051dc.a) iVar.c;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c((ImageView) this.f31841a.c, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.MimiPlayerView$setupView$1$1
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p051dc.a
            public final Object invoke() {
                long jC;
                int i3;
                Pair pairI;
                X x;
                N nA;
                MimiPlayerView mimiPlayerView = this.this$0;
                if (mimiPlayerView.c) {
                    mimiPlayerView.c();
                } else {
                    int i10 = 1;
                    mimiPlayerView.c = true;
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = mimiPlayerView.f31842b;
                    if (iVar != null) {
                        String assetFilePath = mimiPlayerView.f31843d;
                        kotlin.jvm.internal.h.g(assetFilePath, "assetFilePath");
                        Uri uri = Uri.parse("asset:///".concat(assetFilePath));
                        A3.a aVar = (A3.a) iVar.f34681a;
                        p085g5.j jVar = new p085g5.j(new R3.h(), 4);
                        p183o6.a aVar2 = new p183o6.a(1);
                        int i11 = com.google.android.exoplayer2.C.f20590f;
                        List list = Collections.EMPTY_LIST;
                        Map map = Collections.EMPTY_MAP;
                        com.google.android.exoplayer2.B b10 = uri != null ? new com.google.android.exoplayer2.B(uri, null, null) : null;
                        com.google.android.exoplayer2.C c = new com.google.android.exoplayer2.C("", new C1156z(Long.MIN_VALUE), b10, new A(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), E.f20610s);
                        b10.getClass();
                        D d10 = new D(c, aVar, jVar, Q3.h.f4202a, aVar2);
                        d0 d0Var = (d0) iVar.f34682b;
                        d0Var.L1();
                        C1146o c1146o = d0Var.f20758e;
                        c1146o.getClass();
                        List listSingletonList = Collections.singletonList(d10);
                        c1146o.G1();
                        c1146o.g1();
                        c1146o.f20851r++;
                        ArrayList arrayList = c1146o.k;
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            for (int i12 = size - 1; i12 >= 0; i12--) {
                                c1146o.k.remove(i12);
                            }
                            I i13 = c1146o.f20855v;
                            int[] iArr = i13.f35548b;
                            int[] iArr2 = new int[iArr.length - size];
                            int i14 = 0;
                            for (int i15 = 0; i15 < iArr.length; i15++) {
                                int i16 = iArr[i15];
                                if (i16 < 0 || i16 >= size) {
                                    int i17 = i15 - i14;
                                    if (i16 >= 0) {
                                        i16 -= size;
                                    }
                                    iArr2[i17] = i16;
                                } else {
                                    i14++;
                                }
                            }
                            c1146o.f20855v = new I(iArr2, new Random(i13.f35547a.nextLong()));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i18 = 0; i18 < listSingletonList.size(); i18++) {
                            L l3 = new L((AbstractC2137a) listSingletonList.get(i18), c1146o.f20845l);
                            arrayList2.add(l3);
                            arrayList.add(i18, new C1145n(l3.f20661b, l3.f20660a.f35595n));
                        }
                        I iA = c1146o.f20855v.a(arrayList2.size());
                        c1146o.f20855v = iA;
                        X x8 = new X(c1146o.k, iA);
                        if (!x8.o() && -1 >= x8.f20711d) {
                            throw new IllegalSeekPositionException(x8, -1, -9223372036854775807L);
                        }
                        int iA2 = x8.a(false);
                        N n6 = c1146o.f20856y;
                        c1146o.getClass();
                        if (x8.o()) {
                            c1146o.f20857z = iA2;
                            c1146o.f20838A = -9223372036854775807L == -9223372036854775807L ? 0L : -9223372036854775807L;
                            i10 = 1;
                            iVar = iVar;
                            x = x8;
                            pairI = null;
                        } else {
                            if (iA2 == -1 || iA2 >= x8.f20711d) {
                                int iA3 = x8.a(false);
                                h0 h0Var = (h0) c1146o.f158b;
                                x8.m(iA3, h0Var, 0L);
                                jC = AbstractC1137f.c(h0Var.f20820l);
                                i3 = iA3;
                            } else {
                                i3 = iA2;
                                jC = -9223372036854775807L;
                            }
                            pairI = x8.i((h0) c1146o.f158b, c1146o.j, i3, AbstractC1137f.b(jC));
                            x = x8;
                        }
                        AbstractC0166a.e((x.o() || pairI != null) ? i10 : 0);
                        i0 i0Var = n6.f20673a;
                        N nG = n6.g(x);
                        if (x.o()) {
                            q qVar = N.f20672t;
                            long jB = AbstractC1137f.b(c1146o.f20838A);
                            N nA2 = nG.b(qVar, jB, jB, jB, 0L, p146l4.L.f35556d, c1146o.c, ImmutableList.of()).a(qVar);
                            nA2.f20686q = nA2.f20688s;
                            nA = nA2;
                        } else {
                            Object obj = nG.f20674b.f35603a;
                            int i19 = G.f575a;
                            boolean zEquals = obj.equals(pairI.first);
                            q qVar2 = !zEquals ? new q(pairI.first) : nG.f20674b;
                            long jLongValue = ((Long) pairI.second).longValue();
                            long jB2 = AbstractC1137f.b(c1146o.b1());
                            if (!i0Var.o()) {
                                jB2 -= i0Var.g(obj, c1146o.j).f20799e;
                            }
                            if (!zEquals || jLongValue < jB2) {
                                q qVar3 = qVar2;
                                AbstractC0166a.i(!qVar3.a());
                                nA = nG.b(qVar3, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? p146l4.L.f35556d : nG.f20679h, !zEquals ? c1146o.c : nG.f20680i, !zEquals ? ImmutableList.of() : nG.j).a(qVar3);
                                nA.f20686q = jLongValue;
                            } else if (jLongValue == jB2) {
                                int iB = x.b(nG.k.f35603a);
                                if (iB != -1) {
                                    g0 g0Var = c1146o.j;
                                    x.f(iB, g0Var, false);
                                    int i20 = g0Var.c;
                                    Object obj2 = qVar2.f35603a;
                                    g0 g0Var2 = c1146o.j;
                                    x.g(obj2, g0Var2);
                                    if (i20 == g0Var2.c) {
                                        nA = nG;
                                    }
                                }
                                x.g(qVar2.f35603a, c1146o.j);
                                long jA = qVar2.a() ? c1146o.j.a(qVar2.f35604b, qVar2.c) : c1146o.j.f20798d;
                                nA = nG.b(qVar2, nG.f20688s, nG.f20688s, nG.f20675d, jA - nG.f20688s, nG.f20679h, nG.f20680i, nG.j).a(qVar2);
                                nA.f20686q = jA;
                            } else {
                                AbstractC0166a.i(!qVar2.a());
                                long jMax = Math.max(0L, nG.f20687r - (jLongValue - jB2));
                                long j = nG.f20686q;
                                if (nG.k.equals(nG.f20674b)) {
                                    j = jLongValue + jMax;
                                }
                                N nB = nG.b(qVar2, jLongValue, jLongValue, jLongValue, jMax, nG.f20679h, nG.f20680i, nG.j);
                                nB.f20686q = j;
                                nA = nB;
                            }
                        }
                        int i21 = nA.f20676e;
                        N nF = nA.f((iA2 == -1 || i21 == i10) ? i21 : (x.o() || iA2 >= x.f20711d) ? 4 : 2);
                        c1146o.f20842g.f20913g.a(17, new r(arrayList2, c1146o.f20855v, iA2, AbstractC1137f.b(-9223372036854775807L))).b();
                        c1146o.L1(nF, 0, 1, (c1146o.f20856y.f20674b.f35603a.equals(nF.f20674b.f35603a) || c1146o.f20856y.f20673a.o()) ? false : true, 4, c1146o.F1(nF));
                        d0Var.G1();
                        d0 d0Var2 = (d0) iVar.f34682b;
                        d0Var2.G1();
                        d0Var2.L1();
                        C1134c c1134c = d0Var2.f20764m;
                        d0Var2.L1();
                        int iC = c1134c.c(d0Var2.f20758e.f20856y.f20676e, true);
                        d0Var2.K1(iC, iC == 1 ? 1 : 2, true);
                    }
                }
                MimiPlayerView mimiPlayerView2 = this.this$0;
                mimiPlayerView2.f31844e.invoke(Boolean.valueOf(mimiPlayerView2.c));
                this.this$0.b();
                return Qa.b.a(this.this$0.getLog(), "PlayPause Tapped");
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        String str;
        boolean z10;
        AudioTrack audioTrack;
        super.onDetachedFromWindow();
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = this.f31842b;
        if (iVar != null) {
            d0 d0Var = (d0) iVar.f34682b;
            d0Var.J1();
            d0Var.L1();
            if (G.f575a < 21 && (audioTrack = d0Var.f20769r) != null) {
                audioTrack.release();
                d0Var.f20769r = null;
            }
            d0Var.f20763l.h();
            e0 e0Var = d0Var.f20765n;
            B6.a aVar = e0Var.f20779e;
            if (aVar != null) {
                try {
                    e0Var.f20776a.unregisterReceiver(aVar);
                } catch (RuntimeException e10) {
                    AbstractC0166a.w("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
                }
                e0Var.f20779e = null;
            }
            d0Var.f20766o.getClass();
            d0Var.f20767p.getClass();
            C1134c c1134c = d0Var.f20764m;
            c1134c.c = null;
            c1134c.a();
            C1146o c1146o = d0Var.f20758e;
            c1146o.getClass();
            String hexString = Integer.toHexString(System.identityHashCode(c1146o));
            String str2 = G.f578e;
            String str3 = AbstractC1153w.f20929a;
            synchronized (AbstractC1153w.class) {
                str = AbstractC1153w.f20929a;
            }
            StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(AbstractC1141j.b(36, hexString), str2), str));
            sb2.append("Release ");
            sb2.append(hexString);
            sb2.append(" [ExoPlayerLib/2.15.0] [");
            sb2.append(str2);
            sb2.append("] [");
            sb2.append(str);
            sb2.append("]");
            Log.i("ExoPlayerImpl", sb2.toString());
            C1152v c1152v = c1146o.f20842g;
            synchronized (c1152v) {
                if (c1152v.x || !c1152v.f20914h.isAlive()) {
                    z10 = true;
                } else {
                    c1152v.f20913g.c(7);
                    c1152v.g0(new C1147p(c1152v), c1152v.f20924t);
                    z10 = c1152v.x;
                }
            }
            if (!z10) {
                C4.m mVar = c1146o.f20843h;
                mVar.b(11, new C1041c(9));
                mVar.a();
            }
            c1146o.f20843h.c();
            c1146o.f20841f.f565a.removeCallbacksAndMessages(null);
            M3.b bVar = c1146o.f20846m;
            if (bVar != null) {
                CopyOnWriteArrayList<C0164d> copyOnWriteArrayList = (CopyOnWriteArrayList) ((p) c1146o.f20848o).f269b.f234b;
                for (C0164d c0164d : copyOnWriteArrayList) {
                    if (c0164d.f232b == bVar) {
                        c0164d.c = true;
                        copyOnWriteArrayList.remove(c0164d);
                    }
                }
            }
            N nF = c1146o.f20856y.f(1);
            c1146o.f20856y = nF;
            N nA = nF.a(nF.f20674b);
            c1146o.f20856y = nA;
            nA.f20686q = nA.f20688s;
            c1146o.f20856y.f20687r = 0L;
            M3.b bVar2 = d0Var.k;
            M3.c cVarA = bVar2.A();
            bVar2.f3348d.put(1036, cVarA);
            bVar2.F(cVarA, 1036, new E.b(3));
            C c = bVar2.f3351g;
            AbstractC0166a.j(c);
            c.f565a.post(new RunnableC0163c(bVar2, 11));
            Surface surface = d0Var.f20771t;
            if (surface != null) {
                surface.release();
                d0Var.f20771t = null;
            }
            d0Var.f20775z = Collections.EMPTY_LIST;
        }
        this.f31842b = null;
    }

    public final void setOnPlaySelected(Function1 onPlaySelected) {
        kotlin.jvm.internal.h.g(onPlaySelected, "onPlaySelected");
        this.f31844e = onPlaySelected;
    }
}
