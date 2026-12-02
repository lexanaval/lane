package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v56 {

    /* JADX INFO: renamed from: f */
    public static final byte f36622f;

    /* JADX INFO: renamed from: a */
    public final boolean f36623a;

    /* JADX INFO: renamed from: b */
    public final long f36624b;

    /* JADX INFO: renamed from: c */
    public final boolean f36625c;

    /* JADX INFO: renamed from: d */
    public final boolean f36626d;

    /* JADX INFO: renamed from: e */
    public final s86 f36627e;

    static {
        List list = s86.f31793b;
        f36622f = (byte) 8;
    }

    public /* synthetic */ v56(boolean z, long j, boolean z2, boolean z3, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 5000L : j, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, new s86());
    }

    /* JADX INFO: renamed from: a */
    public static v56 m10956a(v56 v56Var, boolean z, long j, boolean z2, boolean z3, s86 s86Var, int i) {
        if ((i & 1) != 0) {
            z = v56Var.f36623a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            j = v56Var.f36624b;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            z2 = v56Var.f36625c;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            z3 = v56Var.f36626d;
        }
        boolean z6 = z3;
        if ((i & 16) != 0) {
            s86Var = v56Var.f36627e;
        }
        s86 s86Var2 = s86Var;
        v56Var.getClass();
        s86Var2.getClass();
        return new v56(z4, j2, z5, z6, s86Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v56)) {
            return false;
        }
        v56 v56Var = (v56) obj;
        return this.f36623a == v56Var.f36623a && this.f36624b == v56Var.f36624b && this.f36625c == v56Var.f36625c && this.f36626d == v56Var.f36626d && z14.m12812k(this.f36627e, v56Var.f36627e);
    }

    public final int hashCode() {
        return this.f36627e.f31794a.hashCode() + wv8.m11683b(wv8.m11683b(tc5.m10161d(Boolean.hashCode(this.f36623a) * 31, 31, this.f36624b), 31, this.f36625c), 31, this.f36626d);
    }

    public final String toString() {
        return "PlaybackAudioSettings(crossfadeEnabled=" + this.f36623a + ", crossfadeDurationMs=" + this.f36624b + ", monoEnabled=" + this.f36625c + ", normalizationEnabled=" + this.f36626d + ", equalizer=" + this.f36627e + ")";
    }

    public v56(boolean z, long j, boolean z2, boolean z3, s86 s86Var) {
        this.f36623a = z;
        this.f36624b = j;
        this.f36625c = z2;
        this.f36626d = z3;
        this.f36627e = s86Var;
    }
}
