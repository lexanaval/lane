package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nn3 extends m12 {
    @Override // p000.m12
    /* JADX INFO: renamed from: f */
    public final Object mo7033f(Object obj) {
        ef3 ef3Var = (ef3) obj;
        ArrayList arrayList = ef3Var.f7603a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            pn3.f27543a.mo2439Q((int[]) obj2);
        }
        arrayList.clear();
        return ef3Var;
    }

    @Override // p000.m12
    /* JADX INFO: renamed from: g */
    public final Object mo7034g() {
        ef3 ef3Var = new ef3();
        ef3Var.f7603a = new ArrayList();
        return ef3Var;
    }
}
