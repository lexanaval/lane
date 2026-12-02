package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z47 {

    /* JADX INFO: renamed from: a */
    public final List f42859a;

    /* JADX INFO: renamed from: b */
    public final float f42860b;

    /* JADX INFO: renamed from: c */
    public final float f42861c;

    /* JADX INFO: renamed from: d */
    public final float f42862d;

    /* JADX INFO: renamed from: e */
    public final float f42863e;

    /* JADX INFO: renamed from: f */
    public final float f42864f;

    /* JADX INFO: renamed from: g */
    public final float f42865g;

    public z47(List list, float f, float f2, float f3, float f4, float f5, float f6) {
        this.f42859a = list;
        this.f42860b = f;
        this.f42861c = f2;
        this.f42862d = f3;
        this.f42863e = f4;
        this.f42864f = f5;
        this.f42865g = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z47)) {
            return false;
        }
        z47 z47Var = (z47) obj;
        return this.f42859a.equals(z47Var.f42859a) && Float.compare(this.f42860b, z47Var.f42860b) == 0 && Float.compare(this.f42861c, z47Var.f42861c) == 0 && Float.compare(this.f42862d, z47Var.f42862d) == 0 && Float.compare(this.f42863e, z47Var.f42863e) == 0 && Float.compare(this.f42864f, z47Var.f42864f) == 0 && Float.compare(this.f42865g, z47Var.f42865g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42865g) + ml1.m7213a(this.f42864f, ml1.m7213a(this.f42863e, ml1.m7213a(this.f42862d, ml1.m7213a(this.f42861c, ml1.m7213a(this.f42860b, this.f42859a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Profile(swatches=");
        sb.append(this.f42859a);
        sb.append(", mean=");
        sb.append(this.f42860b);
        sb.append(", low=");
        ml1.m7234v(sb, this.f42861c, ", high=", this.f42862d, ", black=");
        ml1.m7234v(sb, this.f42863e, ", white=", this.f42864f, ", chroma=");
        sb.append(this.f42865g);
        sb.append(")");
        return sb.toString();
    }
}
