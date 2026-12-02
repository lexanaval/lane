package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final String f15059i;

    /* JADX INFO: renamed from: j */
    public final String f15060j;

    /* JADX INFO: renamed from: k */
    public final ul6 f15061k;

    /* JADX INFO: renamed from: l */
    public final List f15062l;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public ir6(String str, String str2, ul6 ul6Var, List list) {
        str.getClass();
        str2.getClass();
        ul6Var.getClass();
        this.f15059i = str;
        this.f15060j = str2;
        this.f15061k = ul6Var;
        this.f15062l = list;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f15062l;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f15061k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir6)) {
            return false;
        }
        ir6 ir6Var = (ir6) obj;
        return z14.m12812k(this.f15059i, ir6Var.f15059i) && z14.m12812k(this.f15060j, ir6Var.f15060j) && z14.m12812k(this.f15061k, ir6Var.f15061k) && this.f15062l.equals(ir6Var.f15062l);
    }

    public final int hashCode() {
        return this.f15062l.hashCode() + ((this.f15061k.hashCode() + wv8.m11684c(this.f15059i.hashCode() * 31, this.f15060j, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("MissingAnchor(trackId=", this.f15059i, ", beforeTrackId=", this.f15060j, ", confirmedOrder=");
        sbM7228p.append(this.f15061k);
        sbM7228p.append(", remainingOperations=");
        sbM7228p.append(this.f15062l);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
