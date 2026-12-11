package io.mimi.sdk.testflow.shared;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f32126a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DialogInterfaceC1755h f32130f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p015b1.a f32132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Lambda f32133i;
    public Lambda j;
    public Lambda k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function1 f32134l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f32127b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$layoutInflater$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final LayoutInflater invoke() {
            return LayoutInflater.from(this.this$0.f32126a);
        }
    });
    public final Lazy c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$bottomDialog$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final io.mimi.sdk.ux.widget.c invoke() {
            io.mimi.sdk.ux.widget.c cVar = new io.mimi.sdk.ux.widget.c(this.this$0.f32126a, R.style.MimiBottomSheetDialogTheme);
            cVar.f32626r = true;
            return cVar;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f32128d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$bottomEnvironmentMeterDialog$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final io.mimi.sdk.ux.widget.c invoke() {
            io.mimi.sdk.ux.widget.c cVar = new io.mimi.sdk.ux.widget.c(this.this$0.f32126a, R.style.MimiBottomSheetDialogTheme);
            cVar.f32626r = true;
            return cVar;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f32129e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$bottomPauseDialog$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final io.mimi.sdk.ux.widget.c invoke() {
            io.mimi.sdk.ux.widget.c cVar = new io.mimi.sdk.ux.widget.c(this.this$0.f32126a, R.style.MimiBottomSheetDialogTheme);
            cVar.f32626r = true;
            return cVar;
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterruptState f32131g = InterruptState.NONE;

    public e(M m2) {
        this.f32126a = m2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void a(e eVar, Reason reason) {
        ?? r3 = eVar.f32133i;
        if (r3 != 0) {
            r3.invoke(reason);
        }
        ?? r5 = eVar.k;
        if (r5 != 0) {
            r5.invoke(reason);
        }
    }

    public static /* synthetic */ void g(e eVar, io.mimi.sdk.ux.widget.c cVar, InterruptState interruptState, p015b1.a aVar, p051dc.a aVar2, int i3) {
        if ((i3 & 8) != 0) {
            aVar2 = null;
        }
        eVar.f(cVar, interruptState, aVar, null, aVar2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        if (kotlinx.coroutines.D.m(1000, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        if (kotlinx.coroutines.D.m(1000, r0) == r1) goto L56;
     */
    /* JADX WARN: Type inference failed for: r14v11, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r14v17, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.shared.e.b(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final io.mimi.sdk.ux.widget.c c() {
        return (io.mimi.sdk.ux.widget.c) this.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void d(Eb.h hVar, final Reason reason) {
        ?? r3 = this.j;
        if (r3 != 0) {
            r3.invoke(reason);
        }
        Button button = hVar.f1389f;
        button.setText(this.f32126a.getString(R.string.mimi_interruption_pause_option_exit));
        button.setVisibility(0);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(button, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$setupExitTestButton$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m625invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m625invoke() {
                this.this$0.h(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showExitConfirmationDialog$1
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m631invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m631invoke();
                        return kotlin.m.f33901a;
                    }
                }, reason);
            }
        });
    }

    public final void e(final p051dc.a aVar) {
        Eb.h hVarA = Eb.h.a((LayoutInflater) this.f32127b.getValue());
        hVarA.c.setVisibility(8);
        TextView textView = hVarA.f1390g;
        M m2 = this.f32126a;
        String string = m2.getString(R.string.mimi_interruption_absolute_volume_changed_title);
        kotlin.jvm.internal.h.f(string, "ctx.getString(res)");
        textView.setText(string);
        TextView textView2 = hVarA.f1387d;
        String string2 = m2.getString(R.string.mimi_interruption_absolute_volume_changed_message);
        kotlin.jvm.internal.h.f(string2, "ctx.getString(res)");
        textView2.setText(string2);
        Button button = hVarA.f1386b;
        button.setText(button.getContext().getString(R.string.mimi_interruption_absolute_volume_changed_action_confirmation));
        button.setVisibility(0);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(button, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$makeAutomaticVolumeAdjustmentInterruptionDialogBinding$1$1$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m624invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m624invoke() {
                aVar.invoke();
            }
        });
        d(hVarA, Reason.VOLUME_INTERRUPTION);
        hVarA.f1389f.setOnClickListener(new View.OnClickListener() { // from class: io.mimi.sdk.testflow.shared.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e this$0 = this.f32122a;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                this$0.h(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showAutoResolveVolumeChangeDialog$1$1
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m626invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m626invoke();
                        return kotlin.m.f33901a;
                    }
                }, Reason.VOLUME_INTERRUPTION);
            }
        });
        f(c(), InterruptState.AUTO_VOLUME_ADJUSTMENT, hVarA, null, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showAutoResolveVolumeChangeDialog$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m627invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m627invoke() {
                aVar.invoke();
            }
        });
    }

    public final void f(M4.i iVar, InterruptState interruptState, p015b1.a aVar, final p051dc.a aVar2, final p051dc.a aVar3) {
        this.f32131g = interruptState;
        this.f32132h = aVar;
        iVar.setCancelable(aVar2 != null);
        iVar.setContentView(aVar.getRoot().getRootView());
        iVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: io.mimi.sdk.testflow.shared.b
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                p051dc.a aVar4 = aVar2;
                if (aVar4 != null) {
                    aVar4.invoke();
                }
            }
        });
        iVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: io.mimi.sdk.testflow.shared.c
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                p051dc.a aVar4 = aVar3;
                if (aVar4 != null) {
                    aVar4.invoke();
                }
            }
        });
        iVar.show();
    }

    public final void h(final p051dc.a aVar, final Reason reason) {
        J.c.P(this.f32126a, R.string.mimi_interruption_pause_option_exit_confirmation_title, R.string.mimi_interruption_pause_option_all_confirmation_message, R.string.mimi_interruption_pause_option_exit, 0, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showExitConfirmationDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m632invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m632invoke() {
                e.a(this.this$0, reason);
                this.this$0.f32126a.finish();
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showExitConfirmationDialog$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m633invoke();
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m633invoke() {
                aVar.invoke();
                ?? r3 = this.k;
                if (r3 != 0) {
                    r3.invoke(reason);
                }
            }
        }, 144).show();
    }

    public final void i() {
        Eb.h hVarA = Eb.h.a((LayoutInflater) this.f32127b.getValue());
        TextView textView = hVarA.f1387d;
        textView.setLines(2);
        hVarA.f1388e.getLayoutTransition().enableTransitionType(4);
        hVarA.c.setVisibility(0);
        TextView textView2 = hVarA.f1390g;
        M m2 = this.f32126a;
        textView2.setText(m2.getString(R.string.mimi_interruption_headphones_connection_title_disconnected));
        textView2.setTextColor(io.mimi.sdk.ux.util.f.a(R.attr.mimiPrimaryTextColorHighlighted, m2));
        textView.setText(m2.getString(R.string.mimi_interruption_headphones_connection_message_disconnected));
        d(hVarA, Reason.HEADPHONE_DISCONNECTION_INTERRUPTION);
        g(this, c(), InterruptState.CONNECTIVITY, hVarA, null, 12);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void j(final Function1 function1, boolean z10) {
        ?? r3 = this.j;
        if (r3 != 0) {
            r3.invoke(Reason.PAUSE_INTERRUPTION);
        }
        R3.m mVar = new R3.m();
        View viewInflate = ((LayoutInflater) this.f32127b.getValue()).inflate(R.layout.mimi_dialog_pause_menu, (ViewGroup) null, false);
        int i3 = R.id.exitOption;
        if (((Button) p095h3.d.t(R.id.exitOption, viewInflate)) != null) {
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            int i10 = R.id.practiceAgainOption;
            if (((Button) p095h3.d.t(R.id.practiceAgainOption, viewInflate)) != null) {
                i10 = R.id.restartOption;
                if (((Button) p095h3.d.t(R.id.restartOption, viewInflate)) != null) {
                    i10 = R.id.resumeButton;
                    if (((Button) p095h3.d.t(R.id.resumeButton, viewInflate)) != null) {
                        i10 = R.id.skipOption;
                        Button button = (Button) p095h3.d.t(R.id.skipOption, viewInflate);
                        if (button != null) {
                            Eb.i iVar = new Eb.i(linearLayout, button, 0);
                            MenuOption[] menuOptionArrValues = MenuOption.values();
                            ArrayList<Pair> arrayList = new ArrayList(menuOptionArrValues.length);
                            for (MenuOption menuOption : menuOptionArrValues) {
                                arrayList.add(new Pair(iVar.f1392b.findViewById(menuOption.getResId()), menuOption));
                            }
                            for (Pair pair : arrayList) {
                                View view = (View) pair.component1();
                                final MenuOption menuOption2 = (MenuOption) pair.component2();
                                Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
                                kotlin.jvm.internal.h.f(view, "view");
                                io.mimi.sdk.ux.util.e.b(view, mVar, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showPauseDialog$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m636invoke();
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m636invoke() {
                                        function1.invoke(menuOption2);
                                    }
                                });
                            }
                            iVar.c.setVisibility(z10 ? 0 : 8);
                            f((io.mimi.sdk.ux.widget.c) this.f32129e.getValue(), InterruptState.PAUSE, iVar, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showPauseDialog$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m637invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m637invoke() {
                                    function1.invoke(MenuOption.RESUME);
                                    ?? r5 = this.k;
                                    if (r5 != 0) {
                                        r5.invoke(Reason.PAUSE_INTERRUPTION);
                                    }
                                }
                            }, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showPauseDialog$3
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m638invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m638invoke() {
                                    e.a(this.this$0, Reason.PAUSE_INTERRUPTION);
                                }
                            });
                            return;
                        }
                    }
                }
            }
            i3 = i10;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void k(final p051dc.a aVar) {
        ?? r3 = this.j;
        if (r3 != 0) {
            r3.invoke(Reason.AUDIO_AVAILABILITY_INTERRUPTION);
        }
        Eb.h hVarA = Eb.h.a((LayoutInflater) this.f32127b.getValue());
        hVarA.f1388e.getLayoutTransition().enableTransitionType(4);
        hVarA.c.setVisibility(0);
        TextView textView = hVarA.f1390g;
        M m2 = this.f32126a;
        textView.setText(m2.getString(R.string.mimi_interruption_troubleshoot_sound_title));
        hVarA.f1387d.setText(m2.getString(R.string.mimi_interruption_troubleshoot_sound_message));
        Button button = hVarA.f1386b;
        button.setText(button.getContext().getString(R.string.mimi_interruption_troubleshoot_sound_action));
        button.setVisibility(0);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(button, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$makeVolumeTroubleshootingInterruptionDialogBinding$1$1$1
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final Object invoke() {
                this.this$0.c().dismiss();
                ?? r5 = this.this$0.k;
                if (r5 == 0) {
                    return null;
                }
                r5.invoke(Reason.AUDIO_AVAILABILITY_INTERRUPTION);
                return kotlin.m.f33901a;
            }
        });
        g(this, c(), InterruptState.VOLUME_TROUBLESHOOT, hVarA, new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.BottomDialogManager$showVolumeTroubleshootDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m639invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m639invoke() {
                e.a(this.this$0, Reason.AUDIO_AVAILABILITY_INTERRUPTION);
                aVar.invoke();
            }
        }, 4);
    }
}
