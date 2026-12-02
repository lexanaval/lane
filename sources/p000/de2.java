package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de2 implements Comparator, Parcelable {
    public static final Parcelable.Creator<de2> CREATOR = new f0a((byte) 13);

    /* JADX INFO: renamed from: i */
    public final ce2[] f5938i;

    /* JADX INFO: renamed from: j */
    public int f5939j;

    /* JADX INFO: renamed from: k */
    public final String f5940k;

    public de2(Parcel parcel) {
        this.f5940k = parcel.readString();
        ce2[] ce2VarArr = (ce2[]) parcel.createTypedArray(ce2.CREATOR);
        String str = fh9.f9454a;
        this.f5938i = ce2VarArr;
        int length = ce2VarArr.length;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ce2 ce2Var = (ce2) obj;
        ce2 ce2Var2 = (ce2) obj2;
        UUID uuid = o41.f24809b;
        if (uuid.equals(ce2Var.f4122j)) {
            return uuid.equals(ce2Var2.f4122j) ? 0 : 1;
        }
        return ce2Var.f4122j.compareTo(ce2Var2.f4122j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && de2.class == obj.getClass()) {
            de2 de2Var = (de2) obj;
            if (Objects.equals(this.f5940k, de2Var.f5940k) && Arrays.equals(this.f5938i, de2Var.f5938i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f5939j;
        if (i != 0) {
            return i;
        }
        String str = this.f5940k;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f5938i);
        this.f5939j = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5940k);
        parcel.writeTypedArray(this.f5938i, 0);
    }
}
