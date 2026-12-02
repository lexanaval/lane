package p000;

/* JADX INFO: renamed from: ac */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0013ac {
    public static final C0940zb Companion = new C0940zb();

    /* JADX INFO: renamed from: a */
    public final String f485a;

    /* JADX INFO: renamed from: b */
    public final String f486b;

    /* JADX INFO: renamed from: c */
    public final String f487c;

    public /* synthetic */ C0013ac(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, C0903yb.f41621a.mo24e());
            throw null;
        }
        this.f485a = str;
        if ((i & 2) == 0) {
            this.f486b = null;
        } else {
            this.f486b = str2;
        }
        if ((i & 4) == 0) {
            this.f487c = null;
        } else {
            this.f487c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0013ac)) {
            return false;
        }
        C0013ac c0013ac = (C0013ac) obj;
        return z14.m12812k(this.f485a, c0013ac.f485a) && z14.m12812k(this.f486b, c0013ac.f486b) && z14.m12812k(this.f487c, c0013ac.f487c);
    }

    public final int hashCode() {
        int iHashCode = this.f485a.hashCode() * 31;
        String str = this.f486b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f487c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("AlbumRoute(albumId=", this.f485a, ", recommendationToken=", this.f486b, ", recommendationOwnerKey="), this.f487c, ")");
    }

    public C0013ac(String str, String str2, String str3) {
        str.getClass();
        this.f485a = str;
        this.f486b = str2;
        this.f487c = str3;
    }
}
