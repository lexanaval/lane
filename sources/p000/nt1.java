package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class nt1 {

    /* JADX INFO: renamed from: a */
    public final float[] f24338a;

    public nt1(float[] fArr) {
        this.f24338a = fArr;
        if (fArr.length == 8) {
            return;
        }
        fr2.m3618q("Points array size should be 8");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final float m7703a() {
        return this.f24338a[6];
    }

    /* JADX INFO: renamed from: b */
    public final float m7704b() {
        return this.f24338a[7];
    }

    /* JADX INFO: renamed from: c */
    public final zd5 m7705c(et6 et6Var) {
        float[] fArr = new float[8];
        zd5 zd5Var = new zd5(fArr);
        r00.m9119x(0, 14, this.f24338a, fArr);
        zd5Var.m12919e(et6Var, 0);
        zd5Var.m12919e(et6Var, 2);
        zd5Var.m12919e(et6Var, 4);
        zd5Var.m12919e(et6Var, 6);
        return zd5Var;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7706d() {
        float[] fArr = this.f24338a;
        return Math.abs(fArr[0] - m7703a()) < 1.0E-4f && Math.abs(fArr[1] - m7704b()) < 1.0E-4f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt1)) {
            return false;
        }
        return Arrays.equals(this.f24338a, ((nt1) obj).f24338a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f24338a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("anchor0: (");
        float[] fArr = this.f24338a;
        sb.append(fArr[0]);
        sb.append(", ");
        sb.append(fArr[1]);
        sb.append(") control0: (");
        sb.append(fArr[2]);
        sb.append(", ");
        sb.append(fArr[3]);
        sb.append("), control1: (");
        sb.append(fArr[4]);
        sb.append(", ");
        sb.append(fArr[5]);
        sb.append("), anchor1: (");
        sb.append(m7703a());
        sb.append(", ");
        sb.append(m7704b());
        sb.append(')');
        return sb.toString();
    }
}
