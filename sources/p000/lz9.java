package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<lz9> CREATOR = new kz9(1);

    /* JADX INFO: renamed from: i */
    public final int f20613i;

    /* JADX INFO: renamed from: j */
    public final IBinder f20614j;

    /* JADX INFO: renamed from: k */
    public final ok1 f20615k;

    /* JADX INFO: renamed from: l */
    public final boolean f20616l;

    /* JADX INFO: renamed from: m */
    public final boolean f20617m;

    public lz9(int i, IBinder iBinder, ok1 ok1Var, boolean z, boolean z2) {
        this.f20613i = i;
        this.f20614j = iBinder;
        this.f20615k = ok1Var;
        this.f20616l = z;
        this.f20617m = z2;
    }

    public final boolean equals(Object obj) {
        Object x3aVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz9)) {
            return false;
        }
        lz9 lz9Var = (lz9) obj;
        if (!this.f20615k.equals(lz9Var.f20615k)) {
            return false;
        }
        Object x3aVar2 = null;
        IBinder iBinder = this.f20614j;
        if (iBinder == null) {
            x3aVar = null;
        } else {
            int i = AbstractBinderC0413l3.f19031e;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            x3aVar = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new x3a(iBinder);
        }
        IBinder iBinder2 = lz9Var.f20614j;
        if (iBinder2 != null) {
            int i2 = AbstractBinderC0413l3.f19031e;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            x3aVar2 = iInterfaceQueryLocalInterface2 instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface2 : new x3a(iBinder2);
        }
        return sd5.m9716B(x3aVar, x3aVar2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f20613i);
        IBinder iBinder = this.f20614j;
        if (iBinder != null) {
            int iM5849E2 = jt4.m5849E(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5877y(parcel, 3, this.f20615k, i);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f20616l ? 1 : 0);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f20617m ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
