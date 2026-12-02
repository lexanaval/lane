package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rc3 extends AbstractC0745u1 {
    public static final Parcelable.Creator<rc3> CREATOR = new b65(21);

    /* JADX INFO: renamed from: i */
    public final int f30290i;

    /* JADX INFO: renamed from: j */
    public final int f30291j;

    /* JADX INFO: renamed from: k */
    public final Bundle f30292k;

    public rc3(int i, int i2, Bundle bundle) {
        this.f30290i = i;
        this.f30291j = i2;
        this.f30292k = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f30290i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f30291j);
        jt4.m5875w(parcel, 3, this.f30292k);
        jt4.m5850F(parcel, iM5849E);
    }
}
