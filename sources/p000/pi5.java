package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pi5 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final qi5 f27343i;

    /* JADX INFO: renamed from: j */
    public final Bundle f27344j;

    /* JADX INFO: renamed from: k */
    public final boolean f27345k;

    /* JADX INFO: renamed from: l */
    public final int f27346l;

    /* JADX INFO: renamed from: m */
    public final boolean f27347m;

    public pi5(qi5 qi5Var, Bundle bundle, boolean z, int i, boolean z2) {
        this.f27343i = qi5Var;
        this.f27344j = bundle;
        this.f27345k = z;
        this.f27346l = i;
        this.f27347m = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public final int compareTo(pi5 pi5Var) {
        pi5Var.getClass();
        boolean z = pi5Var.f27347m;
        boolean z2 = pi5Var.f27345k;
        Bundle bundle = pi5Var.f27344j;
        if (this.f27345k) {
            if (!z2) {
                return 1;
            }
        } else if (z2) {
            return -1;
        }
        int i = this.f27346l - pi5Var.f27346l;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle2 = this.f27344j;
        if (bundle2 != null) {
            if (bundle == null) {
                return 1;
            }
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        } else if (bundle != null) {
            return -1;
        }
        if (this.f27347m) {
            return !z ? 1 : 0;
        }
        return z ? -1 : 0;
    }
}
