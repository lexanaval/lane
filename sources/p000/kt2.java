package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kt2 extends AbstractC0745u1 {
    public static final Parcelable.Creator<kt2> CREATOR = new kz9((byte) 16);

    /* JADX INFO: renamed from: i */
    public final String f18563i;

    /* JADX INFO: renamed from: j */
    public final int f18564j;

    /* JADX INFO: renamed from: k */
    public final long f18565k;

    /* JADX INFO: renamed from: l */
    public final boolean f18566l;

    public kt2(int i, long j, String str, boolean z) {
        this.f18563i = str;
        this.f18564j = i;
        this.f18565k = j;
        this.f18566l = z;
    }

    /* JADX INFO: renamed from: b */
    public final long m6387b() {
        long j = this.f18565k;
        return j == -1 ? this.f18564j : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kt2) {
            kt2 kt2Var = (kt2) obj;
            if (sd5.m9716B(this.f18563i, kt2Var.f18563i) && m6387b() == kt2Var.m6387b() && this.f18566l == kt2Var.f18566l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18563i, Long.valueOf(m6387b()), Boolean.valueOf(this.f18566l)});
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        ep3Var.m3121k(this.f18563i, "name");
        ep3Var.m3121k(Long.valueOf(m6387b()), "version");
        ep3Var.m3121k(Boolean.valueOf(this.f18566l), "is_fully_rolled_out");
        return ep3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f18563i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f18564j);
        long jM6387b = m6387b();
        jt4.m5848D(parcel, 3, 8);
        parcel.writeLong(jM6387b);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f18566l ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }

    public kt2(long j, String str) {
        this(-1, j, str, false);
    }
}
