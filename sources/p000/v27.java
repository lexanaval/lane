package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v27 {

    /* JADX INFO: renamed from: a */
    public final ue9 f36460a;

    /* JADX INFO: renamed from: b */
    public final long f36461b;

    public v27(ue9 ue9Var, long j) {
        this.f36460a = ue9Var;
        this.f36461b = j;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX INFO: renamed from: a */
    public final long m10937a(long j) {
        long j2;
        ue9 ue9Var = this.f36460a;
        if (ue9Var.f35571c && ue9Var.f35572d && ue9Var.f35570b && ue9Var.f35574f != null && !ue9Var.f35580l) {
            j2 = j - this.f36461b;
            if (j2 < 0) {
                j2 = 0;
            }
        } else {
            j2 = 0;
        }
        long j3 = ue9Var.f35579k;
        if (j3 < 0) {
            j3 = 0;
        }
        long j4 = j3 + j2;
        Long l = ue9Var.f35578j;
        if (l != null) {
            if (l.longValue() < 0) {
                l = null;
            }
            if (l != null) {
                long jLongValue = l.longValue();
                if (j4 > jLongValue) {
                    return jLongValue;
                }
            }
        }
        return j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v27)) {
            return false;
        }
        v27 v27Var = (v27) obj;
        return this.f36460a.equals(v27Var.f36460a) && this.f36461b == v27Var.f36461b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36461b) + (this.f36460a.hashCode() * 31);
    }

    public final String toString() {
        return "PresenceSnapshot(value=" + this.f36460a + ", receivedAtMs=" + this.f36461b + ")";
    }
}
