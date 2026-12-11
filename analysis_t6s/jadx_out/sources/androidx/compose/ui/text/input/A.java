package androidx.compose.ui.text.input;

import B4.C0165e;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f12279b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Lambda f12281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f12282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f12283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f12284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f12285i;
    public final Object j;
    public Rect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0857d f12286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f12287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y f12288n;

    public A(View view, androidx.compose.ui.platform.r rVar) {
        m mVar = new m(view);
        B b10 = new B(Choreographer.getInstance());
        this.f12278a = view;
        this.f12279b = mVar;
        this.c = b10;
        this.f12281e = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onEditCommand$1
            public final void invoke(List<? extends h> list) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends h>) obj);
                return kotlin.m.f33901a;
            }
        };
        this.f12282f = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onImeActionPerformed$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m358invokeKlQnJC8(((k) obj).f12319a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
            public final void m358invokeKlQnJC8(int i3) {
            }
        };
        this.f12283g = new w("", androidx.compose.ui.text.A.f12167b, 4);
        this.f12284h = l.f12320f;
        this.f12285i = new ArrayList();
        this.j = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final BaseInputConnection invoke() {
                return new BaseInputConnection(this.this$0.f12278a, false);
            }
        });
        this.f12286l = new C0857d(rVar, mVar);
        this.f12287m = new androidx.compose.runtime.collection.d(new TextInputServiceAndroid$TextInputCommand[16]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.text.input.y, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(TextInputServiceAndroid$TextInputCommand textInputServiceAndroid$TextInputCommand) {
        this.f12287m.b(textInputServiceAndroid$TextInputCommand);
        if (this.f12288n == null) {
            ?? r3 = new Runnable() { // from class: androidx.compose.ui.text.input.y
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, kotlin.Lazy] */
                /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.Lazy] */
                /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.Boolean] */
                @Override // java.lang.Runnable
                public final void run() {
                    A a2 = this.f12348a;
                    m mVar = a2.f12279b;
                    a2.f12288n = null;
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    androidx.compose.runtime.collection.d dVar = a2.f12287m;
                    int i3 = dVar.c;
                    if (i3 > 0) {
                        Object[] objArr = dVar.f10719a;
                        int i10 = 0;
                        do {
                            TextInputServiceAndroid$TextInputCommand textInputServiceAndroid$TextInputCommand2 = (TextInputServiceAndroid$TextInputCommand) objArr[i10];
                            int i11 = z.f12349a[textInputServiceAndroid$TextInputCommand2.ordinal()];
                            if (i11 == 1) {
                                ?? r8 = Boolean.TRUE;
                                ref$ObjectRef.element = r8;
                                ref$ObjectRef2.element = r8;
                            } else if (i11 == 2) {
                                ?? r10 = Boolean.FALSE;
                                ref$ObjectRef.element = r10;
                                ref$ObjectRef2.element = r10;
                            } else if ((i11 == 3 || i11 == 4) && !kotlin.jvm.internal.h.b(ref$ObjectRef.element, Boolean.FALSE)) {
                                ref$ObjectRef2.element = Boolean.valueOf(textInputServiceAndroid$TextInputCommand2 == TextInputServiceAndroid$TextInputCommand.ShowKeyboard);
                            }
                            i10++;
                        } while (i10 < i3);
                    }
                    dVar.f();
                    if (kotlin.jvm.internal.h.b(ref$ObjectRef.element, Boolean.TRUE)) {
                        ((InputMethodManager) mVar.f12326b.getValue()).restartInput(mVar.f12325a);
                    }
                    Boolean bool = (Boolean) ref$ObjectRef2.element;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            ((C0165e) mVar.c.f2102b).R();
                        } else {
                            ((C0165e) mVar.c.f2102b).M();
                        }
                    }
                    if (kotlin.jvm.internal.h.b(ref$ObjectRef.element, Boolean.FALSE)) {
                        ((InputMethodManager) mVar.f12326b.getValue()).restartInput(mVar.f12325a);
                    }
                }
            };
            this.c.execute(r3);
            this.f12288n = r3;
        }
    }

    public final void b() {
        this.f12280d = false;
        this.f12281e = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$1
            public final void invoke(List<? extends h> list) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends h>) obj);
                return kotlin.m.f33901a;
            }
        };
        this.f12282f = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$2
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                m359invokeKlQnJC8(((k) obj).f12319a);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
            public final void m359invokeKlQnJC8(int i3) {
            }
        };
        this.k = null;
        a(TextInputServiceAndroid$TextInputCommand.StopInput);
    }
}
