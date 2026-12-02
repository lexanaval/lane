package p000;

import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cq8 {

    /* JADX INFO: renamed from: a */
    public final String f4971a;

    /* JADX INFO: renamed from: b */
    public final Map f4972b;

    /* JADX INFO: renamed from: c */
    public final AbstractSet f4973c;

    /* JADX INFO: renamed from: d */
    public final AbstractSet f4974d;

    public cq8(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.f4971a = str;
        this.f4972b = map;
        this.f4973c = abstractSet;
        this.f4974d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cq8)) {
            return false;
        }
        cq8 cq8Var = (cq8) obj;
        if (!this.f4971a.equals(cq8Var.f4971a) || !this.f4972b.equals(cq8Var.f4972b) || !this.f4973c.equals(cq8Var.f4973c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f4974d;
        if (abstractSet2 == null || (abstractSet = cq8Var.f4974d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.f4973c.hashCode() + tc5.m10162e(this.f4972b, this.f4971a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.f4971a);
        sb.append("',\n            |    columns = {");
        sb.append(cr4.m2077m(xb1.m12032L0(this.f4972b.values(), new vk4((byte) 20))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(cr4.m2077m(this.f4973c));
        sb.append("\n            |    indices = {");
        AbstractSet abstractSet = this.f4974d;
        sb.append(cr4.m2077m(abstractSet != null ? xb1.m12032L0(abstractSet, new vk4((byte) 21)) : wn2.f38991i));
        sb.append("\n            |}\n        ");
        return ol8.m8085K(sb.toString());
    }
}
