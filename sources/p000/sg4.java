package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sg4 {

    /* JADX INFO: renamed from: a */
    public final int f32240a;

    /* JADX INFO: renamed from: b */
    public final int f32241b;

    public sg4(int i, int i2) {
        this.f32240a = i;
        this.f32241b = i2;
        if (!(i >= 0)) {
            vy3.m11157a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        vy3.m11157a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg4)) {
            return false;
        }
        sg4 sg4Var = (sg4) obj;
        return this.f32240a == sg4Var.f32240a && this.f32241b == sg4Var.f32241b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32241b) + (Integer.hashCode(this.f32240a) * 31);
    }

    public final String toString() {
        return tc5.m10169l("Interval(start=", this.f32240a, ", end=", this.f32241b, ")");
    }
}
