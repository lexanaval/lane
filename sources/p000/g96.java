package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public interface g96 {
    public static final c96 Companion = c96.f3931a;

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    default boolean isValid() {
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        String str2;
        if (this instanceof f96) {
            f96 f96Var = (f96) this;
            return !nl8.m7654p0(f96Var.f9014a) && (i3 = f96Var.f9015b) > 0 && f96Var.f9016c >= i3 && 1 <= (i4 = f96Var.f9020g) && i4 < 101 && ((str = f96Var.f9018e) == null || !nl8.m7654p0(str)) && ((str2 = f96Var.f9019f) == null || !nl8.m7654p0(str2));
        }
        if (!(this instanceof b96)) {
            fr2.m3615n();
            return false;
        }
        b96 b96Var = (b96) this;
        List list = b96Var.f2338a;
        if (!list.isEmpty()) {
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (nl8.m7654p0((String) it.next())) {
                    }
                }
                if (xb1.m12052c0(list).size() == list.size()) {
                    int size = list.size();
                    i = b96Var.f2339b;
                    if (i < 0 && i < size && b96Var.f2340c > 0 && 1 <= (i2 = b96Var.f2341d) && i2 < 101) {
                        return true;
                    }
                }
            } else if (xb1.m12052c0(list).size() == list.size()) {
                int size2 = list.size();
                i = b96Var.f2339b;
                if (i < 0) {
                }
            }
        }
        return false;
    }
}
