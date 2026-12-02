package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp5 {

    /* JADX INFO: renamed from: a */
    public static final Object[] f3094a = new Object[0];

    /* JADX INFO: renamed from: b */
    public static final pe5 f3095b = new pe5(0);

    /* JADX INFO: renamed from: a */
    public static final void m1241a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            fr2.m3616o(tc5.m10169l("Index ", i, " is out of bounds. The list has ", size, " elements."));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1242b(int i, int i2, List list) {
        int size = list.size();
        if (i > i2) {
            fr2.m3618q(tc5.m10169l("Indices are out of order. fromIndex (", i, ") is greater than toIndex (", i2, ")."));
            return;
        }
        if (i < 0) {
            fr2.m3616o(tc5.m10168k(i, "fromIndex (", ") is less than 0."));
            return;
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }
}
