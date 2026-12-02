package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yh5 implements Comparator {

    /* JADX INFO: renamed from: j */
    public static final yh5 f41882j = new yh5(0);

    /* JADX INFO: renamed from: k */
    public static final yh5 f41883k = new yh5(1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41884i;

    public /* synthetic */ yh5(byte b) {
        this.f41884i = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f41884i) {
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
                comparable4.getClass();
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f41884i) {
            case 0:
                return f41883k;
            default:
                return f41882j;
        }
    }
}
