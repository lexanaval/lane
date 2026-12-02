package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u74 {

    /* JADX INFO: renamed from: e */
    public static final u74 f35241e = new u74(0, 0, 0, 127);

    /* JADX INFO: renamed from: a */
    public final int f35242a;

    /* JADX INFO: renamed from: b */
    public final Boolean f35243b;

    /* JADX INFO: renamed from: c */
    public final int f35244c;

    /* JADX INFO: renamed from: d */
    public final int f35245d;

    public u74(int i, int i2, int i3, int i4) {
        Boolean bool = Boolean.FALSE;
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.f35242a = i;
        this.f35243b = bool;
        this.f35244c = i2;
        this.f35245d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m10648a() {
        int i = this.f35245d;
        tr3 tr3Var = new tr3(i);
        if (i == -1) {
            tr3Var = null;
        }
        if (tr3Var != null) {
            return tr3Var.f34570a;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public final zr3 m10649b(boolean z) {
        int i = this.f35242a;
        t74 t74Var = new t74(i);
        if (i == -1) {
            t74Var = null;
        }
        int i2 = t74Var != null ? t74Var.f33475a : 0;
        Boolean bool = this.f35243b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.f35244c;
        v74 v74Var = i3 != 0 ? new v74(i3) : null;
        return new zr3(z, i2, zBooleanValue, v74Var != null ? v74Var.f36701a : 1, m10648a(), bt4.f3227k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u74)) {
            return false;
        }
        u74 u74Var = (u74) obj;
        return this.f35242a == u74Var.f35242a && z14.m12812k(this.f35243b, u74Var.f35243b) && this.f35244c == u74Var.f35244c && this.f35245d == u74Var.f35245d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f35242a) * 31;
        Boolean bool = this.f35243b;
        return tc5.m10160c(this.f35245d, tc5.m10160c(this.f35244c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        String strM10096a = t74.m10096a(this.f35242a);
        String strM10967a = v74.m10967a(this.f35244c);
        String strM10360a = tr3.m10360a(this.f35245d);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(strM10096a);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.f35243b);
        sb.append(", keyboardType=");
        return ml1.m7225m(sb, strM10967a, ", imeAction=", strM10360a, ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }
}
