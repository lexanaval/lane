package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di1 extends RuntimeException {

    /* JADX INFO: renamed from: i */
    public final pe5 f6180i;

    /* JADX INFO: renamed from: j */
    public final pe5 f6181j;

    /* JADX INFO: renamed from: k */
    public final be5 f6182k;

    /* JADX INFO: renamed from: l */
    public final int f6183l;

    public di1(pe5 pe5Var, pe5 pe5Var2, be5 be5Var, int i, Exception exc) {
        super(exc);
        this.f6180i = pe5Var;
        this.f6181j = pe5Var2;
        this.f6182k = be5Var;
        this.f6183l = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listM13004D;
        b48 b48VarM3764m0 = fy4.m3764m0(new ci1(this, null));
        if (b48VarM3764m0.hasNext()) {
            Object next = b48VarM3764m0.next();
            if (b48VarM3764m0.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (b48VarM3764m0.hasNext()) {
                    arrayList.add(b48VarM3764m0.next());
                }
                listM13004D = arrayList;
            } else {
                listM13004D = zl5.m13004D(next);
            }
        } else {
            listM13004D = wn2.f38991i;
        }
        return ol8.m8085K("\n            |Failed to execute op number " + this.f6183l + ":\n            |" + xb1.m12066q0(xb1.m12034N0(50, listM13004D), "\n", null, null, null, 62) + "\n            ");
    }
}
