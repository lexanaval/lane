package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f28153c;

    /* JADX INFO: renamed from: d */
    public final float f28154d;

    /* JADX INFO: renamed from: e */
    public final float f28155e;

    /* JADX INFO: renamed from: f */
    public final float f28156f;

    public pz5(float f, float f2, float f3, float f4) {
        super(1);
        this.f28153c = f;
        this.f28154d = f2;
        this.f28155e = f3;
        this.f28156f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz5)) {
            return false;
        }
        pz5 pz5Var = (pz5) obj;
        return Float.compare(this.f28153c, pz5Var.f28153c) == 0 && Float.compare(this.f28154d, pz5Var.f28154d) == 0 && Float.compare(this.f28155e, pz5Var.f28155e) == 0 && Float.compare(this.f28156f, pz5Var.f28156f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28156f) + ml1.m7213a(this.f28155e, ml1.m7213a(this.f28154d, Float.hashCode(this.f28153c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("QuadTo(x1=", this.f28153c, ", y1=", this.f28154d, ", x2=");
        sbM7227o.append(this.f28155e);
        sbM7227o.append(", y2=");
        sbM7227o.append(this.f28156f);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
