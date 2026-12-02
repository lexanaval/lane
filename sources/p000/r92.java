package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r92 {

    /* JADX INFO: renamed from: a */
    public final String f30165a;

    /* JADX INFO: renamed from: b */
    public final int f30166b;

    /* JADX INFO: renamed from: c */
    public final int f30167c;

    public r92(int i, String str, int i2) {
        this.f30165a = str;
        this.f30166b = i;
        this.f30167c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r92)) {
            return false;
        }
        r92 r92Var = (r92) obj;
        return this.f30165a.equals(r92Var.f30165a) && this.f30166b == r92Var.f30166b && this.f30167c == r92Var.f30167c;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f30166b);
        Integer numValueOf2 = Integer.valueOf(this.f30167c);
        Float fValueOf = Float.valueOf(1.0f);
        return Objects.hash(this.f30165a, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
        sb.append(Integer.valueOf(this.f30165a.hashCode()));
        sb.append(" displayWidth=");
        sb.append(this.f30166b);
        sb.append(" displayHeight=");
        return tc5.m10171n(sb, this.f30167c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}");
    }
}
