package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg0 {

    /* JADX INFO: renamed from: a */
    public final long f4212a;

    /* JADX INFO: renamed from: b */
    public final long f4213b;

    /* JADX INFO: renamed from: c */
    public final Set f4214c;

    public cg0(long j, long j2, Set set) {
        this.f4212a = j;
        this.f4213b = j2;
        this.f4214c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cg0) {
            cg0 cg0Var = (cg0) obj;
            if (this.f4212a == cg0Var.f4212a && this.f4213b == cg0Var.f4213b && this.f4214c.equals(cg0Var.f4214c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f4212a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        long j2 = this.f4213b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f4214c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f4212a + ", maxAllowedDelay=" + this.f4213b + ", flags=" + this.f4214c + "}";
    }
}
