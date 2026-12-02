package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g04 extends m37 {

    /* JADX INFO: renamed from: a */
    public int[] f10301a;

    /* JADX INFO: renamed from: b */
    public int f10302b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return Arrays.copyOf(this.f10301a, this.f10302b);
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        int[] iArr = this.f10301a;
        if (iArr.length < i) {
            int length = iArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f10301a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f10302b;
    }
}
