package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a79 {

    /* JADX INFO: renamed from: f */
    public static final String f316f;

    /* JADX INFO: renamed from: g */
    public static final String f317g;

    /* JADX INFO: renamed from: h */
    public static final String f318h;

    /* JADX INFO: renamed from: i */
    public static final String f319i;

    /* JADX INFO: renamed from: a */
    public final int f320a;

    /* JADX INFO: renamed from: b */
    public final v39 f321b;

    /* JADX INFO: renamed from: c */
    public final boolean f322c;

    /* JADX INFO: renamed from: d */
    public final int[] f323d;

    /* JADX INFO: renamed from: e */
    public final boolean[] f324e;

    static {
        String str = fh9.f9454a;
        f316f = "0";
        f317g = "1";
        f318h = "3";
        f319i = "4";
    }

    public a79(v39 v39Var, boolean z, int[] iArr, boolean[] zArr) {
        int i = v39Var.f36510a;
        this.f320a = i;
        boolean z2 = false;
        du4.m2555o(i == iArr.length && i == zArr.length);
        this.f321b = v39Var;
        if (z && i > 1) {
            z2 = true;
        }
        this.f322c = z2;
        this.f323d = (int[]) iArr.clone();
        this.f324e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a79.class != obj.getClass()) {
            return false;
        }
        a79 a79Var = (a79) obj;
        return this.f322c == a79Var.f322c && this.f321b.equals(a79Var.f321b) && Arrays.equals(this.f323d, a79Var.f323d) && Arrays.equals(this.f324e, a79Var.f324e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f324e) + ((Arrays.hashCode(this.f323d) + (((this.f321b.hashCode() * 31) + (this.f322c ? 1 : 0)) * 31)) * 31);
    }
}
