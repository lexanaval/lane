package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ay9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ay9> CREATOR = new b65(25);

    /* JADX INFO: renamed from: i */
    public final int f1850i;

    /* JADX INFO: renamed from: j */
    public final String f1851j;

    /* JADX INFO: renamed from: k */
    public final long f1852k;

    /* JADX INFO: renamed from: l */
    public final int f1853l;

    /* JADX INFO: renamed from: m */
    public final boolean f1854m;

    public ay9(int i, String str, long j, int i2, boolean z) {
        this.f1850i = i;
        this.f1851j = str;
        this.f1852k = j;
        this.f1853l = i2;
        this.f1854m = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f1850i);
        jt4.m5878z(parcel, 2, this.f1851j);
        jt4.m5848D(parcel, 3, 8);
        parcel.writeLong(this.f1852k);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f1853l);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f1854m ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
