package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class va6 {

    /* JADX INFO: renamed from: a */
    public final Object f36807a;

    /* JADX INFO: renamed from: b */
    public final List f36808b;

    public va6(Object obj, List list) {
        this.f36807a = obj;
        this.f36808b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va6)) {
            return false;
        }
        va6 va6Var = (va6) obj;
        return z14.m12812k(this.f36807a, va6Var.f36807a) && this.f36808b.equals(va6Var.f36808b);
    }

    public final int hashCode() {
        Object obj = this.f36807a;
        return this.f36808b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "Request(owner=" + this.f36807a + ", trackIds=" + this.f36808b + ")";
    }
}
