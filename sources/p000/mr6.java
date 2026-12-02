package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mr6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final int f22668i;

    /* JADX INFO: renamed from: j */
    public final String f22669j;

    /* JADX INFO: renamed from: k */
    public final String f22670k;

    /* JADX INFO: renamed from: l */
    public final Integer f22671l;

    /* JADX INFO: renamed from: m */
    public final ul6 f22672m;

    /* JADX INFO: renamed from: n */
    public final List f22673n;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public mr6(int i, String str, String str2, Integer num, ul6 ul6Var, List list) {
        str2.getClass();
        list.getClass();
        this.f22668i = i;
        this.f22669j = str;
        this.f22670k = str2;
        this.f22671l = num;
        this.f22672m = ul6Var;
        this.f22673n = list;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f22673n;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f22672m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr6)) {
            return false;
        }
        mr6 mr6Var = (mr6) obj;
        return this.f22668i == mr6Var.f22668i && z14.m12812k(this.f22669j, mr6Var.f22669j) && z14.m12812k(this.f22670k, mr6Var.f22670k) && z14.m12812k(this.f22671l, mr6Var.f22671l) && z14.m12812k(this.f22672m, mr6Var.f22672m) && z14.m12812k(this.f22673n, mr6Var.f22673n);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f22668i) * 31;
        String str = this.f22669j;
        int iM11684c = wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f22670k, 31);
        Integer num = this.f22671l;
        int iHashCode2 = (iM11684c + (num == null ? 0 : num.hashCode())) * 31;
        ul6 ul6Var = this.f22672m;
        return this.f22673n.hashCode() + ((iHashCode2 + (ul6Var != null ? ul6Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f22668i, "RequestRejected(status=", ", code=", this.f22669j, ", message=");
        sbM7226n.append(this.f22670k);
        sbM7226n.append(", operationIndex=");
        sbM7226n.append(this.f22671l);
        sbM7226n.append(", confirmedOrder=");
        sbM7226n.append(this.f22672m);
        sbM7226n.append(", remainingOperations=");
        sbM7226n.append(this.f22673n);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }
}
