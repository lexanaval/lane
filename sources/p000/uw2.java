package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uw2 extends m37 {

    /* JADX INFO: renamed from: a */
    public float[] f36208a;

    /* JADX INFO: renamed from: b */
    public int f36209b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return Arrays.copyOf(this.f36208a, this.f36209b);
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        float[] fArr = this.f36208a;
        if (fArr.length < i) {
            int length = fArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f36208a = Arrays.copyOf(fArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f36209b;
    }
}
