package p000;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz8 {

    /* JADX INFO: renamed from: A */
    public static final String f17061A;

    /* JADX INFO: renamed from: B */
    public static final String f17062B;

    /* JADX INFO: renamed from: C */
    public static final String f17063C;

    /* JADX INFO: renamed from: D */
    public static final String f17064D;

    /* JADX INFO: renamed from: o */
    public static final Object f17065o = new Object();

    /* JADX INFO: renamed from: p */
    public static final s45 f17066p;

    /* JADX INFO: renamed from: q */
    public static final String f17067q;

    /* JADX INFO: renamed from: r */
    public static final String f17068r;

    /* JADX INFO: renamed from: s */
    public static final String f17069s;

    /* JADX INFO: renamed from: t */
    public static final String f17070t;

    /* JADX INFO: renamed from: u */
    public static final String f17071u;

    /* JADX INFO: renamed from: v */
    public static final String f17072v;

    /* JADX INFO: renamed from: w */
    public static final String f17073w;

    /* JADX INFO: renamed from: x */
    public static final String f17074x;

    /* JADX INFO: renamed from: y */
    public static final String f17075y;

    /* JADX INFO: renamed from: z */
    public static final String f17076z;

    /* JADX INFO: renamed from: a */
    public Object f17077a = f17065o;

    /* JADX INFO: renamed from: b */
    public s45 f17078b = f17066p;

    /* JADX INFO: renamed from: c */
    public long f17079c;

    /* JADX INFO: renamed from: d */
    public long f17080d;

    /* JADX INFO: renamed from: e */
    public long f17081e;

    /* JADX INFO: renamed from: f */
    public boolean f17082f;

    /* JADX INFO: renamed from: g */
    public boolean f17083g;

    /* JADX INFO: renamed from: h */
    public m45 f17084h;

    /* JADX INFO: renamed from: i */
    public boolean f17085i;

    /* JADX INFO: renamed from: j */
    public long f17086j;

    /* JADX INFO: renamed from: k */
    public long f17087k;

    /* JADX INFO: renamed from: l */
    public int f17088l;

    /* JADX INFO: renamed from: m */
    public int f17089m;

    /* JADX INFO: renamed from: n */
    public long f17090n;

    static {
        xg1 xg1Var = new xg1();
        xg1Var.f40263j = "androidx.media3.common.Timeline";
        xg1Var.f40264k = Uri.EMPTY;
        f17066p = xg1Var.m12129h();
        f17067q = "1";
        f17068r = "2";
        f17069s = "3";
        f17070t = "4";
        f17071u = "5";
        f17072v = "6";
        f17073w = "7";
        f17074x = "8";
        f17075y = "9";
        f17076z = "a";
        f17061A = "b";
        f17062B = "c";
        f17063C = "d";
        f17064D = "e";
    }

    /* JADX INFO: renamed from: a */
    public final void m5908a(Object obj, s45 s45Var, long j, long j2, long j3, boolean z, boolean z2, m45 m45Var, long j4, long j5, int i, int i2, long j6) {
        this.f17077a = obj;
        if (s45Var == null) {
            s45Var = f17066p;
        }
        this.f17078b = s45Var;
        this.f17079c = j;
        this.f17080d = j2;
        this.f17081e = j3;
        this.f17082f = z;
        this.f17083g = z2;
        this.f17084h = m45Var;
        this.f17086j = j4;
        this.f17087k = j5;
        this.f17088l = i;
        this.f17089m = i2;
        this.f17090n = j6;
        this.f17085i = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !jz8.class.equals(obj.getClass())) {
            return false;
        }
        jz8 jz8Var = (jz8) obj;
        return Objects.equals(this.f17077a, jz8Var.f17077a) && Objects.equals(this.f17078b, jz8Var.f17078b) && Objects.equals(this.f17084h, jz8Var.f17084h) && this.f17079c == jz8Var.f17079c && this.f17080d == jz8Var.f17080d && this.f17081e == jz8Var.f17081e && this.f17082f == jz8Var.f17082f && this.f17083g == jz8Var.f17083g && this.f17085i == jz8Var.f17085i && this.f17086j == jz8Var.f17086j && this.f17087k == jz8Var.f17087k && this.f17088l == jz8Var.f17088l && this.f17089m == jz8Var.f17089m && this.f17090n == jz8Var.f17090n;
    }

    public final int hashCode() {
        int iHashCode = (this.f17078b.hashCode() + ((this.f17077a.hashCode() + 217) * 31)) * 961;
        m45 m45Var = this.f17084h;
        int iHashCode2 = m45Var == null ? 0 : m45Var.hashCode();
        long j = this.f17079c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f17080d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f17081e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f17082f ? 1 : 0)) * 31) + (this.f17083g ? 1 : 0)) * 31) + (this.f17085i ? 1 : 0)) * 31;
        long j4 = this.f17086j;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f17087k;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f17088l) * 31) + this.f17089m) * 31;
        long j6 = this.f17090n;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
