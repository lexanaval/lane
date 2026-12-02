package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ac6 {

    /* JADX INFO: renamed from: j */
    public static final String f511j;

    /* JADX INFO: renamed from: k */
    public static final String f512k;

    /* JADX INFO: renamed from: l */
    public static final String f513l;

    /* JADX INFO: renamed from: m */
    public static final String f514m;

    /* JADX INFO: renamed from: n */
    public static final String f515n;

    /* JADX INFO: renamed from: o */
    public static final String f516o;

    /* JADX INFO: renamed from: p */
    public static final String f517p;

    /* JADX INFO: renamed from: a */
    public final Object f518a;

    /* JADX INFO: renamed from: b */
    public final int f519b;

    /* JADX INFO: renamed from: c */
    public final s45 f520c;

    /* JADX INFO: renamed from: d */
    public final Object f521d;

    /* JADX INFO: renamed from: e */
    public final int f522e;

    /* JADX INFO: renamed from: f */
    public final long f523f;

    /* JADX INFO: renamed from: g */
    public final long f524g;

    /* JADX INFO: renamed from: h */
    public final int f525h;

    /* JADX INFO: renamed from: i */
    public final int f526i;

    static {
        String str = fh9.f9454a;
        f511j = "0";
        f512k = "1";
        f513l = "2";
        f514m = "3";
        f515n = "4";
        f516o = "5";
        f517p = "6";
    }

    public ac6(Object obj, int i, s45 s45Var, Object obj2, int i2, long j, long j2, int i3, int i4) {
        du4.m2555o(i >= 0);
        du4.m2555o(i2 >= 0);
        this.f518a = obj;
        this.f519b = i;
        this.f520c = s45Var;
        this.f521d = obj2;
        this.f522e = i2;
        this.f523f = j;
        this.f524g = j2;
        this.f525h = i3;
        this.f526i = i4;
    }

    /* JADX INFO: renamed from: c */
    public static ac6 m228c(int i, Bundle bundle) {
        int iMax = Math.max(0, bundle.getInt(f511j, 0));
        Bundle bundle2 = bundle.getBundle(f512k);
        return new ac6(null, iMax, bundle2 == null ? null : s45.m9583a(i, bundle2), null, Math.max(0, bundle.getInt(f513l, 0)), bundle.getLong(f514m, 0L), bundle.getLong(f515n, 0L), bundle.getInt(f516o, -1), bundle.getInt(f517p, -1));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m229a(ac6 ac6Var) {
        return this.f519b == ac6Var.f519b && this.f522e == ac6Var.f522e && this.f523f == ac6Var.f523f && this.f524g == ac6Var.f524g && this.f525h == ac6Var.f525h && this.f526i == ac6Var.f526i && Objects.equals(this.f520c, ac6Var.f520c);
    }

    /* JADX INFO: renamed from: b */
    public final ac6 m230b(boolean z, boolean z2) {
        long j;
        long j2;
        int i;
        int i2;
        if (z && z2) {
            return this;
        }
        int i3 = z2 ? this.f519b : 0;
        s45 s45Var = z ? this.f520c : null;
        int i4 = z2 ? this.f522e : 0;
        if (z) {
            long j3 = this.f523f;
            long j4 = this.f524g;
            i = this.f525h;
            i2 = this.f526i;
            j2 = j4;
            j = j3;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new ac6(this.f518a, i3, s45Var, this.f521d, i4, j, j2, i, i2);
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m231d(int i) {
        Bundle bundle = new Bundle();
        int i2 = this.f519b;
        if (i < 3 || i2 != 0) {
            bundle.putInt(f511j, i2);
        }
        s45 s45Var = this.f520c;
        if (s45Var != null) {
            bundle.putBundle(f512k, s45Var.m9584b(i, false));
        }
        int i3 = this.f522e;
        if (i < 3 || i3 != 0) {
            bundle.putInt(f513l, i3);
        }
        long j = this.f523f;
        if (i < 3 || j != 0) {
            bundle.putLong(f514m, j);
        }
        long j2 = this.f524g;
        if (i < 3 || j2 != 0) {
            bundle.putLong(f515n, j2);
        }
        int i4 = this.f525h;
        if (i4 != -1) {
            bundle.putInt(f516o, i4);
        }
        int i5 = this.f526i;
        if (i5 != -1) {
            bundle.putInt(f517p, i5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ac6.class == obj.getClass()) {
            ac6 ac6Var = (ac6) obj;
            if (m229a(ac6Var) && Objects.equals(this.f518a, ac6Var.f518a) && Objects.equals(this.f521d, ac6Var.f521d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f518a, Integer.valueOf(this.f519b), this.f520c, this.f521d, Integer.valueOf(this.f522e), Long.valueOf(this.f523f), Long.valueOf(this.f524g), Integer.valueOf(this.f525h), Integer.valueOf(this.f526i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.f519b + ", period=" + this.f522e + ", pos=" + this.f523f;
        int i = this.f525h;
        if (i == -1) {
            return str;
        }
        return str + ", contentPos=" + this.f524g + ", adGroup=" + i + ", ad=" + this.f526i;
    }
}
