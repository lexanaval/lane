package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class uq7 implements Parcelable {
    public static final Parcelable.Creator<uq7> CREATOR = new b65(18);

    /* JADX INFO: renamed from: i */
    public iq3 f36029i;

    /* JADX INFO: renamed from: b */
    public final void m10787b(int i, Bundle bundle) {
        iq3 iq3Var = this.f36029i;
        if (iq3Var != null) {
            try {
                iq3Var.mo4657y0(i, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            iq3 tq7Var = this.f36029i;
            if (tq7Var == null) {
                tq7Var = new tq7(this);
                this.f36029i = tq7Var;
            }
            parcel.writeStrongBinder(tq7Var.asBinder());
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo432a(int i, Bundle bundle) {
    }
}
