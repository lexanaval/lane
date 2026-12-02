package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xb9 {

    /* JADX INFO: renamed from: a */
    public final int f40077a;

    /* JADX INFO: renamed from: b */
    public final de8 f40078b;

    /* JADX INFO: renamed from: c */
    public final de8 f40079c;

    public xb9(int i, List list, List list2) {
        this.f40077a = i;
        if (!(i >= 0)) {
            vy3.m11157a("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i)) {
            vy3.m11157a("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        de8 de8Var = new de8();
        de8Var.addAll(list);
        this.f40078b = de8Var;
        de8 de8Var2 = new de8();
        de8Var2.addAll(list2);
        this.f40079c = de8Var2;
    }
}
