package p000;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eq3 implements fq3 {

    /* JADX INFO: renamed from: d */
    public IBinder f8196d;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8196d;
    }

    @Override // p000.fq3
    /* JADX INFO: renamed from: l */
    public final void mo3141l(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(fq3.f9800a);
            parcelObtain.writeStringArray(strArr);
            this.f8196d.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
