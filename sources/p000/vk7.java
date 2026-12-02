package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vk7 {
    public static final uk7 Companion = new uk7();

    /* JADX INFO: renamed from: a */
    public final String f37224a;

    /* JADX INFO: renamed from: b */
    public final long f37225b;

    /* JADX INFO: renamed from: c */
    public final String f37226c;

    /* JADX INFO: renamed from: d */
    public final long f37227d;

    /* JADX INFO: renamed from: e */
    public final n52 f37228e;

    /* JADX INFO: renamed from: f */
    public final jk7 f37229f;

    public /* synthetic */ vk7(int i, String str, long j, String str2, long j2, n52 n52Var, jk7 jk7Var) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, tk7.f34221a.mo24e());
            throw null;
        }
        this.f37224a = str;
        this.f37225b = j;
        this.f37226c = str2;
        this.f37227d = j2;
        this.f37228e = n52Var;
        if ((i & 32) == 0) {
            this.f37229f = null;
        } else {
            this.f37229f = jk7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk7)) {
            return false;
        }
        vk7 vk7Var = (vk7) obj;
        return z14.m12812k(this.f37224a, vk7Var.f37224a) && this.f37225b == vk7Var.f37225b && z14.m12812k(this.f37226c, vk7Var.f37226c) && this.f37227d == vk7Var.f37227d && z14.m12812k(this.f37228e, vk7Var.f37228e) && z14.m12812k(this.f37229f, vk7Var.f37229f);
    }

    public final int hashCode() {
        int iHashCode = (this.f37228e.hashCode() + tc5.m10161d(wv8.m11684c(tc5.m10161d(this.f37224a.hashCode() * 31, 31, this.f37225b), this.f37226c, 31), 31, this.f37227d)) * 31;
        jk7 jk7Var = this.f37229f;
        return iHashCode + (jk7Var == null ? 0 : Integer.hashCode(jk7Var.f16376a));
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f37225b, "RefreshTokenResponse(token=", this.f37224a, ", tokenExpiresAt=");
        sbM10177t.append(", refreshToken=");
        sbM10177t.append(this.f37226c);
        sbM10177t.append(", refreshTokenExpiresAt=");
        sbM10177t.append(this.f37227d);
        sbM10177t.append(", session=");
        sbM10177t.append(this.f37228e);
        sbM10177t.append(", refreshRecovery=");
        sbM10177t.append(this.f37229f);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
