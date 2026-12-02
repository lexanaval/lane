package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dt7 extends AbstractC0745u1 {
    public static final Parcelable.Creator<dt7> CREATOR = new kz9((byte) 14);

    /* JADX INFO: renamed from: i */
    public final int f6681i;

    /* JADX INFO: renamed from: j */
    public final boolean f6682j;

    /* JADX INFO: renamed from: k */
    public final boolean f6683k;

    /* JADX INFO: renamed from: l */
    public final int f6684l;

    /* JADX INFO: renamed from: m */
    public final int f6685m;

    public dt7(int i, boolean z, boolean z2, int i2, int i3) {
        this.f6681i = i;
        this.f6682j = z;
        this.f6683k = z2;
        this.f6684l = i2;
        this.f6685m = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f6681i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f6682j ? 1 : 0);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f6683k ? 1 : 0);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f6684l);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f6685m);
        jt4.m5850F(parcel, iM5849E);
    }
}
