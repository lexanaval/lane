package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tq7 extends Binder implements iq3 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f34545e = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uq7 f34546d;

    public tq7(uq7 uq7Var) {
        this.f34546d = uq7Var;
        attachInterface(this, iq3.f15021c);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = iq3.f15021c;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        mo4657y0(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
        return true;
    }

    @Override // p000.iq3
    /* JADX INFO: renamed from: y0 */
    public final void mo4657y0(int i, Bundle bundle) {
        this.f34546d.mo432a(i, bundle);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
