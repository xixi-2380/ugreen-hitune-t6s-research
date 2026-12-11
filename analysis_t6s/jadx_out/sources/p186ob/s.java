package p186ob;

import Eb.b;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import io.mimi.sdk.profile.personalized.MimiPlayerView;
import io.mimi.sdk.profile.results.ptt.EarSwitchView;
import io.mimi.sdk.profile.results.ptt.audiogram.PTTAudiogramView;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NestedScrollView f36382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PTTAudiogramView f36383b;
    public final Button c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f36384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f36385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f36386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f36387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EarSwitchView f36388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MimiPlayerView f36389i;
    public final TextView j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f36390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f36391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f36392n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f36393o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f36394p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SwitchCompat f36395q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Group f36396r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f36397s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final EarSwitchView f36398t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f36399u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Button f36400v;

    public s(NestedScrollView nestedScrollView, PTTAudiogramView pTTAudiogramView, Button button, View view, View view2, View view3, View view4, EarSwitchView earSwitchView, MimiPlayerView mimiPlayerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, SwitchCompat switchCompat, Group group, b bVar, EarSwitchView earSwitchView2, TextView textView8, Button button2) {
        this.f36382a = nestedScrollView;
        this.f36383b = pTTAudiogramView;
        this.c = button;
        this.f36384d = view;
        this.f36385e = view2;
        this.f36386f = view3;
        this.f36387g = view4;
        this.f36388h = earSwitchView;
        this.f36389i = mimiPlayerView;
        this.j = textView;
        this.k = textView2;
        this.f36390l = textView3;
        this.f36391m = textView4;
        this.f36392n = textView5;
        this.f36393o = textView6;
        this.f36394p = textView7;
        this.f36395q = switchCompat;
        this.f36396r = group;
        this.f36397s = bVar;
        this.f36398t = earSwitchView2;
        this.f36399u = textView8;
        this.f36400v = button2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f36382a;
    }
}
