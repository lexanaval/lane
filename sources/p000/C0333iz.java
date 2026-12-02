package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: iz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0333iz {

    /* JADX INFO: renamed from: a */
    public final ArrayList f15387a;

    public C0333iz(byte b) {
        switch (b) {
            case 1:
                this.f15387a = new ArrayList(20);
                break;
            default:
                this.f15387a = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5331a(a23 a23Var) {
        boolean z = a23Var instanceof pm5;
        ArrayList arrayList = this.f15387a;
        if (z) {
            arrayList.add(a23Var);
            return;
        }
        if (!(a23Var instanceof rj1)) {
            fr2.m3615n();
            return;
        }
        ArrayList arrayList2 = ((rj1) a23Var).f30629a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add((pm5) obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5332b(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f15387a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }
}
