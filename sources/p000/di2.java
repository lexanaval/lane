package p000;

import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di2 implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ j70 f6184i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ LinkedHashMap f6185j;

    public di2(j70 j70Var, LinkedHashMap linkedHashMap) {
        this.f6184i = j70Var;
        this.f6185j = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long l;
        Long l2;
        Long l3 = 0L;
        int iCompare = this.f6184i.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Integer numValueOf = Integer.valueOf(((ah2) obj2).f774a);
        LinkedHashMap linkedHashMap = this.f6185j;
        xg2 xg2Var = (xg2) linkedHashMap.get(numValueOf);
        if (xg2Var == null || (l = xg2Var.f40271b) == null) {
            l = l3;
        }
        xg2 xg2Var2 = (xg2) linkedHashMap.get(Integer.valueOf(((ah2) obj).f774a));
        if (xg2Var2 != null && (l2 = xg2Var2.f40271b) != null) {
            l3 = l2;
        }
        return l.compareTo(l3);
    }
}
