package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cl6 {

    /* JADX INFO: renamed from: a */
    public final jk4 f4617a;

    /* JADX INFO: renamed from: b */
    public final kx5 f4618b;

    /* JADX INFO: renamed from: c */
    public final Long f4619c;

    /* JADX INFO: renamed from: d */
    public final boolean f4620d;

    /* JADX INFO: renamed from: e */
    public final Set f4621e;

    /* JADX INFO: renamed from: f */
    public final List f4622f;

    /* JADX INFO: renamed from: g */
    public final boolean f4623g;

    static {
        i39 i39Var = j39.Companion;
        jx5 jx5Var = kx5.Companion;
        ik4 ik4Var = jk4.Companion;
    }

    public cl6(jk4 jk4Var, kx5 kx5Var, Long l, boolean z, Set set, List list, boolean z2) {
        jk4Var.getClass();
        kx5Var.getClass();
        set.getClass();
        list.getClass();
        this.f4617a = jk4Var;
        this.f4618b = kx5Var;
        this.f4619c = l;
        this.f4620d = z;
        this.f4621e = set;
        this.f4622f = list;
        this.f4623g = z2;
    }

    /* JADX INFO: renamed from: a */
    public final List m1814a() {
        boolean z = this.f4620d;
        kx5 kx5Var = this.f4618b;
        if (!z) {
            return kx5Var.f18780a;
        }
        List list = kx5Var.f18780a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.f4621e.contains(lq4.m6950j((j39) obj))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl6)) {
            return false;
        }
        cl6 cl6Var = (cl6) obj;
        return z14.m12812k(this.f4617a, cl6Var.f4617a) && z14.m12812k(this.f4618b, cl6Var.f4618b) && z14.m12812k(this.f4619c, cl6Var.f4619c) && this.f4620d == cl6Var.f4620d && z14.m12812k(this.f4621e, cl6Var.f4621e) && z14.m12812k(this.f4622f, cl6Var.f4622f) && this.f4623g == cl6Var.f4623g;
    }

    public final int hashCode() {
        int iHashCode = (this.f4618b.hashCode() + (this.f4617a.hashCode() * 31)) * 31;
        Long l = this.f4619c;
        return Boolean.hashCode(this.f4623g) + wv8.m11682a(ov6.m8175c(this.f4621e, wv8.m11683b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f4620d), 31), 31, this.f4622f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistLoad(collection=");
        sb.append(this.f4617a);
        sb.append(", tracks=");
        sb.append(this.f4618b);
        sb.append(", totalDurationSeconds=");
        sb.append(this.f4619c);
        sb.append(", isOffline=");
        sb.append(this.f4620d);
        sb.append(", downloadedKeys=");
        sb.append(this.f4621e);
        sb.append(", knownOfflineTracks=");
        sb.append(this.f4622f);
        sb.append(", metadataFromCache=");
        return tc5.m10174q(sb, this.f4623g, ")");
    }

    public /* synthetic */ cl6(jk4 jk4Var, kx5 kx5Var, Long l, boolean z, int i) {
        this(jk4Var, kx5Var, (i & 4) != 0 ? null : l, false, co2.f4694i, wn2.f38991i, (i & 64) != 0 ? false : z);
    }
}
