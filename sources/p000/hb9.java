package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hb9 extends m37 {

    /* JADX INFO: renamed from: a */
    public short[] f12504a;

    /* JADX INFO: renamed from: b */
    public int f12505b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return new gb9(Arrays.copyOf(this.f12504a, this.f12505b));
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        short[] sArr = this.f12504a;
        if (sArr.length < i) {
            int length = sArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f12504a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f12505b;
    }
}
