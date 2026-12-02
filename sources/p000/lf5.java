package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lf5 {
    /* JADX INFO: renamed from: a */
    public static final void m6802a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            m6804c(i, size);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6803b(int i, int i2, List list) {
        if (i > i2) {
            m6807f(i, i2);
        }
        if (i < 0) {
            m6805d(i);
        }
        if (i2 > list.size()) {
            m6806e(i2, list.size());
        }
    }

    /* JADX INFO: renamed from: c */
    private static final void m6804c(int i, int i2) {
        throw new IndexOutOfBoundsException(tc5.m10169l("Index ", i, " is out of bounds. The list has ", i2, " elements."));
    }

    /* JADX INFO: renamed from: d */
    private static final void m6805d(int i) {
        throw new IndexOutOfBoundsException(tc5.m10168k(i, "fromIndex (", ") is less than 0."));
    }

    /* JADX INFO: renamed from: e */
    private static final void m6806e(int i, int i2) {
        throw new IndexOutOfBoundsException(tc5.m10169l("toIndex (", i, ") is more than than the list size (", i2, ")"));
    }

    /* JADX INFO: renamed from: f */
    private static final void m6807f(int i, int i2) {
        throw new IllegalArgumentException(tc5.m10169l("Indices are out of order. fromIndex (", i, ") is greater than toIndex (", i2, ")."));
    }
}
