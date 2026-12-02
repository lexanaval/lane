package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class te3 {

    /* JADX INFO: renamed from: d */
    public static final k41 f33802d;

    /* JADX INFO: renamed from: e */
    public static final k41 f33803e;

    /* JADX INFO: renamed from: f */
    public static final k41 f33804f;

    /* JADX INFO: renamed from: g */
    public static final k41 f33805g;

    /* JADX INFO: renamed from: h */
    public static final k41 f33806h;

    /* JADX INFO: renamed from: i */
    public static final k41 f33807i;

    /* JADX INFO: renamed from: a */
    public final k41 f33808a;

    /* JADX INFO: renamed from: b */
    public final k41 f33809b;

    /* JADX INFO: renamed from: c */
    public final int f33810c;

    static {
        k41 k41Var = k41.f17258l;
        f33802d = C0769up.m10779s(":");
        f33803e = C0769up.m10779s(":status");
        f33804f = C0769up.m10779s(":method");
        f33805g = C0769up.m10779s(":path");
        f33806h = C0769up.m10779s(":scheme");
        f33807i = C0769up.m10779s(":authority");
    }

    public te3(k41 k41Var, k41 k41Var2) {
        k41Var.getClass();
        k41Var2.getClass();
        this.f33808a = k41Var;
        this.f33809b = k41Var2;
        this.f33810c = k41Var2.mo1486d() + k41Var.mo1486d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te3)) {
            return false;
        }
        te3 te3Var = (te3) obj;
        return z14.m12812k(this.f33808a, te3Var.f33808a) && z14.m12812k(this.f33809b, te3Var.f33809b);
    }

    public final int hashCode() {
        return this.f33809b.hashCode() + (this.f33808a.hashCode() * 31);
    }

    public final String toString() {
        return this.f33808a.m6017r() + ": " + this.f33809b.m6017r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public te3(String str, String str2) {
        this(C0769up.m10779s(str), C0769up.m10779s(str2));
        k41 k41Var = k41.f17258l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public te3(k41 k41Var, String str) {
        this(k41Var, C0769up.m10779s(str));
        k41Var.getClass();
        str.getClass();
        k41 k41Var2 = k41.f17258l;
    }
}
