package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vz7 implements a08 {
    public static final uz7 Companion = new uz7();

    /* JADX INFO: renamed from: a */
    public final String f37857a;

    public /* synthetic */ vz7(int i, String str) {
        if (1 == (i & 1)) {
            this.f37857a = str;
        } else {
            s85.m9651F(i, 1, tz7.f34907a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vz7) && z14.m12812k(this.f37857a, ((vz7) obj).f37857a);
    }

    @Override // p000.a08
    public final String getKey() {
        return this.f37857a;
    }

    public final int hashCode() {
        return this.f37857a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Add(key=", this.f37857a, ")");
    }

    public vz7(String str) {
        str.getClass();
        this.f37857a = str;
    }
}
