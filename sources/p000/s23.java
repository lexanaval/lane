package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s23 implements Parcelable {
    public static final Parcelable.Creator<s23> CREATOR = new f0a((byte) 16);

    /* JADX INFO: renamed from: i */
    public String f31455i;

    /* JADX INFO: renamed from: j */
    public int f31456j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f31455i);
        parcel.writeInt(this.f31456j);
    }
}
