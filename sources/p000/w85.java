package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w85 {

    /* JADX INFO: renamed from: a */
    public final float f38353a;

    /* JADX INFO: renamed from: b */
    public final float f38354b;

    /* JADX INFO: renamed from: c */
    public final float f38355c;

    /* JADX INFO: renamed from: d */
    public final float f38356d;

    /* JADX INFO: renamed from: e */
    public final float f38357e;

    public w85(float f, float f2, float f3, float f4, float f5) {
        this.f38353a = f;
        this.f38354b = f2;
        this.f38355c = f3;
        this.f38356d = f4;
        this.f38357e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w85)) {
            return false;
        }
        w85 w85Var = (w85) obj;
        return Float.compare(this.f38353a, w85Var.f38353a) == 0 && Float.compare(this.f38354b, w85Var.f38354b) == 0 && Float.compare(this.f38355c, w85Var.f38355c) == 0 && Float.compare(this.f38356d, w85Var.f38356d) == 0 && Float.compare(this.f38357e, w85Var.f38357e) == 0;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.f38357e) + ml1.m7213a(this.f38356d, (((Float.hashCode(this.f38355c) + ml1.m7213a(this.f38354b, Float.hashCode(this.f38353a) * 31, 31)) * 31) + 1125122048) * 31, 31)) * 31) + 1125515264;
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("MemorialOrbitGeometry(width=", this.f38353a, ", height=", this.f38354b, ", cardWidth=");
        ml1.m7234v(sbM7227o, this.f38355c, ", cardHeight=144.0, portraitSize=", this.f38356d, ", radiusX=");
        sbM7227o.append(this.f38357e);
        sbM7227o.append(", radiusY=150.0)");
        return sbM7227o.toString();
    }
}
