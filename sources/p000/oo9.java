package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo9 {

    /* JADX INFO: renamed from: a */
    public final float f26020a;

    /* JADX INFO: renamed from: b */
    public final float f26021b;

    /* JADX INFO: renamed from: c */
    public final float f26022c;

    /* JADX INFO: renamed from: d */
    public final float f26023d;

    /* JADX INFO: renamed from: e */
    public final float f26024e;

    /* JADX INFO: renamed from: f */
    public final float f26025f;

    /* JADX INFO: renamed from: g */
    public final float f26026g;

    public oo9(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f26020a = f;
        this.f26021b = f2;
        this.f26022c = f3;
        this.f26023d = f4;
        this.f26024e = f5;
        this.f26025f = f6;
        this.f26026g = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo9)) {
            return false;
        }
        oo9 oo9Var = (oo9) obj;
        return Float.compare(this.f26020a, oo9Var.f26020a) == 0 && Float.compare(this.f26021b, oo9Var.f26021b) == 0 && Float.compare(this.f26022c, oo9Var.f26022c) == 0 && Float.compare(this.f26023d, oo9Var.f26023d) == 0 && Float.compare(this.f26024e, oo9Var.f26024e) == 0 && Float.compare(this.f26025f, oo9Var.f26025f) == 0 && Float.compare(this.f26026g, oo9Var.f26026g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26026g) + ml1.m7213a(this.f26025f, ml1.m7213a(this.f26024e, ml1.m7213a(this.f26023d, ml1.m7213a(this.f26022c, ml1.m7213a(this.f26021b, Float.hashCode(this.f26020a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("Path(centerX=", this.f26020a, ", baseY=", this.f26021b, ", topY=");
        ml1.m7234v(sbM7227o, this.f26022c, ", sway=", this.f26023d, ", phase=");
        ml1.m7234v(sbM7227o, this.f26024e, ", oscillations=", this.f26025f, ", durationMillis=");
        sbM7227o.append(this.f26026g);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
