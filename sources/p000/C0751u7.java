package p000;

/* JADX INFO: renamed from: u7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0751u7 implements InterfaceC0825w7 {

    /* JADX INFO: renamed from: a */
    public final String f35221a;

    /* JADX INFO: renamed from: b */
    public final String f35222b;

    /* JADX INFO: renamed from: c */
    public final int f35223c;

    public C0751u7(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f35221a = str;
        this.f35222b = str2;
        this.f35223c = ul8.m10753Q(str).length + ul8.m10753Q(str2).length;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: a */
    public final String mo10093a() {
        return this.f35221a;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: b */
    public final int mo10094b() {
        return this.f35223c;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: c */
    public final String mo10095c() {
        return this.f35222b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0751u7)) {
            return false;
        }
        C0751u7 c0751u7 = (C0751u7) obj;
        return z14.m12812k(this.f35221a, c0751u7.f35221a) && z14.m12812k(this.f35222b, c0751u7.f35222b);
    }

    public final int hashCode() {
        return this.f35222b.hashCode() + (this.f35221a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("Discard(owner=", this.f35221a, ", playbackId=", this.f35222b, ")");
    }
}
