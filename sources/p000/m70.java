package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m70 {

    /* JADX INFO: renamed from: a */
    public final char f20950a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f20951b;

    /* JADX WARN: Multi-variable type inference failed */
    public m70(char c, List list, ArrayList arrayList) {
        this.f20950a = c;
        this.f20951b = arrayList;
        m70[] m70VarArr = new m70[256];
        for (int i = 0; i < 256; i++) {
            ArrayList arrayList2 = this.f20951b;
            int size = arrayList2.size();
            Object obj = null;
            boolean z = false;
            int i2 = 0;
            Object obj2 = null;
            while (true) {
                if (i2 >= size) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                } else {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    if (((m70) obj3).f20950a == i) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = obj3;
                    }
                }
            }
            m70VarArr[i] = obj;
        }
    }
}
