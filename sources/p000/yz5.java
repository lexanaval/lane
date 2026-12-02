package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f42542c;

    /* JADX INFO: renamed from: d */
    public final float f42543d;

    /* JADX INFO: renamed from: e */
    public final float f42544e;

    /* JADX INFO: renamed from: f */
    public final float f42545f;

    public yz5(float f, float f2, float f3, float f4) {
        super(2);
        this.f42542c = f;
        this.f42543d = f2;
        this.f42544e = f3;
        this.f42545f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz5)) {
            return false;
        }
        yz5 yz5Var = (yz5) obj;
        return Float.compare(this.f42542c, yz5Var.f42542c) == 0 && Float.compare(this.f42543d, yz5Var.f42543d) == 0 && Float.compare(this.f42544e, yz5Var.f42544e) == 0 && Float.compare(this.f42545f, yz5Var.f42545f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42545f) + ml1.m7213a(this.f42544e, ml1.m7213a(this.f42543d, Float.hashCode(this.f42542c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("RelativeReflectiveCurveTo(dx1=", this.f42542c, ", dy1=", this.f42543d, ", dx2=");
        sbM7227o.append(this.f42544e);
        sbM7227o.append(", dy2=");
        sbM7227o.append(this.f42545f);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
