package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d12 implements Parcelable {
    public static final Parcelable.Creator<d12> CREATOR = new f0a((byte) 12);

    /* JADX INFO: renamed from: i */
    public final int f5341i;

    public d12(int i) {
        this.f5341i = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d12) && this.f5341i == ((d12) obj).f5341i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5341i);
    }

    public final String toString() {
        return tc5.m10168k(this.f5341i, "DefaultLazyKey(index=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5341i);
    }
}
