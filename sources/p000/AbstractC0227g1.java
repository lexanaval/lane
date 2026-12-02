package p000;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: g1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0227g1 extends AbstractList implements List, u64 {
    /* JADX INFO: renamed from: a */
    public abstract int mo526a();

    /* JADX INFO: renamed from: c */
    public abstract Object mo527c(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return mo527c(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo526a();
    }
}
