package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uj6 {

    /* JADX INFO: renamed from: s */
    public static final int f35779s;

    /* JADX INFO: renamed from: a */
    public final boolean f35780a;

    /* JADX INFO: renamed from: b */
    public final jk4 f35781b;

    /* JADX INFO: renamed from: c */
    public final List f35782c;

    /* JADX INFO: renamed from: d */
    public final Set f35783d;

    /* JADX INFO: renamed from: e */
    public final Set f35784e;

    /* JADX INFO: renamed from: f */
    public final boolean f35785f;

    /* JADX INFO: renamed from: g */
    public final boolean f35786g;

    /* JADX INFO: renamed from: h */
    public final int f35787h;

    /* JADX INFO: renamed from: i */
    public final int f35788i;

    /* JADX INFO: renamed from: j */
    public final j39 f35789j;

    /* JADX INFO: renamed from: k */
    public final long f35790k;

    /* JADX INFO: renamed from: l */
    public final long f35791l;

    /* JADX INFO: renamed from: m */
    public final long f35792m;

    /* JADX INFO: renamed from: n */
    public final String f35793n;

    /* JADX INFO: renamed from: o */
    public final boolean f35794o;

    /* JADX INFO: renamed from: p */
    public final hj6 f35795p;

    /* JADX INFO: renamed from: q */
    public final za4 f35796q;

    /* JADX INFO: renamed from: r */
    public final LinkedHashSet f35797r;

    static {
        ya4 ya4Var = za4.Companion;
        f35779s = j39.f15649n | jk4.f16349r;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ uj6(jk4 jk4Var, hj6 hj6Var, za4 za4Var, int i) {
        boolean z = (i & 1) == 0;
        jk4 jk4Var2 = (i & 2) != 0 ? null : jk4Var;
        boolean z2 = (i & 32) == 0;
        hj6 hj6Var2 = (i & 32768) != 0 ? hj6.f12914i : hj6Var;
        za4 za4Var2 = (i & 65536) != 0 ? null : za4Var;
        wn2 wn2Var = wn2.f38991i;
        co2 co2Var = co2.f4694i;
        this(z, jk4Var2, wn2Var, co2Var, co2Var, z2, false, 0, 0, null, 0L, 0L, 0L, null, false, hj6Var2, za4Var2, null);
    }

    /* JADX INFO: renamed from: a */
    public static uj6 m10725a(uj6 uj6Var, boolean z, jk4 jk4Var, ArrayList arrayList, Set set, LinkedHashSet linkedHashSet, boolean z2, int i, int i2, j39 j39Var, long j, long j2, long j3, String str, boolean z3, hj6 hj6Var, LinkedHashSet linkedHashSet2, int i3) {
        boolean z4 = (i3 & 1) != 0 ? uj6Var.f35780a : z;
        jk4 jk4Var2 = (i3 & 2) != 0 ? uj6Var.f35781b : jk4Var;
        List list = (i3 & 4) != 0 ? uj6Var.f35782c : arrayList;
        Set set2 = (i3 & 8) != 0 ? uj6Var.f35783d : set;
        Set set3 = (i3 & 16) != 0 ? uj6Var.f35784e : linkedHashSet;
        boolean z5 = (i3 & 32) != 0 ? uj6Var.f35785f : false;
        boolean z6 = (i3 & 64) != 0 ? uj6Var.f35786g : z2;
        int i4 = (i3 & 128) != 0 ? uj6Var.f35787h : i;
        int i5 = (i3 & 256) != 0 ? uj6Var.f35788i : i2;
        j39 j39Var2 = (i3 & 512) != 0 ? uj6Var.f35789j : j39Var;
        long j4 = (i3 & 1024) != 0 ? uj6Var.f35790k : j;
        long j5 = (i3 & 2048) != 0 ? uj6Var.f35791l : j2;
        long j6 = (i3 & 4096) != 0 ? uj6Var.f35792m : j3;
        String str2 = (i3 & 8192) != 0 ? uj6Var.f35793n : str;
        boolean z7 = (i3 & 16384) != 0 ? uj6Var.f35794o : z3;
        hj6 hj6Var2 = (32768 & i3) != 0 ? uj6Var.f35795p : hj6Var;
        za4 za4Var = uj6Var.f35796q;
        LinkedHashSet linkedHashSet3 = (i3 & 131072) != 0 ? uj6Var.f35797r : linkedHashSet2;
        uj6Var.getClass();
        list.getClass();
        set2.getClass();
        set3.getClass();
        hj6Var2.getClass();
        return new uj6(z4, jk4Var2, list, set2, set3, z5, z6, i4, i5, j39Var2, j4, j5, j6, str2, z7, hj6Var2, za4Var, linkedHashSet3);
    }

    /* JADX INFO: renamed from: b */
    public final int m10726b() {
        LinkedHashSet linkedHashSet = this.f35797r;
        if (linkedHashSet != null) {
            return linkedHashSet.size();
        }
        int i = 0;
        List list = this.f35782c;
        if (list != null && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s39 s39VarM6950j = lq4.m6950j((j39) it.next());
            if (this.f35783d.contains(s39VarM6950j) && (this.f35795p == hj6.f12914i || this.f35784e.contains(s39VarM6950j))) {
                i++;
                if (i < 0) {
                    zl5.m13017Q();
                    throw null;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj6)) {
            return false;
        }
        uj6 uj6Var = (uj6) obj;
        return this.f35780a == uj6Var.f35780a && z14.m12812k(this.f35781b, uj6Var.f35781b) && z14.m12812k(this.f35782c, uj6Var.f35782c) && z14.m12812k(this.f35783d, uj6Var.f35783d) && z14.m12812k(this.f35784e, uj6Var.f35784e) && this.f35785f == uj6Var.f35785f && this.f35786g == uj6Var.f35786g && this.f35787h == uj6Var.f35787h && this.f35788i == uj6Var.f35788i && z14.m12812k(this.f35789j, uj6Var.f35789j) && this.f35790k == uj6Var.f35790k && this.f35791l == uj6Var.f35791l && this.f35792m == uj6Var.f35792m && z14.m12812k(this.f35793n, uj6Var.f35793n) && this.f35794o == uj6Var.f35794o && this.f35795p == uj6Var.f35795p && z14.m12812k(this.f35796q, uj6Var.f35796q) && z14.m12812k(this.f35797r, uj6Var.f35797r);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f35780a) * 31;
        jk4 jk4Var = this.f35781b;
        int iM10160c = tc5.m10160c(this.f35788i, tc5.m10160c(this.f35787h, wv8.m11683b(wv8.m11683b(ov6.m8175c(this.f35784e, ov6.m8175c(this.f35783d, wv8.m11682a((iHashCode + (jk4Var == null ? 0 : jk4Var.hashCode())) * 31, 31, this.f35782c), 31), 31), 31, this.f35785f), 31, this.f35786g), 31), 31);
        j39 j39Var = this.f35789j;
        int iM10161d = tc5.m10161d(tc5.m10161d(tc5.m10161d((iM10160c + (j39Var == null ? 0 : j39Var.hashCode())) * 31, 31, this.f35790k), 31, this.f35791l), 31, this.f35792m);
        String str = this.f35793n;
        int iHashCode2 = (this.f35795p.hashCode() + wv8.m11683b((iM10161d + (str == null ? 0 : str.hashCode())) * 31, 31, this.f35794o)) * 31;
        za4 za4Var = this.f35796q;
        int iHashCode3 = (iHashCode2 + (za4Var == null ? 0 : za4Var.hashCode())) * 31;
        LinkedHashSet linkedHashSet = this.f35797r;
        return iHashCode3 + (linkedHashSet != null ? linkedHashSet.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistDownloadUiState(visible=");
        sb.append(this.f35780a);
        sb.append(", collection=");
        sb.append(this.f35781b);
        sb.append(", tracks=");
        sb.append(this.f35782c);
        sb.append(", selectedKeys=");
        sb.append(this.f35783d);
        sb.append(", downloadedKeys=");
        sb.append(this.f35784e);
        sb.append(", loading=");
        sb.append(this.f35785f);
        sb.append(", running=");
        sb.append(this.f35786g);
        sb.append(", completedCount=");
        sb.append(this.f35787h);
        sb.append(", skippedCount=");
        sb.append(this.f35788i);
        sb.append(", currentTrack=");
        sb.append(this.f35789j);
        sb.append(", downloadedBytes=");
        sb.append(this.f35790k);
        tc5.m10182y(sb, ", totalBytes=", this.f35791l, ", bytesPerSecond=");
        tc5.m10181x(sb, this.f35792m, ", error=", this.f35793n);
        sb.append(", cancelled=");
        sb.append(this.f35794o);
        sb.append(", mode=");
        sb.append(this.f35795p);
        sb.append(", album=");
        sb.append(this.f35796q);
        sb.append(", batchKeys=");
        sb.append(this.f35797r);
        sb.append(")");
        return sb.toString();
    }

    public uj6(boolean z, jk4 jk4Var, List list, Set set, Set set2, boolean z2, boolean z3, int i, int i2, j39 j39Var, long j, long j2, long j3, String str, boolean z4, hj6 hj6Var, za4 za4Var, LinkedHashSet linkedHashSet) {
        hj6Var.getClass();
        this.f35780a = z;
        this.f35781b = jk4Var;
        this.f35782c = list;
        this.f35783d = set;
        this.f35784e = set2;
        this.f35785f = z2;
        this.f35786g = z3;
        this.f35787h = i;
        this.f35788i = i2;
        this.f35789j = j39Var;
        this.f35790k = j;
        this.f35791l = j2;
        this.f35792m = j3;
        this.f35793n = str;
        this.f35794o = z4;
        this.f35795p = hj6Var;
        this.f35796q = za4Var;
        this.f35797r = linkedHashSet;
    }
}
