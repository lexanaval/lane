package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 implements oe1 {

    /* JADX INFO: renamed from: a */
    public final String f17714a;

    /* JADX INFO: renamed from: b */
    public final String f17715b;

    /* JADX INFO: renamed from: c */
    public final String f17716c;

    public ke1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f17714a = str;
        this.f17715b = str2;
        this.f17716c = "error:".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke1)) {
            return false;
        }
        ke1 ke1Var = (ke1) obj;
        return z14.m12812k(this.f17714a, ke1Var.f17714a) && z14.m12812k(this.f17715b, ke1Var.f17715b);
    }

    @Override // p000.oe1
    public final String getKey() {
        return this.f17716c;
    }

    public final int hashCode() {
        return this.f17715b.hashCode() + (this.f17714a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("Error(parentId=", this.f17714a, ", message=", this.f17715b, ")");
    }
}
