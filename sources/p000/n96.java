package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class n96 implements s96 {
    public static final m96 Companion = new m96();

    /* JADX INFO: renamed from: a */
    public final String f23454a;

    public /* synthetic */ n96(int i, String str) {
        if (1 == (i & 1)) {
            this.f23454a = str;
        } else {
            s85.m9651F(i, 1, l96.f19419a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n96) && z14.m12812k(this.f23454a, ((n96) obj).f23454a);
    }

    public final int hashCode() {
        return this.f23454a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Artist(id=", this.f23454a, ")");
    }

    public n96(String str) {
        str.getClass();
        this.f23454a = str;
    }
}
