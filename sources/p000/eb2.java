package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eb2 {

    /* JADX INFO: renamed from: f */
    public static final byte f7410f;

    /* JADX INFO: renamed from: a */
    public final jk4 f7411a;

    /* JADX INFO: renamed from: b */
    public final List f7412b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f7413c;

    /* JADX INFO: renamed from: d */
    public final za4 f7414d;

    /* JADX INFO: renamed from: e */
    public final boolean f7415e;

    static {
        ya4 ya4Var = za4.Companion;
        f7410f = jk4.f16349r;
    }

    public eb2(jk4 jk4Var, List list, ArrayList arrayList, za4 za4Var, boolean z) {
        list.getClass();
        this.f7411a = jk4Var;
        this.f7412b = list;
        this.f7413c = arrayList;
        this.f7414d = za4Var;
        this.f7415e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb2)) {
            return false;
        }
        eb2 eb2Var = (eb2) obj;
        return this.f7411a.equals(eb2Var.f7411a) && z14.m12812k(this.f7412b, eb2Var.f7412b) && this.f7413c.equals(eb2Var.f7413c) && z14.m12812k(this.f7414d, eb2Var.f7414d) && this.f7415e == eb2Var.f7415e;
    }

    public final int hashCode() {
        int iHashCode = (this.f7413c.hashCode() + wv8.m11682a(this.f7411a.hashCode() * 31, 31, this.f7412b)) * 31;
        za4 za4Var = this.f7414d;
        return Boolean.hashCode(this.f7415e) + ((iHashCode + (za4Var == null ? 0 : za4Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadedPlaylist(collection=");
        sb.append(this.f7411a);
        sb.append(", selectedTracks=");
        sb.append(this.f7412b);
        sb.append(", downloadedTracks=");
        sb.append(this.f7413c);
        sb.append(", album=");
        sb.append(this.f7414d);
        sb.append(", coversCurrentMembership=");
        return tc5.m10174q(sb, this.f7415e, ")");
    }
}
