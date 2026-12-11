package I5;

import android.bluetooth.BluetoothGatt;
import java.util.HashMap;
import kotlin.m;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2662a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2663b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2664d;

    public /* synthetic */ a(int i3, N5.b bVar, BluetoothGatt bluetoothGatt) {
        this.c = bVar;
        this.f2663b = i3;
        this.f2664d = bluetoothGatt;
    }

    @Override // p051dc.a
    public final Object invoke() {
        String strA;
        int i3 = this.f2662a;
        Object obj = this.f2664d;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                N5.b bVar = (N5.b) obj2;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) obj;
                HashMap map = f.f2672a;
                if (bVar == null || (strA = bVar.a()) == null) {
                    strA = "";
                }
                f.d(strA, 1, bVar, this.f2663b, bluetoothGatt, null, 96);
                f.g("连接成功...");
                return m.f33901a;
            default:
                return ((Regex) obj2).find((CharSequence) obj, this.f2663b);
        }
    }

    public /* synthetic */ a(Regex regex, CharSequence charSequence, int i3) {
        this.c = regex;
        this.f2664d = charSequence;
        this.f2663b = i3;
    }
}
