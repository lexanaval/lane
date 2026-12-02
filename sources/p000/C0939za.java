package p000;

import java.util.List;

/* JADX INFO: renamed from: za */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0939za {

    /* JADX INFO: renamed from: a */
    public final List f43059a;

    /* JADX INFO: renamed from: b */
    public final int f43060b;

    /* JADX INFO: renamed from: c */
    public final String f43061c;

    public C0939za(int i, String str, List list) {
        list.getClass();
        this.f43059a = list;
        this.f43060b = i;
        this.f43061c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0939za)) {
            return false;
        }
        C0939za c0939za = (C0939za) obj;
        return z14.m12812k(this.f43059a, c0939za.f43059a) && this.f43060b == c0939za.f43060b && z14.m12812k(this.f43061c, c0939za.f43061c);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f43060b, this.f43059a.hashCode() * 31, 31);
        String str = this.f43061c;
        return iM10160c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayQueue(tracks=");
        sb.append(this.f43059a);
        sb.append(", startIndex=");
        sb.append(this.f43060b);
        sb.append(", refId=");
        return ov6.m8187o(sb, this.f43061c, ")");
    }
}
