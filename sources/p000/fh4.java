package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fh4 implements Comparator {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9444i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0950zl f9445j;

    public /* synthetic */ fh4(C0950zl c0950zl, byte b) {
        this.f9444i = b;
        this.f9445j = c0950zl;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.f9444i;
        C0950zl c0950zl = this.f9445j;
        switch (b) {
            case 0:
                return Integer.valueOf(c0950zl.m12995f(((oh4) obj).getKey())).compareTo(Integer.valueOf(c0950zl.m12995f(((oh4) obj2).getKey())));
            case 1:
                return Integer.valueOf(c0950zl.m12995f(((oh4) obj).getKey())).compareTo(Integer.valueOf(c0950zl.m12995f(((oh4) obj2).getKey())));
            case 2:
                return Integer.valueOf(c0950zl.m12995f(((oh4) obj2).getKey())).compareTo(Integer.valueOf(c0950zl.m12995f(((oh4) obj).getKey())));
            default:
                return Integer.valueOf(c0950zl.m12995f(((oh4) obj2).getKey())).compareTo(Integer.valueOf(c0950zl.m12995f(((oh4) obj).getKey())));
        }
    }
}
