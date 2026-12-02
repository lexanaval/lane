package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ng2 {
    public static final mg2 Companion = new mg2();

    /* JADX INFO: renamed from: a */
    public final String f23780a;

    /* JADX INFO: renamed from: b */
    public final String f23781b;

    public /* synthetic */ ng2(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, lg2.f19713a.mo24e());
            throw null;
        }
        this.f23780a = str;
        this.f23781b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng2)) {
            return false;
        }
        ng2 ng2Var = (ng2) obj;
        return z14.m12812k(this.f23780a, ng2Var.f23780a) && z14.m12812k(this.f23781b, ng2Var.f23781b);
    }

    public final int hashCode() {
        return this.f23781b.hashCode() + (this.f23780a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("EchoImageRef(cacheKey=", this.f23780a, ", locator=", this.f23781b, ")");
    }

    public ng2(String str) {
        str.getClass();
        this.f23780a = str;
        this.f23781b = "";
    }
}
