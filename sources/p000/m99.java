package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m99 {

    /* JADX INFO: renamed from: a */
    public final String f21082a;

    /* JADX INFO: renamed from: b */
    public final List f21083b;

    /* JADX INFO: renamed from: c */
    public final n99 f21084c;

    /* JADX INFO: renamed from: d */
    public final boolean f21085d;

    public m99(String str, List list, n99 n99Var) {
        r99 r99Var = n99Var.f23464b;
        boolean zMo926a = r99Var != null ? r99Var.mo926a() : false;
        str.getClass();
        n99Var.getClass();
        this.f21082a = str;
        this.f21083b = list;
        this.f21084c = n99Var;
        this.f21085d = zMo926a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m99)) {
            return false;
        }
        m99 m99Var = (m99) obj;
        return z14.m12812k(this.f21082a, m99Var.f21082a) && this.f21083b.equals(m99Var.f21083b) && z14.m12812k(this.f21084c, m99Var.f21084c) && this.f21085d == m99Var.f21085d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21085d) + ((this.f21084c.hashCode() + wv8.m11682a(this.f21082a.hashCode() * 31, 31, this.f21083b)) * 31);
    }

    public final String toString() {
        return "TypeData(qualifiedName=" + this.f21082a + ", typeArgs=" + this.f21083b + ", typeInfo=" + this.f21084c + ", isNullable=" + this.f21085d + ')';
    }
}
