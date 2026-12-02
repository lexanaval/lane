package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eg3 {

    /* JADX INFO: renamed from: a */
    public final List f7638a;

    /* JADX INFO: renamed from: b */
    public final Set f7639b;

    /* JADX INFO: renamed from: c */
    public final boolean f7640c;

    public eg3(List list, Set set, boolean z) {
        list.getClass();
        this.f7638a = list;
        this.f7639b = set;
        this.f7640c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg3)) {
            return false;
        }
        eg3 eg3Var = (eg3) obj;
        return z14.m12812k(this.f7638a, eg3Var.f7638a) && this.f7639b.equals(eg3Var.f7639b) && this.f7640c == eg3Var.f7640c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7640c) + ov6.m8175c(this.f7639b, this.f7638a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeArtworkPrefetchWindow(sections=");
        sb.append(this.f7638a);
        sb.append(", visibleIndices=");
        sb.append(this.f7639b);
        sb.append(", hasLayout=");
        return tc5.m10174q(sb, this.f7640c, ")");
    }
}
