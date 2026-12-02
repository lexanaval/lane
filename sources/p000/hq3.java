package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hq3 implements iq3 {

    /* JADX INFO: renamed from: d */
    public IBinder f13205d;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13205d;
    }

    @Override // p000.iq3
    /* JADX INFO: renamed from: y0 */
    public final void mo4657y0(int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(iq3.f15021c);
            parcelObtain.writeInt(i);
            parcelObtain.writeTypedObject(bundle, 0);
            this.f13205d.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
