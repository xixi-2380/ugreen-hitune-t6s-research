package p217r0;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.D0;
import androidx.appcompat.widget.f1;
import com.quick.qt.analytics.pro.bd;
import io.mimi.sdk.testflow.util.j;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37495b;
    public Cursor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f37497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D0 f37498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f37499g;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                j jVar = this.f37497e;
                if (jVar != null) {
                    cursor2.unregisterContentObserver(jVar);
                }
                D0 d10 = this.f37498f;
                if (d10 != null) {
                    cursor2.unregisterDataSetObserver(d10);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                j jVar2 = this.f37497e;
                if (jVar2 != null) {
                    cursor.registerContentObserver(jVar2);
                }
                D0 d11 = this.f37498f;
                if (d11 != null) {
                    cursor.registerDataSetObserver(d11);
                }
                this.f37496d = cursor.getColumnIndexOrThrow(bd.f24126d);
                this.f37494a = true;
                notifyDataSetChanged();
            } else {
                this.f37496d = -1;
                this.f37494a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f37494a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f37494a) {
            return null;
        }
        this.c.moveToPosition(i3);
        if (view == null) {
            f1 f1Var = (f1) this;
            view = f1Var.j.inflate(f1Var.f7847i, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f37499g == null) {
            b bVar = new b();
            bVar.f37500a = this;
            this.f37499g = bVar;
        }
        return this.f37499g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        Cursor cursor;
        if (!this.f37494a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        Cursor cursor;
        if (this.f37494a && (cursor = this.c) != null && cursor.moveToPosition(i3)) {
            return this.c.getLong(this.f37496d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f37494a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.c.moveToPosition(i3)) {
            throw new IllegalStateException(B.b(i3, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.c);
        return view;
    }
}
