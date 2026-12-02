package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tl0 {
    public static final sl0 Companion = new sl0();

    /* JADX INFO: renamed from: a */
    public final String f34337a;

    public /* synthetic */ tl0(int i, String str) {
        if (1 == (i & 1)) {
            this.f34337a = str;
        } else {
            s85.m9651F(i, 1, rl0.f30690a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tl0) && z14.m12812k(this.f34337a, ((tl0) obj).f34337a);
    }

    public final int hashCode() {
        return this.f34337a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("BadgeCatalogCollectionRoute(collectionId=", this.f34337a, ")");
    }

    public tl0(String str) {
        this.f34337a = str;
    }
}
