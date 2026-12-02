package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zz7 implements a08 {
    public static final yz7 Companion = new yz7();

    /* JADX INFO: renamed from: a */
    public final String f44155a;

    public /* synthetic */ zz7(int i, String str) {
        if (1 == (i & 1)) {
            this.f44155a = str;
        } else {
            s85.m9651F(i, 1, xz7.f41088a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zz7) && z14.m12812k(this.f44155a, ((zz7) obj).f44155a);
    }

    @Override // p000.a08
    public final String getKey() {
        return this.f44155a;
    }

    public final int hashCode() {
        return this.f44155a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Remove(key=", this.f44155a, ")");
    }

    public zz7(String str) {
        str.getClass();
        this.f44155a = str;
    }
}
