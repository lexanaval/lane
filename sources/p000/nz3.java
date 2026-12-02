package p000;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz3 {

    /* JADX INFO: renamed from: e */
    public static final nz3 f24591e = new nz3(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f24592a;

    /* JADX INFO: renamed from: b */
    public final int f24593b;

    /* JADX INFO: renamed from: c */
    public final int f24594c;

    /* JADX INFO: renamed from: d */
    public final int f24595d;

    public nz3(int i, int i2, int i3, int i4) {
        this.f24592a = i;
        this.f24593b = i2;
        this.f24594c = i3;
        this.f24595d = i4;
    }

    /* JADX INFO: renamed from: a */
    public static nz3 m7780a(nz3 nz3Var, nz3 nz3Var2) {
        return m7781b(Math.max(nz3Var.f24592a, nz3Var2.f24592a), Math.max(nz3Var.f24593b, nz3Var2.f24593b), Math.max(nz3Var.f24594c, nz3Var2.f24594c), Math.max(nz3Var.f24595d, nz3Var2.f24595d));
    }

    /* JADX INFO: renamed from: b */
    public static nz3 m7781b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f24591e : new nz3(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static nz3 m7782c(Insets insets) {
        return m7781b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: d */
    public final Insets m7783d() {
        return AbstractC0109cu.m2141i(this.f24592a, this.f24593b, this.f24594c, this.f24595d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nz3.class != obj.getClass()) {
            return false;
        }
        nz3 nz3Var = (nz3) obj;
        return this.f24595d == nz3Var.f24595d && this.f24592a == nz3Var.f24592a && this.f24594c == nz3Var.f24594c && this.f24593b == nz3Var.f24593b;
    }

    public final int hashCode() {
        return (((((this.f24592a * 31) + this.f24593b) * 31) + this.f24594c) * 31) + this.f24595d;
    }

    public final String toString() {
        return "Insets{left=" + this.f24592a + ", top=" + this.f24593b + ", right=" + this.f24594c + ", bottom=" + this.f24595d + '}';
    }
}
