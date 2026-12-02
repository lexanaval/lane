package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oc6 {

    /* JADX INFO: renamed from: a */
    public final List f25217a;

    /* JADX INFO: renamed from: b */
    public final int f25218b;

    /* JADX INFO: renamed from: c */
    public final boolean f25219c;

    public oc6(int i, List list, boolean z) {
        list.getClass();
        this.f25217a = list;
        this.f25218b = i;
        this.f25219c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc6)) {
            return false;
        }
        oc6 oc6Var = (oc6) obj;
        return z14.m12812k(this.f25217a, oc6Var.f25217a) && this.f25218b == oc6Var.f25218b && this.f25219c == oc6Var.f25219c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25219c) + tc5.m10160c(this.f25218b, this.f25217a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerArtworkQueueProjection(queue=");
        sb.append(this.f25217a);
        sb.append(", currentIndex=");
        sb.append(this.f25218b);
        sb.append(", repeatsQueue=");
        return tc5.m10174q(sb, this.f25219c, ")");
    }
}
