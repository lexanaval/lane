package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jm6 {

    /* JADX INFO: renamed from: a */
    public final List f16441a;

    /* JADX INFO: renamed from: b */
    public final boolean f16442b;

    public jm6(List list, boolean z) {
        this.f16441a = list;
        this.f16442b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm6)) {
            return false;
        }
        jm6 jm6Var = (jm6) obj;
        return this.f16441a.equals(jm6Var.f16441a) && this.f16442b == jm6Var.f16442b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16442b) + (this.f16441a.hashCode() * 31);
    }

    public final String toString() {
        return "Selection(tracks=" + this.f16441a + ", hasMore=" + this.f16442b + ")";
    }
}
