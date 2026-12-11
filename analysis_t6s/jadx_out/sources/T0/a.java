package T0;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    boolean A(int i3);

    e I(String str);

    void K(boolean z10);

    long M();

    int N(String str, int i3, ContentValues contentValues, String str2, Object[] objArr);

    Cursor P(d dVar, CancellationSignal cancellationSignal);

    boolean R();

    Cursor S(String str);

    long T(String str, int i3, ContentValues contentValues);

    boolean X();

    boolean Y();

    void Z(int i3);

    void a0(long j);

    int b(String str, String str2, Object[] objArr);

    void f();

    List g();

    String getPath();

    int getVersion();

    void h(String str);

    Cursor i(d dVar);

    boolean isOpen();

    boolean isReadOnly();

    boolean j();

    long o();

    void q();

    void s(String str, Object[] objArr);

    void setLocale(Locale locale);

    void setVersion(int i3);

    void t();

    long u(long j);

    boolean y();

    void z();
}
