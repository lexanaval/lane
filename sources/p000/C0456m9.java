package p000;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: m9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0456m9 {

    /* JADX INFO: renamed from: m */
    public static final String f21017m;

    /* JADX INFO: renamed from: n */
    public static final String f21018n;

    /* JADX INFO: renamed from: o */
    public static final String f21019o;

    /* JADX INFO: renamed from: p */
    public static final String f21020p;

    /* JADX INFO: renamed from: q */
    public static final String f21021q;

    /* JADX INFO: renamed from: r */
    public static final String f21022r;

    /* JADX INFO: renamed from: s */
    public static final String f21023s;

    /* JADX INFO: renamed from: t */
    public static final String f21024t;

    /* JADX INFO: renamed from: u */
    public static final String f21025u;

    /* JADX INFO: renamed from: v */
    public static final String f21026v;

    /* JADX INFO: renamed from: w */
    public static final String f21027w;

    /* JADX INFO: renamed from: x */
    public static final String f21028x;

    /* JADX INFO: renamed from: a */
    public final long f21029a;

    /* JADX INFO: renamed from: b */
    public final int f21030b;

    /* JADX INFO: renamed from: c */
    public final int f21031c;

    /* JADX INFO: renamed from: d */
    public final Uri[] f21032d;

    /* JADX INFO: renamed from: e */
    public final s45[] f21033e;

    /* JADX INFO: renamed from: f */
    public final int[] f21034f;

    /* JADX INFO: renamed from: g */
    public final long[] f21035g;

    /* JADX INFO: renamed from: h */
    public final String[] f21036h;

    /* JADX INFO: renamed from: i */
    public final C0493n9[] f21037i;

    /* JADX INFO: renamed from: j */
    public final long f21038j;

    /* JADX INFO: renamed from: k */
    public final boolean f21039k;

    /* JADX INFO: renamed from: l */
    public final boolean f21040l;

    static {
        String str = fh9.f9454a;
        f21017m = "0";
        f21018n = "1";
        f21019o = "2";
        f21020p = "3";
        f21021q = "4";
        f21022r = "5";
        f21023s = "6";
        f21024t = "7";
        f21025u = "8";
        f21026v = "9";
        f21027w = "a";
        f21028x = "b";
    }

    public C0456m9(long j, int i, int i2, int[] iArr, s45[] s45VarArr, long[] jArr, long j2, boolean z, String[] strArr, C0493n9[] c0493n9Arr, boolean z2) {
        Uri uri;
        int i3 = 0;
        du4.m2555o(iArr.length == s45VarArr.length);
        du4.m2555o(iArr.length == c0493n9Arr.length);
        this.f21029a = j;
        this.f21030b = i;
        this.f21031c = i2;
        this.f21034f = iArr;
        this.f21033e = s45VarArr;
        this.f21035g = jArr;
        this.f21038j = j2;
        this.f21039k = z;
        this.f21032d = new Uri[s45VarArr.length];
        while (true) {
            Uri[] uriArr = this.f21032d;
            if (i3 >= uriArr.length) {
                this.f21036h = strArr;
                this.f21037i = c0493n9Arr;
                this.f21040l = z2;
                return;
            }
            s45 s45Var = s45VarArr[i3];
            if (s45Var == null) {
                uri = null;
            } else {
                n45 n45Var = s45Var.f31565b;
                n45Var.getClass();
                uri = n45Var.f23237a;
            }
            uriArr[i3] = uri;
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0456m9.class != obj.getClass()) {
            return false;
        }
        C0456m9 c0456m9 = (C0456m9) obj;
        return this.f21029a == c0456m9.f21029a && this.f21030b == c0456m9.f21030b && this.f21031c == c0456m9.f21031c && Arrays.equals(this.f21033e, c0456m9.f21033e) && Arrays.equals(this.f21034f, c0456m9.f21034f) && Arrays.equals(this.f21035g, c0456m9.f21035g) && this.f21038j == c0456m9.f21038j && this.f21039k == c0456m9.f21039k && Arrays.equals(this.f21036h, c0456m9.f21036h) && Arrays.equals(this.f21037i, c0456m9.f21037i) && this.f21040l == c0456m9.f21040l;
    }

    public final int hashCode() {
        int i = ((this.f21030b * 31) + this.f21031c) * 31;
        long j = this.f21029a;
        int iHashCode = (Arrays.hashCode(this.f21035g) + ((Arrays.hashCode(this.f21034f) + ((Arrays.hashCode(this.f21033e) + ((i + ((int) (j ^ (j >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j2 = this.f21038j;
        return ((Arrays.hashCode(this.f21037i) + ((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f21039k ? 1 : 0)) * 31) + Arrays.hashCode(this.f21036h)) * 31)) * 31) + (this.f21040l ? 1 : 0);
    }
}
