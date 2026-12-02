package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class m51 {
    public static final l51 Companion = new l51();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f20889d = {null, o99.m7840K(hj4.f12910j, new gp0((byte) 18)), null};

    /* JADX INFO: renamed from: a */
    public final String f20890a;

    /* JADX INFO: renamed from: b */
    public final Map f20891b;

    /* JADX INFO: renamed from: c */
    public final long f20892c;

    public /* synthetic */ m51(int i, String str, Map map, long j) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, k51.f17318a.mo24e());
            throw null;
        }
        this.f20890a = str;
        this.f20891b = map;
        this.f20892c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m51)) {
            return false;
        }
        m51 m51Var = (m51) obj;
        return z14.m12812k(this.f20890a, m51Var.f20890a) && z14.m12812k(this.f20891b, m51Var.f20891b) && this.f20892c == m51Var.f20892c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f20892c) + tc5.m10162e(this.f20891b, this.f20890a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedPlaylistStreamsResponse(playlistId=");
        sb.append(this.f20890a);
        sb.append(", streams=");
        sb.append(this.f20891b);
        sb.append(", ttlSeconds=");
        return ml1.m7223k(this.f20892c, ")", sb);
    }
}
