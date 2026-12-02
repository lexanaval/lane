package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class no9 {
    public static final mo9 Companion = new mo9();

    /* JADX INFO: renamed from: a */
    public final long f24169a;

    /* JADX INFO: renamed from: b */
    public final boolean f24170b;

    public /* synthetic */ no9(int i, long j, boolean z) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, lo9.f20155a.mo24e());
            throw null;
        }
        this.f24169a = j;
        this.f24170b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no9)) {
            return false;
        }
        no9 no9Var = (no9) obj;
        return this.f24169a == no9Var.f24169a && this.f24170b == no9Var.f24170b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24170b) + (Long.hashCode(this.f24169a) * 31);
    }

    public final String toString() {
        return "WinterGreetingState(totalGreetings=" + this.f24169a + ", hasGreeted=" + this.f24170b + ")";
    }
}
