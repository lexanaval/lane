package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hz8 {

    /* JADX INFO: renamed from: h */
    public static final String f13545h;

    /* JADX INFO: renamed from: i */
    public static final String f13546i;

    /* JADX INFO: renamed from: j */
    public static final String f13547j;

    /* JADX INFO: renamed from: k */
    public static final String f13548k;

    /* JADX INFO: renamed from: l */
    public static final String f13549l;

    /* JADX INFO: renamed from: m */
    public static final String f13550m;

    /* JADX INFO: renamed from: n */
    public static final String f13551n;

    /* JADX INFO: renamed from: a */
    public Object f13552a;

    /* JADX INFO: renamed from: b */
    public Object f13553b;

    /* JADX INFO: renamed from: c */
    public int f13554c;

    /* JADX INFO: renamed from: d */
    public long f13555d;

    /* JADX INFO: renamed from: e */
    public long f13556e;

    /* JADX INFO: renamed from: f */
    public boolean f13557f;

    /* JADX INFO: renamed from: g */
    public C0530o9 f13558g = C0530o9.f25002f;

    static {
        String str = fh9.f9454a;
        f13545h = "0";
        f13546i = "1";
        f13547j = "2";
        f13548k = "3";
        f13549l = "4";
        f13550m = "5";
        f13551n = "6";
    }

    /* JADX INFO: renamed from: a */
    public final void m4806a(Object obj, Object obj2, int i, long j, long j2, C0530o9 c0530o9, boolean z) {
        this.f13552a = obj;
        this.f13553b = obj2;
        this.f13554c = i;
        this.f13555d = j;
        this.f13556e = j2;
        this.f13558g = c0530o9;
        this.f13557f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hz8.class.equals(obj.getClass())) {
            hz8 hz8Var = (hz8) obj;
            if (Objects.equals(this.f13552a, hz8Var.f13552a) && Objects.equals(this.f13553b, hz8Var.f13553b) && this.f13554c == hz8Var.f13554c && this.f13555d == hz8Var.f13555d && this.f13556e == hz8Var.f13556e && this.f13557f == hz8Var.f13557f && Objects.equals(this.f13558g, hz8Var.f13558g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f13552a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f13553b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f13554c) * 31;
        long j = this.f13555d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f13556e;
        return this.f13558g.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f13557f ? 1 : 0)) * 31);
    }
}
