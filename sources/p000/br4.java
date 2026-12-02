package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class br4 {

    /* JADX INFO: renamed from: a */
    public final List f3176a;

    public br4(List list) {
        this.f3176a = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m1311a() {
        return ((fq4) xb1.m12058i0(this.f3176a)).f9802a.f8198a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof br4) && this.f3176a.equals(((br4) obj).f3176a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f3176a.hashCode();
    }

    public final String toString() {
        return "ListeningHistoryStack(entries=" + this.f3176a + ")";
    }
}
