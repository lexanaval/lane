package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class em1 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f7973l = 0;

    static {
        wn2 wn2Var = wn2.f38991i;
        new em1("file", wn2Var);
        new em1("mixed", wn2Var);
        new em1("attachment", wn2Var);
        new em1("inline", wn2Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em1(String str, List list) {
        super(str, list);
        str.getClass();
        list.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof em1)) {
            return false;
        }
        em1 em1Var = (em1) obj;
        return z14.m12812k((String) this.f17149j, (String) em1Var.f17149j) && z14.m12812k((List) this.f17150k, (List) em1Var.f17150k);
    }

    public final int hashCode() {
        return ((List) this.f17150k).hashCode() + (((String) this.f17149j).hashCode() * 31);
    }
}
