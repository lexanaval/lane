package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p55 {

    /* JADX INFO: renamed from: a */
    public final ms3 f26844a;

    /* JADX INFO: renamed from: b */
    public final int f26845b;

    /* JADX INFO: renamed from: c */
    public final long f26846c;

    public p55(int i, long j, List list) {
        this.f26844a = ms3.m7321k(list);
        this.f26845b = i;
        this.f26846c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p55)) {
            return false;
        }
        p55 p55Var = (p55) obj;
        return this.f26844a.equals(p55Var.f26844a) && this.f26845b == p55Var.f26845b && this.f26846c == p55Var.f26846c;
    }

    public final int hashCode() {
        int iHashCode = ((this.f26844a.hashCode() * 31) + this.f26845b) * 31;
        long j = this.f26846c;
        return ((int) (j ^ (j >>> 32))) + iHashCode;
    }
}
