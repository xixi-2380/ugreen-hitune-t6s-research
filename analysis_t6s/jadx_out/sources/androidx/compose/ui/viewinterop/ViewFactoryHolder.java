package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.platform.AbstractC0794a;
import com.google.common.reflect.x;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewFactoryHolder extends c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Function1 f12474A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Function1 f12475B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Function1 f12476C;
    public final View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.compose.ui.input.nestedscroll.b f12477y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.compose.runtime.saveable.f f12478z;

    public ViewFactoryHolder(Context context, Function1 function1, AbstractC0695p abstractC0695p, androidx.compose.runtime.saveable.g gVar, int i3, f0 f0Var) {
        View view = (View) function1.invoke(context);
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        super(context, abstractC0695p, i3, bVar, view, f0Var);
        this.x = view;
        this.f12477y = bVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i3);
        Object objD = gVar != null ? gVar.d(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objD instanceof SparseArray ? (SparseArray) objD : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (gVar != null) {
            setSavableRegistryEntry(gVar.e(strValueOf, new p051dc.a() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final Object invoke() {
                    SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
                    this.this$0.x.saveHierarchyState(sparseArray2);
                    return sparseArray2;
                }
            }));
        }
        Function1 function2 = g.f12504a;
        this.f12474A = function2;
        this.f12475B = function2;
        this.f12476C = function2;
    }

    public static final void e(ViewFactoryHolder viewFactoryHolder) {
        viewFactoryHolder.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(androidx.compose.runtime.saveable.f fVar) {
        androidx.compose.runtime.saveable.f fVar2 = this.f12478z;
        if (fVar2 != null) {
            ((x) fVar2).I();
        }
        this.f12478z = fVar;
    }

    public final androidx.compose.ui.input.nestedscroll.b getDispatcher() {
        return this.f12477y;
    }

    public final Function1 getReleaseBlock() {
        return this.f12476C;
    }

    public final Function1 getResetBlock() {
        return this.f12475B;
    }

    public /* bridge */ /* synthetic */ AbstractC0794a getSubCompositionView() {
        return null;
    }

    public final Function1 getUpdateBlock() {
        return this.f12474A;
    }

    public final void setReleaseBlock(Function1 function1) {
        this.f12476C = function1;
        setRelease(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$releaseBlock$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m366invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m366invoke() {
                ViewFactoryHolder viewFactoryHolder = this.this$0;
                viewFactoryHolder.getReleaseBlock().invoke(viewFactoryHolder.x);
                ViewFactoryHolder.e(this.this$0);
            }
        });
    }

    public final void setResetBlock(Function1 function1) {
        this.f12475B = function1;
        setReset(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$resetBlock$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m367invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m367invoke() {
                ViewFactoryHolder viewFactoryHolder = this.this$0;
                viewFactoryHolder.getResetBlock().invoke(viewFactoryHolder.x);
            }
        });
    }

    public final void setUpdateBlock(Function1 function1) {
        this.f12474A = function1;
        setUpdate(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$updateBlock$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m368invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m368invoke() {
                ViewFactoryHolder viewFactoryHolder = this.this$0;
                viewFactoryHolder.getUpdateBlock().invoke(viewFactoryHolder.x);
            }
        });
    }

    public View getViewRoot() {
        return this;
    }
}
