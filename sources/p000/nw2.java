package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nw2 {

    /* JADX INFO: renamed from: a */
    public final float f24476a;

    /* JADX INFO: renamed from: b */
    public final float f24477b;

    /* JADX INFO: renamed from: c */
    public final byte f24478c;

    /* JADX INFO: renamed from: d */
    public final float f24479d;

    /* JADX INFO: renamed from: e */
    public final float f24480e;

    /* JADX WARN: Multi-variable type inference failed */
    public nw2(float f, float f2, float f3, float f4, int i) {
        this.f24476a = f;
        this.f24477b = f2;
        this.f24478c = i;
        this.f24479d = f3;
        this.f24480e = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw2)) {
            return false;
        }
        nw2 nw2Var = (nw2) obj;
        return Float.compare(this.f24476a, nw2Var.f24476a) == 0 && Float.compare(this.f24477b, nw2Var.f24477b) == 0 && this.f24478c == nw2Var.f24478c && Float.compare(this.f24479d, nw2Var.f24479d) == 0 && Float.compare(this.f24480e, nw2Var.f24480e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24480e) + ml1.m7213a(this.f24479d, tc5.m10160c(this.f24478c, ml1.m7213a(this.f24477b, Float.hashCode(this.f24476a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("Flake(x=", this.f24476a, ", y=", this.f24477b, ", depth=");
        sbM7227o.append((int) this.f24478c);
        sbM7227o.append(", phase=");
        sbM7227o.append(this.f24479d);
        sbM7227o.append(", scale=");
        sbM7227o.append(this.f24480e);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
