package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class w33 extends r48 {
    public static final v33 Companion = new v33();

    /* JADX INFO: renamed from: a */
    public final String f38074a;

    /* JADX INFO: renamed from: b */
    public final String f38075b;

    /* JADX INFO: renamed from: c */
    public final long f38076c;

    /* JADX INFO: renamed from: d */
    public final boolean f38077d;

    /* JADX INFO: renamed from: e */
    public final long f38078e;

    /* JADX INFO: renamed from: f */
    public final ue9 f38079f;

    public w33(int i, String str, String str2, long j, boolean z, long j2, ue9 ue9Var) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, u33.f35045a.mo24e());
            throw null;
        }
        this.f38074a = str;
        if ((i & 2) == 0) {
            this.f38075b = null;
        } else {
            this.f38075b = str2;
        }
        if ((i & 4) == 0) {
            this.f38076c = 0L;
        } else {
            this.f38076c = j;
        }
        if ((i & 8) == 0) {
            this.f38077d = true;
        } else {
            this.f38077d = z;
        }
        if ((i & 16) == 0) {
            this.f38078e = 0L;
        } else {
            this.f38078e = j2;
        }
        if ((i & 32) == 0) {
            this.f38079f = null;
        } else {
            this.f38079f = ue9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w33)) {
            return false;
        }
        w33 w33Var = (w33) obj;
        return z14.m12812k(this.f38074a, w33Var.f38074a) && z14.m12812k(this.f38075b, w33Var.f38075b) && this.f38076c == w33Var.f38076c && this.f38077d == w33Var.f38077d && this.f38078e == w33Var.f38078e && z14.m12812k(this.f38079f, w33Var.f38079f);
    }

    public final int hashCode() {
        int iHashCode = this.f38074a.hashCode() * 31;
        String str = this.f38075b;
        int iM10161d = tc5.m10161d(wv8.m11683b(tc5.m10161d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38076c), 31, this.f38077d), 31, this.f38078e);
        ue9 ue9Var = this.f38079f;
        return iM10161d + (ue9Var != null ? ue9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("FriendActivityEvent(laneId=", this.f38074a, ", trackId=", this.f38075b, ", positionMs=");
        sbM7228p.append(this.f38076c);
        sbM7228p.append(", isPaused=");
        sbM7228p.append(this.f38077d);
        tc5.m10182y(sbM7228p, ", updatedAt=", this.f38078e, ", presence=");
        sbM7228p.append(this.f38079f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
