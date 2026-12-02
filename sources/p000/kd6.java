package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kd6 {

    /* JADX INFO: renamed from: a */
    public final t07 f17682a;

    /* JADX INFO: renamed from: b */
    public final long f17683b;

    /* JADX INFO: renamed from: c */
    public final String f17684c;

    /* JADX INFO: renamed from: d */
    public final e19 f17685d;

    public kd6(t07 t07Var, long j, String str, e19 e19Var) {
        str.getClass();
        e19Var.getClass();
        this.f17682a = t07Var;
        this.f17683b = j;
        this.f17684c = str;
        this.f17685d = e19Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd6)) {
            return false;
        }
        kd6 kd6Var = (kd6) obj;
        return this.f17682a.equals(kd6Var.f17682a) && this.f17683b == kd6Var.f17683b && z14.m12812k(this.f17684c, kd6Var.f17684c) && this.f17685d == kd6Var.f17685d;
    }

    public final int hashCode() {
        return this.f17685d.hashCode() + wv8.m11684c(tc5.m10161d(this.f17682a.hashCode() * 31, 31, this.f17683b), this.f17684c, 31);
    }

    public final String toString() {
        return "Target(owner=" + this.f17682a + ", generation=" + this.f17683b + ", trackId=" + this.f17684c + ", effect=" + this.f17685d + ")";
    }
}
