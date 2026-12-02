package p000;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq3 implements cq3 {

    /* JADX INFO: renamed from: d */
    public IBinder f1473d;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1473d;
    }

    @Override // p000.cq3
    /* JADX INFO: renamed from: d0 */
    public final void mo538d0(zp3 zp3Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder((m25) zp3Var);
            this.f1473d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
