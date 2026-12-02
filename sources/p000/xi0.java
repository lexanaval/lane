package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xi0 {
    public static final wi0 Companion = new wi0();

    /* JADX INFO: renamed from: a */
    public final String f40341a;

    public /* synthetic */ xi0(int i, String str) {
        if (1 == (i & 1)) {
            this.f40341a = str;
        } else {
            s85.m9651F(i, 1, vi0.f37112a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xi0) && z14.m12812k(this.f40341a, ((xi0) obj).f40341a);
    }

    public final int hashCode() {
        return this.f40341a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("BadgeAnimation(kind=", this.f40341a, ")");
    }
}
