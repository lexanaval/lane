package p000;

/* JADX INFO: renamed from: m5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0452m5 {

    /* JADX INFO: renamed from: a */
    public final String f20863a;

    /* JADX INFO: renamed from: b */
    public final String f20864b;

    public C0452m5(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f20863a = str;
        this.f20864b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0452m5)) {
            return false;
        }
        C0452m5 c0452m5 = (C0452m5) obj;
        return z14.m12812k(this.f20863a, c0452m5.f20863a) && z14.m12812k(this.f20864b, c0452m5.f20864b);
    }

    public final int hashCode() {
        return this.f20864b.hashCode() + (this.f20863a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("ActivityCheckpointEntity(ownerKey=", this.f20863a, ", payload=", this.f20864b, ")");
    }
}
