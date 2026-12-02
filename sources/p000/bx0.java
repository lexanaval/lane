package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bx0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<bx0> CREATOR = new kz9((byte) 6);

    /* JADX INFO: renamed from: i */
    public final boolean f3375i;

    /* JADX INFO: renamed from: j */
    public final String f3376j;

    /* JADX INFO: renamed from: k */
    public final String f3377k;

    /* JADX INFO: renamed from: l */
    public final boolean f3378l;

    /* JADX INFO: renamed from: m */
    public final String f3379m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f3380n;

    /* JADX INFO: renamed from: o */
    public final boolean f3381o;

    public bx0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        tt4.m10382h("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.f3375i = z;
        if (z) {
            tt4.m10388n(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f3376j = str;
        this.f3377k = str2;
        this.f3378l = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f3380n = arrayList2;
        this.f3379m = str3;
        this.f3381o = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bx0)) {
            return false;
        }
        bx0 bx0Var = (bx0) obj;
        return this.f3375i == bx0Var.f3375i && sd5.m9716B(this.f3376j, bx0Var.f3376j) && sd5.m9716B(this.f3377k, bx0Var.f3377k) && this.f3378l == bx0Var.f3378l && sd5.m9716B(this.f3379m, bx0Var.f3379m) && sd5.m9716B(this.f3380n, bx0Var.f3380n) && this.f3381o == bx0Var.f3381o;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3375i), this.f3376j, this.f3377k, Boolean.valueOf(this.f3378l), this.f3379m, this.f3380n, Boolean.valueOf(this.f3381o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f3375i ? 1 : 0);
        jt4.m5878z(parcel, 2, this.f3376j);
        jt4.m5878z(parcel, 3, this.f3377k);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f3378l ? 1 : 0);
        jt4.m5878z(parcel, 5, this.f3379m);
        ArrayList arrayList = this.f3380n;
        if (arrayList != null) {
            int iM5849E2 = jt4.m5849E(parcel, 6);
            parcel.writeStringList(arrayList);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5848D(parcel, 7, 4);
        parcel.writeInt(this.f3381o ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
