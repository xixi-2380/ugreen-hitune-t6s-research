package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.layout.InterfaceC0759p;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0759p f11435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointerInteropFilter$DispatchToViewState f11436b = PointerInteropFilter$DispatchToViewState.Unknown;
    public final /* synthetic */ u c;

    public t(u uVar) {
        this.c = uVar;
    }

    public final void a(h hVar) {
        List list = hVar.f11403a;
        int size = list.size();
        int i3 = 0;
        while (true) {
            final u uVar = this.c;
            if (i3 >= size) {
                InterfaceC0759p interfaceC0759p = this.f11435a;
                if (interfaceC0759p == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                int i10 = F.c.f1552e;
                m.h(hVar, interfaceC0759p.K(F.c.f1550b), new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((MotionEvent) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(MotionEvent motionEvent) {
                        if (motionEvent.getActionMasked() != 0) {
                            Function1 function1 = uVar.f11437a;
                            if (function1 != null) {
                                function1.invoke(motionEvent);
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("onTouchEvent");
                                throw null;
                            }
                        }
                        t tVar = this.this$0;
                        Function1 function2 = uVar.f11437a;
                        if (function2 != null) {
                            tVar.f11436b = ((Boolean) function2.invoke(motionEvent)).booleanValue() ? PointerInteropFilter$DispatchToViewState.Dispatching : PointerInteropFilter$DispatchToViewState.NotDispatching;
                        } else {
                            kotlin.jvm.internal.h.n("onTouchEvent");
                            throw null;
                        }
                    }
                }, false);
                if (this.f11436b == PointerInteropFilter$DispatchToViewState.Dispatching) {
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((o) list.get(i11)).a();
                    }
                    Z1.p pVar = hVar.f11404b;
                    if (pVar == null) {
                        return;
                    }
                    pVar.f6472b = !uVar.c;
                    return;
                }
                return;
            }
            if (((o) list.get(i3)).b()) {
                if (this.f11436b == PointerInteropFilter$DispatchToViewState.Dispatching) {
                    InterfaceC0759p interfaceC0759p2 = this.f11435a;
                    if (interfaceC0759p2 == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    int i12 = F.c.f1552e;
                    m.h(hVar, interfaceC0759p2.K(F.c.f1550b), new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((MotionEvent) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(MotionEvent motionEvent) {
                            Function1 function1 = uVar.f11437a;
                            if (function1 != null) {
                                function1.invoke(motionEvent);
                            } else {
                                kotlin.jvm.internal.h.n("onTouchEvent");
                                throw null;
                            }
                        }
                    }, true);
                }
                this.f11436b = PointerInteropFilter$DispatchToViewState.NotDispatching;
                return;
            }
            i3++;
        }
    }

    public final void b() {
        if (this.f11436b == PointerInteropFilter$DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final u uVar = this.c;
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((MotionEvent) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(MotionEvent motionEvent) {
                    Function1 function2 = uVar.f11437a;
                    if (function2 != null) {
                        function2.invoke(motionEvent);
                    } else {
                        kotlin.jvm.internal.h.n("onTouchEvent");
                        throw null;
                    }
                }
            };
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            motionEventObtain.setSource(0);
            function1.invoke(motionEventObtain);
            motionEventObtain.recycle();
            this.f11436b = PointerInteropFilter$DispatchToViewState.Unknown;
            uVar.c = false;
        }
    }

    public final void c(h hVar, PointerEventPass pointerEventPass) {
        boolean z10;
        List list = hVar.f11403a;
        u uVar = this.c;
        if (uVar.c) {
            z10 = true;
            break;
        }
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z10 = false;
                break;
            }
            o oVar = (o) list.get(i3);
            if (m.a(oVar) || m.c(oVar)) {
                z10 = true;
                break;
            }
            i3++;
        }
        if (this.f11436b != PointerInteropFilter$DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z10) {
                a(hVar);
            }
            if (pointerEventPass == PointerEventPass.Final && !z10) {
                a(hVar);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size2 = list.size();
            for (int i10 = 0; i10 < size2; i10++) {
                if (!m.c((o) list.get(i10))) {
                    return;
                }
            }
            this.f11436b = PointerInteropFilter$DispatchToViewState.Unknown;
            uVar.c = false;
        }
    }
}
