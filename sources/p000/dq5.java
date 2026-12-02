package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dq5 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f6512a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f6513b;

    public dq5(ArrayList arrayList, ArrayList arrayList2) {
        this.f6512a = arrayList;
        this.f6513b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq5)) {
            return false;
        }
        dq5 dq5Var = (dq5) obj;
        return this.f6512a.equals(dq5Var.f6512a) && this.f6513b.equals(dq5Var.f6513b);
    }

    public final int hashCode() {
        return this.f6513b.hashCode() + (this.f6512a.hashCode() * 31);
    }

    public final String toString() {
        return "OfflineMusicSnapshot(tracks=" + this.f6512a + ", collections=" + this.f6513b + ")";
    }
}
