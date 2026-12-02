package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class pk7 {
    public static final ok7 Companion = new ok7();

    /* JADX INFO: renamed from: a */
    public final int f27411a;

    /* JADX INFO: renamed from: b */
    public final String f27412b;

    /* JADX INFO: renamed from: c */
    public final String f27413c;

    /* JADX INFO: renamed from: d */
    public final long f27414d;

    /* JADX INFO: renamed from: e */
    public final n52 f27415e;

    public /* synthetic */ pk7(int i, int i2, String str, String str2, long j, n52 n52Var) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, nk7.f24003a.mo24e());
            throw null;
        }
        this.f27411a = i2;
        this.f27412b = str;
        this.f27413c = str2;
        this.f27414d = j;
        this.f27415e = n52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk7)) {
            return false;
        }
        pk7 pk7Var = (pk7) obj;
        return this.f27411a == pk7Var.f27411a && z14.m12812k(this.f27412b, pk7Var.f27412b) && z14.m12812k(this.f27413c, pk7Var.f27413c) && this.f27414d == pk7Var.f27414d && z14.m12812k(this.f27415e, pk7Var.f27415e);
    }

    public final int hashCode() {
        return this.f27415e.hashCode() + tc5.m10161d(wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f27411a) * 31, this.f27412b, 31), this.f27413c, 31), 31, this.f27414d);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f27411a, "RefreshRecoveryResponse(recoveryVersion=", ", refreshRequestId=", this.f27412b, ", recoveredRefreshToken=");
        sbM7226n.append(this.f27413c);
        sbM7226n.append(", refreshTokenExpiresAt=");
        sbM7226n.append(this.f27414d);
        sbM7226n.append(", session=");
        sbM7226n.append(this.f27415e);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }
}
