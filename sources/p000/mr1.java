package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mr1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<mr1> CREATOR = new f0a((byte) 10);

    /* JADX INFO: renamed from: i */
    public final String f22658i;

    /* JADX INFO: renamed from: j */
    public final Bundle f22659j;

    /* JADX INFO: renamed from: k */
    public final Bundle f22660k;

    /* JADX INFO: renamed from: l */
    public final String f22661l;

    /* JADX INFO: renamed from: m */
    public final String f22662m;

    /* JADX INFO: renamed from: n */
    public final String f22663n;

    public mr1(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f22658i = str;
        this.f22659j = bundle;
        this.f22660k = bundle2;
        this.f22661l = str2;
        this.f22662m = str3;
        this.f22663n = str4;
        boolean z = (nl8.m7654p0(str3) || nl8.m7654p0(str4)) ? false : true;
        boolean z2 = !nl8.m7654p0(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
        ml1.m7235w(sb, "Either type: ", str, ", or requestType: ", str3);
        fr2.m3618q(tc5.m10173p(sb, " and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value."));
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f22658i);
        jt4.m5875w(parcel, 2, this.f22659j);
        jt4.m5875w(parcel, 3, this.f22660k);
        jt4.m5878z(parcel, 4, this.f22661l);
        jt4.m5878z(parcel, 5, this.f22662m);
        jt4.m5878z(parcel, 6, this.f22663n);
        jt4.m5850F(parcel, iM5849E);
    }
}
