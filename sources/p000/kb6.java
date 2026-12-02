package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class kb6 {
    public static final jb6 Companion = new jb6();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f17565f;

    /* JADX INFO: renamed from: a */
    public final String f17566a;

    /* JADX INFO: renamed from: b */
    public final vb6 f17567b;

    /* JADX INFO: renamed from: c */
    public final String f17568c;

    /* JADX INFO: renamed from: d */
    public final String f17569d;

    /* JADX INFO: renamed from: e */
    public final ti7 f17570e;

    static {
        v96 v96Var = new v96((byte) 10);
        hj4 hj4Var = hj4.f12910j;
        f17565f = new kf4[]{null, o99.m7840K(hj4Var, v96Var), null, null, o99.m7840K(hj4Var, new v96((byte) 11))};
    }

    public /* synthetic */ kb6(int i, String str, vb6 vb6Var, String str2, String str3, ti7 ti7Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ib6.f14198a.mo24e());
            throw null;
        }
        this.f17566a = str;
        this.f17567b = vb6Var;
        if ((i & 4) == 0) {
            this.f17568c = null;
        } else {
            this.f17568c = str2;
        }
        if ((i & 8) == 0) {
            this.f17569d = "0";
        } else {
            this.f17569d = str3;
        }
        if ((i & 16) == 0) {
            this.f17570e = ti7.f34004k;
        } else {
            this.f17570e = ti7Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static kb6 m6167a(kb6 kb6Var, String str, ob6 ob6Var, String str2, String str3, ti7 ti7Var, int i) {
        if ((i & 1) != 0) {
            str = kb6Var.f17566a;
        }
        String str4 = str;
        vb6 vb6Var = ob6Var;
        if ((i & 2) != 0) {
            vb6Var = kb6Var.f17567b;
        }
        vb6 vb6Var2 = vb6Var;
        if ((i & 4) != 0) {
            str2 = kb6Var.f17568c;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = kb6Var.f17569d;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            ti7Var = kb6Var.f17570e;
        }
        ti7 ti7Var2 = ti7Var;
        kb6Var.getClass();
        str4.getClass();
        vb6Var2.getClass();
        str6.getClass();
        ti7Var2.getClass();
        return new kb6(str4, vb6Var2, str5, str6, ti7Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb6)) {
            return false;
        }
        kb6 kb6Var = (kb6) obj;
        return z14.m12812k(this.f17566a, kb6Var.f17566a) && z14.m12812k(this.f17567b, kb6Var.f17567b) && z14.m12812k(this.f17568c, kb6Var.f17568c) && z14.m12812k(this.f17569d, kb6Var.f17569d) && this.f17570e == kb6Var.f17570e;
    }

    public final int hashCode() {
        int iHashCode = (this.f17567b.hashCode() + (this.f17566a.hashCode() * 31)) * 31;
        String str = this.f17568c;
        return this.f17570e.hashCode() + wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f17569d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackWaveRequest(requestId=");
        sb.append(this.f17566a);
        sb.append(", source=");
        sb.append(this.f17567b);
        sb.append(", waveId=");
        ml1.m7235w(sb, this.f17568c, ", cursor=", this.f17569d, ", mode=");
        sb.append(this.f17570e);
        sb.append(")");
        return sb.toString();
    }

    public kb6(String str, vb6 vb6Var, String str2, String str3, ti7 ti7Var) {
        str.getClass();
        str3.getClass();
        ti7Var.getClass();
        this.f17566a = str;
        this.f17567b = vb6Var;
        this.f17568c = str2;
        this.f17569d = str3;
        this.f17570e = ti7Var;
    }

    public /* synthetic */ kb6(String str, vb6 vb6Var) {
        this(str, vb6Var, null, "0", ti7.f34004k);
    }
}
