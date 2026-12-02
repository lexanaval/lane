package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zt7 {

    /* JADX INFO: renamed from: a */
    public float f43926a = 0.0f;

    /* JADX INFO: renamed from: b */
    public boolean f43927b = true;

    /* JADX INFO: renamed from: c */
    public z14 f43928c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt7)) {
            return false;
        }
        zt7 zt7Var = (zt7) obj;
        return Float.compare(this.f43926a, zt7Var.f43926a) == 0 && this.f43927b == zt7Var.f43927b && z14.m12812k(this.f43928c, zt7Var.f43928c);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Float.hashCode(this.f43926a) * 31, 31, this.f43927b);
        z14 z14Var = this.f43928c;
        return (iM11683b + (z14Var == null ? 0 : z14Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f43926a + ", fill=" + this.f43927b + ", crossAxisAlignment=" + this.f43928c + ", flowLayoutData=null)";
    }
}
