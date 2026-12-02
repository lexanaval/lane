package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ef1 implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ j70 f7601i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Comparator f7602j;

    public /* synthetic */ ef1(j70 j70Var, Comparator comparator) {
        this.f7601i = j70Var;
        this.f7602j = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f7601i.compare(obj, obj2);
        return iCompare != 0 ? iCompare : this.f7602j.compare(obj, obj2);
    }
}
