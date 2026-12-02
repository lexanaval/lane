package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p1a extends q1a implements Serializable {

    /* JADX INFO: renamed from: j */
    public static final p1a f26653j = new p1a(0);

    /* JADX INFO: renamed from: k */
    public static final p1a f26654k = new p1a(1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26655i;

    public /* synthetic */ p1a(byte b) {
        this.f26655i = b;
    }

    @Override // p000.q1a
    /* JADX INFO: renamed from: a */
    public final q1a mo8260a() {
        switch (this.f26655i) {
            case 0:
                return f26654k;
            default:
                return f26653j;
        }
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f26655i) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f26655i) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
