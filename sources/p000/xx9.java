package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xx9 implements IInterface {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte f41045d;

    /* JADX INFO: renamed from: e */
    public final IBinder f41046e;

    /* JADX INFO: renamed from: f */
    public final String f41047f;

    public /* synthetic */ xx9(IBinder iBinder, String str, byte b) {
        this.f41045d = b;
        this.f41046e = iBinder;
        this.f41047f = str;
    }

    /* JADX INFO: renamed from: P */
    public final void m12346P(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f41046e.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f41045d) {
            case 0:
                break;
        }
        return this.f41046e;
    }

    /* JADX INFO: renamed from: k */
    public final Parcel m12347k() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f41047f);
        return parcelObtain;
    }
}
