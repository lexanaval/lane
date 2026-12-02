package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class g51 {
    public static final f51 Companion = new f51();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f10505d = {o99.m7840K(hj4.f12910j, new gp0((byte) 17)), null, null};

    /* JADX INFO: renamed from: a */
    public final List f10506a;

    /* JADX INFO: renamed from: b */
    public final b70 f10507b;

    /* JADX INFO: renamed from: c */
    public final String f10508c;

    public /* synthetic */ g51(int i, List list, b70 b70Var, String str) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, e51.f7130a.mo24e());
            throw null;
        }
        this.f10506a = list;
        this.f10507b = b70Var;
        this.f10508c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g51)) {
            return false;
        }
        g51 g51Var = (g51) obj;
        return z14.m12812k(this.f10506a, g51Var.f10506a) && z14.m12812k(this.f10507b, g51Var.f10507b) && z14.m12812k(this.f10508c, g51Var.f10508c);
    }

    public final int hashCode() {
        return this.f10508c.hashCode() + ((this.f10507b.hashCode() + (this.f10506a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedImage(slots=");
        sb.append(this.f10506a);
        sb.append(", palette=");
        sb.append(this.f10507b);
        sb.append(", sha256=");
        return ov6.m8187o(sb, this.f10508c, ")");
    }

    public g51(ArrayList arrayList, b70 b70Var, String str) {
        b70Var.getClass();
        str.getClass();
        this.f10506a = arrayList;
        this.f10507b = b70Var;
        this.f10508c = str;
    }
}
