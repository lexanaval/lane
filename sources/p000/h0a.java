package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h0a implements IInterface {

    /* JADX INFO: renamed from: d */
    public final IBinder f12014d;

    public h0a(IBinder iBinder) {
        this.f12014d = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12014d;
    }

    /* JADX INFO: renamed from: k */
    public final void m4346k(x1a x1aVar, la3 la3Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(x1aVar);
            parcelObtain.writeInt(1);
            m3a.m7103a(la3Var, parcelObtain, 0);
            this.f12014d.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
