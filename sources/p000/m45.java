package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m45 {

    /* JADX INFO: renamed from: f */
    public static final m45 f20843f = new m45(new l45());

    /* JADX INFO: renamed from: g */
    public static final String f20844g;

    /* JADX INFO: renamed from: h */
    public static final String f20845h;

    /* JADX INFO: renamed from: i */
    public static final String f20846i;

    /* JADX INFO: renamed from: j */
    public static final String f20847j;

    /* JADX INFO: renamed from: k */
    public static final String f20848k;

    /* JADX INFO: renamed from: a */
    public final long f20849a;

    /* JADX INFO: renamed from: b */
    public final long f20850b;

    /* JADX INFO: renamed from: c */
    public final long f20851c;

    /* JADX INFO: renamed from: d */
    public final float f20852d;

    /* JADX INFO: renamed from: e */
    public final float f20853e;

    static {
        String str = fh9.f9454a;
        f20844g = "0";
        f20845h = "1";
        f20846i = "2";
        f20847j = "3";
        f20848k = "4";
    }

    public m45(l45 l45Var) {
        long j = l45Var.f19116a;
        long j2 = l45Var.f19117b;
        long j3 = l45Var.f19118c;
        float f = l45Var.f19119d;
        float f2 = l45Var.f19120e;
        this.f20849a = j;
        this.f20850b = j2;
        this.f20851c = j3;
        this.f20852d = f;
        this.f20853e = f2;
    }

    /* JADX INFO: renamed from: a */
    public static m45 m7104a(Bundle bundle) {
        l45 l45Var = new l45();
        m45 m45Var = f20843f;
        l45Var.f19116a = bundle.getLong(f20844g, m45Var.f20849a);
        l45Var.f19117b = bundle.getLong(f20845h, m45Var.f20850b);
        l45Var.f19118c = bundle.getLong(f20846i, m45Var.f20851c);
        l45Var.f19119d = bundle.getFloat(f20847j, m45Var.f20852d);
        l45Var.f19120e = bundle.getFloat(f20848k, m45Var.f20853e);
        return new m45(l45Var);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m7105b() {
        Bundle bundle = new Bundle();
        m45 m45Var = f20843f;
        long j = m45Var.f20849a;
        long j2 = this.f20849a;
        if (j2 != j) {
            bundle.putLong(f20844g, j2);
        }
        long j3 = m45Var.f20850b;
        long j4 = this.f20850b;
        if (j4 != j3) {
            bundle.putLong(f20845h, j4);
        }
        long j5 = m45Var.f20851c;
        long j6 = this.f20851c;
        if (j6 != j5) {
            bundle.putLong(f20846i, j6);
        }
        float f = m45Var.f20852d;
        float f2 = this.f20852d;
        if (f2 != f) {
            bundle.putFloat(f20847j, f2);
        }
        float f3 = m45Var.f20853e;
        float f4 = this.f20853e;
        if (f4 != f3) {
            bundle.putFloat(f20848k, f4);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m45)) {
            return false;
        }
        m45 m45Var = (m45) obj;
        return this.f20849a == m45Var.f20849a && this.f20850b == m45Var.f20850b && this.f20851c == m45Var.f20851c && this.f20852d == m45Var.f20852d && this.f20853e == m45Var.f20853e;
    }

    public final int hashCode() {
        long j = this.f20849a;
        long j2 = this.f20850b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f20851c;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        float f = this.f20852d;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.f20853e;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}
