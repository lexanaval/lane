package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qf8 {
    public static final pf8 Companion = new pf8();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f28715c = {o99.m7840K(hj4.f12910j, new ls7((byte) 21)), null};

    /* JADX INFO: renamed from: a */
    public final List f28716a;

    /* JADX INFO: renamed from: b */
    public final String f28717b;

    public /* synthetic */ qf8(int i, String str, List list) {
        this.f28716a = (i & 1) == 0 ? wn2.f38991i : list;
        if ((i & 2) == 0) {
            this.f28717b = "";
        } else {
            this.f28717b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf8)) {
            return false;
        }
        qf8 qf8Var = (qf8) obj;
        return z14.m12812k(this.f28716a, qf8Var.f28716a) && z14.m12812k(this.f28717b, qf8Var.f28717b);
    }

    public final int hashCode() {
        return this.f28717b.hashCode() + (this.f28716a.hashCode() * 31);
    }

    public final String toString() {
        return "SpotifyAdditionalData(artists=" + this.f28716a + ", album=" + this.f28717b + ")";
    }

    public qf8(int i, String str) {
        str = (i & 2) != 0 ? "" : str;
        str.getClass();
        this.f28716a = wn2.f38991i;
        this.f28717b = str;
    }
}
