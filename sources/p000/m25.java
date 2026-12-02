package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m25 extends Binder implements zp3 {

    /* JADX INFO: renamed from: d */
    public final WeakReference f20722d;

    public m25(s35 s35Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f20722d = new WeakReference(s35Var);
    }

    @Override // p000.zp3
    /* JADX INFO: renamed from: U */
    public final void mo7074U(int i) {
    }

    @Override // p000.zp3
    /* JADX INFO: renamed from: b */
    public final void mo7075b(int i) {
    }

    @Override // p000.zp3
    /* JADX INFO: renamed from: h */
    public final void mo7076h(ua6 ua6Var) {
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            mo7076h(parcel.readInt() != 0 ? ua6.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
        if (i == 9) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            mo7075b(parcel.readInt());
            return true;
        }
        if (i == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.f20722d;
        switch (i) {
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                parcel.readInt();
                return true;
            case 12:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo7074U(parcel.readInt());
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
