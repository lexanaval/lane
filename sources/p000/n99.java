package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n99 {

    /* JADX INFO: renamed from: a */
    public final p91 f23463a;

    /* JADX INFO: renamed from: b */
    public final r99 f23464b;

    public n99(p91 p91Var, r99 r99Var) {
        this.f23463a = p91Var;
        this.f23464b = r99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n99)) {
            return false;
        }
        r99 r99Var = this.f23464b;
        if (r99Var == null) {
            n99 n99Var = (n99) obj;
            if (n99Var.f23464b == null) {
                return this.f23463a.equals(n99Var.f23463a);
            }
        }
        return z14.m12812k(r99Var, ((n99) obj).f23464b);
    }

    public final int hashCode() {
        r99 r99Var = this.f23464b;
        return r99Var != null ? r99Var.hashCode() : this.f23463a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.f23464b;
        if (obj == null) {
            obj = this.f23463a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
