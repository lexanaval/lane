package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mg7 {

    /* JADX INFO: renamed from: a */
    public final ig7 f22214a;

    /* JADX INFO: renamed from: b */
    public final String f22215b;

    /* JADX INFO: renamed from: c */
    public final String f22216c;

    /* JADX INFO: renamed from: d */
    public final int f22217d;

    public mg7(ig7 ig7Var, String str, String str2, int i) {
        ig7Var.getClass();
        str.getClass();
        str2.getClass();
        this.f22214a = ig7Var;
        this.f22215b = str;
        this.f22216c = str2;
        this.f22217d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg7)) {
            return false;
        }
        mg7 mg7Var = (mg7) obj;
        return z14.m12812k(this.f22214a, mg7Var.f22214a) && z14.m12812k(this.f22215b, mg7Var.f22215b) && z14.m12812k(this.f22216c, mg7Var.f22216c) && this.f22217d == mg7Var.f22217d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22217d) + wv8.m11684c(wv8.m11684c(this.f22214a.hashCode() * 31, this.f22215b, 31), this.f22216c, 31);
    }

    public final String toString() {
        return "ExposureKey(identity=" + this.f22214a + ", requestId=" + this.f22215b + ", sectionId=" + this.f22216c + ", position=" + this.f22217d + ")";
    }
}
