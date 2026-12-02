package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i76 {

    /* JADX INFO: renamed from: a */
    public final long f13996a;

    /* JADX INFO: renamed from: b */
    public final int f13997b;

    /* JADX INFO: renamed from: c */
    public final List f13998c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f13999d;

    /* JADX INFO: renamed from: e */
    public final cb6 f14000e;

    /* JADX INFO: renamed from: f */
    public final long f14001f;

    public i76(long j, int i, List list, ArrayList arrayList, cb6 cb6Var, long j2) {
        list.getClass();
        cb6Var.getClass();
        this.f13996a = j;
        this.f13997b = i;
        this.f13998c = list;
        this.f13999d = arrayList;
        this.f14000e = cb6Var;
        this.f14001f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i76)) {
            return false;
        }
        i76 i76Var = (i76) obj;
        return this.f13996a == i76Var.f13996a && this.f13997b == i76Var.f13997b && z14.m12812k(this.f13998c, i76Var.f13998c) && this.f13999d.equals(i76Var.f13999d) && this.f14000e == i76Var.f14000e && this.f14001f == i76Var.f14001f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14001f) + ((this.f14000e.hashCode() + ((this.f13999d.hashCode() + wv8.m11682a(tc5.m10160c(this.f13997b, Long.hashCode(this.f13996a) * 31, 31), 31, this.f13998c)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreloadRequest(generation=");
        sb.append(this.f13996a);
        sb.append(", currentIndex=");
        sb.append(this.f13997b);
        sb.append(", queue=");
        sb.append(this.f13998c);
        sb.append(", items=");
        sb.append(this.f13999d);
        sb.append(", quality=");
        sb.append(this.f14000e);
        sb.append(", deliveryRevision=");
        return ml1.m7223k(this.f14001f, ")", sb);
    }
}
