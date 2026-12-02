package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c33 implements Parcelable {
    public static final Parcelable.Creator<c33> CREATOR = new f0a((byte) 18);

    /* JADX INFO: renamed from: i */
    public final String f3604i;

    /* JADX INFO: renamed from: j */
    public final String f3605j;

    /* JADX INFO: renamed from: k */
    public final boolean f3606k;

    /* JADX INFO: renamed from: l */
    public final boolean f3607l;

    /* JADX INFO: renamed from: m */
    public final int f3608m;

    /* JADX INFO: renamed from: n */
    public final int f3609n;

    /* JADX INFO: renamed from: o */
    public final String f3610o;

    /* JADX INFO: renamed from: p */
    public final boolean f3611p;

    /* JADX INFO: renamed from: q */
    public final boolean f3612q;

    /* JADX INFO: renamed from: r */
    public final boolean f3613r;

    /* JADX INFO: renamed from: s */
    public final boolean f3614s;

    /* JADX INFO: renamed from: t */
    public final int f3615t;

    /* JADX INFO: renamed from: u */
    public final String f3616u;

    /* JADX INFO: renamed from: v */
    public final int f3617v;

    /* JADX INFO: renamed from: w */
    public final boolean f3618w;

    public c33(Parcel parcel) {
        this.f3604i = parcel.readString();
        this.f3605j = parcel.readString();
        this.f3606k = parcel.readInt() != 0;
        this.f3607l = parcel.readInt() != 0;
        this.f3608m = parcel.readInt();
        this.f3609n = parcel.readInt();
        this.f3610o = parcel.readString();
        this.f3611p = parcel.readInt() != 0;
        this.f3612q = parcel.readInt() != 0;
        this.f3613r = parcel.readInt() != 0;
        this.f3614s = parcel.readInt() != 0;
        this.f3615t = parcel.readInt();
        this.f3616u = parcel.readString();
        this.f3617v = parcel.readInt();
        this.f3618w = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3604i);
        sb.append(" (");
        sb.append(this.f3605j);
        sb.append(")}:");
        if (this.f3606k) {
            sb.append(" fromLayout");
        }
        if (this.f3607l) {
            sb.append(" dynamicContainer");
        }
        int i = this.f3609n;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f3610o;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f3611p) {
            sb.append(" retainInstance");
        }
        if (this.f3612q) {
            sb.append(" removing");
        }
        if (this.f3613r) {
            sb.append(" detached");
        }
        if (this.f3614s) {
            sb.append(" hidden");
        }
        String str2 = this.f3616u;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f3617v);
        }
        if (this.f3618w) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3604i);
        parcel.writeString(this.f3605j);
        parcel.writeInt(this.f3606k ? 1 : 0);
        parcel.writeInt(this.f3607l ? 1 : 0);
        parcel.writeInt(this.f3608m);
        parcel.writeInt(this.f3609n);
        parcel.writeString(this.f3610o);
        parcel.writeInt(this.f3611p ? 1 : 0);
        parcel.writeInt(this.f3612q ? 1 : 0);
        parcel.writeInt(this.f3613r ? 1 : 0);
        parcel.writeInt(this.f3614s ? 1 : 0);
        parcel.writeInt(this.f3615t);
        parcel.writeString(this.f3616u);
        parcel.writeInt(this.f3617v);
        parcel.writeInt(this.f3618w ? 1 : 0);
    }

    public c33(j23 j23Var) {
        this.f3604i = j23Var.getClass().getName();
        this.f3605j = j23Var.f15593m;
        this.f3606k = j23Var.f15602v;
        this.f3607l = j23Var.f15604x;
        this.f3608m = j23Var.f15568F;
        this.f3609n = j23Var.f15569G;
        this.f3610o = j23Var.f15570H;
        this.f3611p = j23Var.f15573K;
        this.f3612q = j23Var.f15600t;
        this.f3613r = j23Var.f15572J;
        this.f3614s = j23Var.f15571I;
        this.f3615t = j23Var.f15583U.ordinal();
        this.f3616u = j23Var.f15596p;
        this.f3617v = j23Var.f15597q;
        this.f3618w = j23Var.f15578P;
    }
}
