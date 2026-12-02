package p000;

/* JADX INFO: renamed from: p5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0563p5 {
    public static final C0526o5 Companion = new C0526o5();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f26818c = {o99.m7840K(hj4.f12910j, new C0450m3((byte) 8)), null};

    /* JADX INFO: renamed from: a */
    public final EnumC0309i9 f26819a;

    /* JADX INFO: renamed from: b */
    public final String f26820b;

    public /* synthetic */ C0563p5(int i, EnumC0309i9 enumC0309i9, String str) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, C0489n5.f23247a.mo24e());
            throw null;
        }
        this.f26819a = enumC0309i9;
        if ((i & 2) == 0) {
            this.f26820b = null;
        } else {
            this.f26820b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0563p5)) {
            return false;
        }
        C0563p5 c0563p5 = (C0563p5) obj;
        return this.f26819a == c0563p5.f26819a && z14.m12812k(this.f26820b, c0563p5.f26820b);
    }

    public final int hashCode() {
        int iHashCode = this.f26819a.hashCode() * 31;
        String str = this.f26820b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ActivityContext(source=" + this.f26819a + ", id=" + this.f26820b + ")";
    }

    public C0563p5(EnumC0309i9 enumC0309i9) {
        this.f26819a = enumC0309i9;
        this.f26820b = null;
    }

    public C0563p5(EnumC0309i9 enumC0309i9, String str) {
        this.f26819a = enumC0309i9;
        this.f26820b = str;
    }
}
