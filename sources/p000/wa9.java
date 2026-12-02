package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wa9 extends m37 {

    /* JADX INFO: renamed from: a */
    public long[] f38455a;

    /* JADX INFO: renamed from: b */
    public int f38456b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return new va9(Arrays.copyOf(this.f38455a, this.f38456b));
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        long[] jArr = this.f38455a;
        if (jArr.length < i) {
            int length = jArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f38455a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f38456b;
    }
}
