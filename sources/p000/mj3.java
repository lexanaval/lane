package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mj3 {

    /* JADX INFO: renamed from: a */
    public final lg3 f22312a;

    /* JADX INFO: renamed from: b */
    public final long f22313b;

    /* JADX INFO: renamed from: c */
    public final ti7 f22314c;

    public mj3(lg3 lg3Var, long j, ti7 ti7Var) {
        lg3Var.getClass();
        this.f22312a = lg3Var;
        this.f22313b = j;
        this.f22314c = ti7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj3)) {
            return false;
        }
        mj3 mj3Var = (mj3) obj;
        return z14.m12812k(this.f22312a, mj3Var.f22312a) && this.f22313b == mj3Var.f22313b && this.f22314c == mj3Var.f22314c;
    }

    public final int hashCode() {
        return this.f22314c.hashCode() + tc5.m10161d(this.f22312a.hashCode() * 31, 31, this.f22313b);
    }

    public final String toString() {
        return "AppliedWaveMode(key=" + this.f22312a + ", invalidationId=" + this.f22313b + ", mode=" + this.f22314c + ")";
    }
}
