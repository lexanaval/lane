package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ri8 implements Comparable, Parcelable {
    public static final Parcelable.Creator<ri8> CREATOR = new b65(20);

    /* JADX INFO: renamed from: l */
    public static final String f30606l;

    /* JADX INFO: renamed from: m */
    public static final String f30607m;

    /* JADX INFO: renamed from: n */
    public static final String f30608n;

    /* JADX INFO: renamed from: i */
    public final int f30609i;

    /* JADX INFO: renamed from: j */
    public final int f30610j;

    /* JADX INFO: renamed from: k */
    public final int f30611k;

    static {
        String str = fh9.f9454a;
        f30606l = "0";
        f30607m = "1";
        f30608n = "2";
    }

    public ri8(Parcel parcel) {
        this.f30609i = parcel.readInt();
        this.f30610j = parcel.readInt();
        this.f30611k = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ri8 ri8Var = (ri8) obj;
        int i = this.f30609i - ri8Var.f30609i;
        return (i == 0 && (i = this.f30610j - ri8Var.f30610j) == 0) ? this.f30611k - ri8Var.f30611k : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ri8.class == obj.getClass()) {
            ri8 ri8Var = (ri8) obj;
            if (this.f30609i == ri8Var.f30609i && this.f30610j == ri8Var.f30610j && this.f30611k == ri8Var.f30611k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f30609i * 31) + this.f30610j) * 31) + this.f30611k;
    }

    public final String toString() {
        return this.f30609i + "." + this.f30610j + "." + this.f30611k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f30609i);
        parcel.writeInt(this.f30610j);
        parcel.writeInt(this.f30611k);
    }

    public ri8(int i, int i2, int i3) {
        this.f30609i = i;
        this.f30610j = i2;
        this.f30611k = i3;
    }
}
