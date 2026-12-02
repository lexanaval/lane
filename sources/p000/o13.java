package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o13 {

    /* JADX INFO: renamed from: a */
    public final List f24672a;

    public o13(l13... l13VarArr) {
        for (l13 l13Var : l13VarArr) {
            String strMo6445b = l13Var.mo6445b();
            int i = 0;
            for (l13 l13Var2 : l13VarArr) {
                if (z14.m12812k(l13Var2.mo6445b(), strMo6445b)) {
                    i++;
                }
            }
            if (i != 1) {
                ArrayList arrayList = new ArrayList();
                for (l13 l13Var3 : l13VarArr) {
                    if (z14.m12812k(l13Var3.mo6445b(), strMo6445b)) {
                        arrayList.add(l13Var3);
                    }
                }
                ty3.m10581a("'" + strMo6445b + "' must be unique. Actual [" + arrayList + "]");
            }
        }
        this.f24672a = r00.m9104o0(l13VarArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o13) {
            return this.f24672a.equals(((o13) obj).f24672a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24672a.hashCode();
    }

    public final String toString() {
        return "Settings(settings=" + this.f24672a + ")";
    }
}
