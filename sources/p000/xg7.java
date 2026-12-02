package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xg7 {

    /* JADX INFO: renamed from: a */
    public final EnumC0527o6 f40284a;

    /* JADX INFO: renamed from: b */
    public final String f40285b;

    public xg7(EnumC0527o6 enumC0527o6, String str) {
        enumC0527o6.getClass();
        str.getClass();
        this.f40284a = enumC0527o6;
        this.f40285b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg7)) {
            return false;
        }
        xg7 xg7Var = (xg7) obj;
        return this.f40284a == xg7Var.f40284a && z14.m12812k(this.f40285b, xg7Var.f40285b);
    }

    public final int hashCode() {
        return this.f40285b.hashCode() + (this.f40284a.hashCode() * 31);
    }

    public final String toString() {
        return "Entity(kind=" + this.f40284a + ", id=" + this.f40285b + ")";
    }
}
