package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gp8 {

    /* JADX INFO: renamed from: a */
    public final na4 f11608a;

    /* JADX INFO: renamed from: b */
    public final float f11609b;

    public gp8(na4 na4Var, float f) {
        this.f11608a = na4Var;
        this.f11609b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp8)) {
            return false;
        }
        gp8 gp8Var = (gp8) obj;
        return this.f11608a.equals(gp8Var.f11608a) && Float.compare(this.f11609b, gp8Var.f11609b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11609b) + (this.f11608a.hashCode() * 31);
    }

    public final String toString() {
        return "Swatch(color=" + this.f11608a + ", area=" + this.f11609b + ")";
    }
}
