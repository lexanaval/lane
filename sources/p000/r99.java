package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r99 implements b74 {

    /* JADX INFO: renamed from: a */
    public final r64 f30188a;

    /* JADX INFO: renamed from: b */
    public final List f30189b;

    /* JADX INFO: renamed from: c */
    public final int f30190c;

    public r99(r64 r64Var, List list, int i) {
        r64Var.getClass();
        list.getClass();
        this.f30188a = r64Var;
        this.f30189b = list;
        this.f30190c = i;
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: a */
    public final boolean mo926a() {
        return (this.f30190c & 1) != 0;
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: b */
    public final List mo927b() {
        return this.f30189b;
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: c */
    public final r64 mo928c() {
        return this.f30188a;
    }

    /* JADX INFO: renamed from: d */
    public final String m9216d(boolean z) {
        String name;
        r64 r64Var = this.f30188a;
        p91 p91Var = r64Var instanceof p91 ? (p91) r64Var : null;
        Class clsM59m = p91Var != null ? a25.m59m(p91Var) : null;
        if (clsM59m == null) {
            name = r64Var.toString();
        } else if ((this.f30190c & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsM59m.isArray()) {
            name = (z && clsM59m.isPrimitive()) ? a25.m60n((p91) r64Var).getName() : clsM59m.getName();
        } else if (clsM59m.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsM59m.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsM59m.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsM59m.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsM59m.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsM59m.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsM59m.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsM59m.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return name + (this.f30189b.isEmpty() ? "" : xb1.m12066q0(this.f30189b, ", ", "<", ">", new z59(this), 24)) + (mo926a() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r99)) {
            return false;
        }
        r99 r99Var = (r99) obj;
        return z14.m12812k(this.f30188a, r99Var.f30188a) && z14.m12812k(this.f30189b, r99Var.f30189b) && this.f30190c == r99Var.f30190c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30190c) + wv8.m11682a(this.f30188a.hashCode() * 31, 31, this.f30189b);
    }

    public final String toString() {
        return m9216d(false).concat(" (Kotlin reflection is not available)");
    }
}
