package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class y56 {
    public static final x56 Companion = new x56();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f41347e = {null, o99.m7840K(hj4.f12910j, new ci5((byte) 22)), null, null};

    /* JADX INFO: renamed from: a */
    public final int f41348a;

    /* JADX INFO: renamed from: b */
    public final a66 f41349b;

    /* JADX INFO: renamed from: c */
    public final long f41350c;

    /* JADX INFO: renamed from: d */
    public final String f41351d;

    public /* synthetic */ y56(int i, int i2, a66 a66Var, long j, String str) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, w56.f38248a.mo24e());
            throw null;
        }
        this.f41348a = i2;
        this.f41349b = a66Var;
        this.f41350c = j;
        if ((i & 8) == 0) {
            this.f41351d = null;
        } else {
            this.f41351d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y56)) {
            return false;
        }
        y56 y56Var = (y56) obj;
        return this.f41348a == y56Var.f41348a && this.f41349b == y56Var.f41349b && this.f41350c == y56Var.f41350c && z14.m12812k(this.f41351d, y56Var.f41351d);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d((this.f41349b.hashCode() + (Integer.hashCode(this.f41348a) * 31)) * 31, 31, this.f41350c);
        String str = this.f41351d;
        return iM10161d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackCheckpoint(sequence=");
        sb.append(this.f41348a);
        sb.append(", action=");
        sb.append(this.f41349b);
        sb.append(", positionMs=");
        tc5.m10181x(sb, this.f41350c, ", challenge=", this.f41351d);
        sb.append(")");
        return sb.toString();
    }

    public y56(int i, a66 a66Var, long j, String str) {
        this.f41348a = i;
        this.f41349b = a66Var;
        this.f41350c = j;
        this.f41351d = str;
    }
}
