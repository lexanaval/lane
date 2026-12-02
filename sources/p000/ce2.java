package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ce2 implements Parcelable {
    public static final Parcelable.Creator<ce2> CREATOR = new f0a((byte) 14);

    /* JADX INFO: renamed from: i */
    public int f4121i;

    /* JADX INFO: renamed from: j */
    public final UUID f4122j;

    /* JADX INFO: renamed from: k */
    public final String f4123k;

    /* JADX INFO: renamed from: l */
    public final String f4124l;

    /* JADX INFO: renamed from: m */
    public final byte[] f4125m;

    public ce2(Parcel parcel) {
        this.f4122j = new UUID(parcel.readLong(), parcel.readLong());
        this.f4123k = parcel.readString();
        String string = parcel.readString();
        String str = fh9.f9454a;
        this.f4124l = string;
        this.f4125m = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ce2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ce2 ce2Var = (ce2) obj;
        return Objects.equals(this.f4123k, ce2Var.f4123k) && Objects.equals(this.f4124l, ce2Var.f4124l) && this.f4122j.equals(ce2Var.f4122j) && Arrays.equals(this.f4125m, ce2Var.f4125m);
    }

    public final int hashCode() {
        int i = this.f4121i;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f4122j.hashCode() * 31;
        String str = this.f4123k;
        int iHashCode2 = Arrays.hashCode(this.f4125m) + wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f4124l, 31);
        this.f4121i = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.f4122j;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f4123k);
        parcel.writeString(this.f4124l);
        parcel.writeByteArray(this.f4125m);
    }
}
