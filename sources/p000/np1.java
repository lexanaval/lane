package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class np1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<np1> CREATOR = new f0a((byte) 9);

    /* JADX INFO: renamed from: i */
    public final String f24183i;

    /* JADX INFO: renamed from: j */
    public final Bundle f24184j;

    public np1(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.f24183i = str;
        this.f24184j = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f24183i);
        jt4.m5875w(parcel, 2, this.f24184j);
        jt4.m5850F(parcel, iM5849E);
    }
}
