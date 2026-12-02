package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class q90 {
    public static final p90 Companion = new p90();

    /* JADX INFO: renamed from: a */
    public final int f28529a;

    /* JADX INFO: renamed from: b */
    public final String f28530b;

    public /* synthetic */ q90(int i, String str, int i2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, o90.f25013a.mo24e());
            throw null;
        }
        this.f28529a = i2;
        this.f28530b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q90)) {
            return false;
        }
        q90 q90Var = (q90) obj;
        return this.f28529a == q90Var.f28529a && z14.m12812k(this.f28530b, q90Var.f28530b);
    }

    public final int hashCode() {
        return this.f28530b.hashCode() + (Integer.hashCode(this.f28529a) * 31);
    }

    public final String toString() {
        return "AudioDelivery(v=" + this.f28529a + ", data=" + this.f28530b + ")";
    }
}
