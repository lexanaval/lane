package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s12 {

    /* JADX INFO: renamed from: a */
    public final t07 f31414a;

    /* JADX INFO: renamed from: b */
    public final String f31415b;

    /* JADX INFO: renamed from: c */
    public final long f31416c;

    /* JADX INFO: renamed from: d */
    public final qq7 f31417d;

    /* JADX INFO: renamed from: e */
    public final boolean f31418e;

    public s12(t07 t07Var, String str, long j, qq7 qq7Var, boolean z) {
        str.getClass();
        qq7Var.getClass();
        this.f31414a = t07Var;
        this.f31415b = str;
        this.f31416c = j;
        this.f31417d = qq7Var;
        this.f31418e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s12)) {
            return false;
        }
        s12 s12Var = (s12) obj;
        return this.f31414a.equals(s12Var.f31414a) && z14.m12812k(this.f31415b, s12Var.f31415b) && this.f31416c == s12Var.f31416c && z14.m12812k(this.f31417d, s12Var.f31417d) && this.f31418e == s12Var.f31418e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31418e) + ((this.f31417d.hashCode() + tc5.m10161d(wv8.m11684c(this.f31414a.hashCode() * 31, this.f31415b, 31), 31, this.f31416c)) * 31);
    }

    public final String toString() {
        return "CompletedAttempt(owner=" + this.f31414a + ", variantKey=" + this.f31415b + ", revision=" + this.f31416c + ", response=" + this.f31417d + ", catalogObserved=" + this.f31418e + ")";
    }
}
