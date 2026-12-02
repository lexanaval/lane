package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h17 {

    /* JADX INFO: renamed from: a */
    public final List f12050a;

    /* JADX INFO: renamed from: b */
    public final List f12051b;

    public h17(List list, List list2) {
        this.f12050a = list;
        this.f12051b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h17)) {
            return false;
        }
        h17 h17Var = (h17) obj;
        return this.f12050a.equals(h17Var.f12050a) && this.f12051b.equals(h17Var.f12051b);
    }

    public final int hashCode() {
        return this.f12051b.hashCode() + (this.f12050a.hashCode() * 31);
    }

    public final String toString() {
        return "PresenceInterests(watchLaneIds=" + this.f12050a + ", friendLaneIds=" + this.f12051b + ")";
    }
}
