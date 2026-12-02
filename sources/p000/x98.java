package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x98 extends AbstractC0745u1 {
    public static final Parcelable.Creator<x98> CREATOR = new kz9((byte) 11);

    /* JADX INFO: renamed from: i */
    public final String f39988i;

    /* JADX INFO: renamed from: j */
    public final String f39989j;

    /* JADX INFO: renamed from: k */
    public final String f39990k;

    /* JADX INFO: renamed from: l */
    public final String f39991l;

    /* JADX INFO: renamed from: m */
    public final Uri f39992m;

    /* JADX INFO: renamed from: n */
    public final String f39993n;

    /* JADX INFO: renamed from: o */
    public final String f39994o;

    /* JADX INFO: renamed from: p */
    public final String f39995p;

    /* JADX INFO: renamed from: q */
    public final ob7 f39996q;

    public x98(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, ob7 ob7Var) {
        tt4.m10387m(str);
        this.f39988i = str;
        this.f39989j = str2;
        this.f39990k = str3;
        this.f39991l = str4;
        this.f39992m = uri;
        this.f39993n = str5;
        this.f39994o = str6;
        this.f39995p = str7;
        this.f39996q = ob7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x98)) {
            return false;
        }
        x98 x98Var = (x98) obj;
        return sd5.m9716B(this.f39988i, x98Var.f39988i) && sd5.m9716B(this.f39989j, x98Var.f39989j) && sd5.m9716B(this.f39990k, x98Var.f39990k) && sd5.m9716B(this.f39991l, x98Var.f39991l) && sd5.m9716B(this.f39992m, x98Var.f39992m) && sd5.m9716B(this.f39993n, x98Var.f39993n) && sd5.m9716B(this.f39994o, x98Var.f39994o) && sd5.m9716B(this.f39995p, x98Var.f39995p) && sd5.m9716B(this.f39996q, x98Var.f39996q);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f39988i, this.f39989j, this.f39990k, this.f39991l, this.f39992m, this.f39993n, this.f39994o, this.f39995p, this.f39996q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f39988i);
        jt4.m5878z(parcel, 2, this.f39989j);
        jt4.m5878z(parcel, 3, this.f39990k);
        jt4.m5878z(parcel, 4, this.f39991l);
        jt4.m5877y(parcel, 5, this.f39992m, i);
        jt4.m5878z(parcel, 6, this.f39993n);
        jt4.m5878z(parcel, 7, this.f39994o);
        jt4.m5878z(parcel, 8, this.f39995p);
        jt4.m5877y(parcel, 9, this.f39996q, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
