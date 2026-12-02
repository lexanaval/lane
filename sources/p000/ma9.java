package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ma9 extends m37 {

    /* JADX INFO: renamed from: a */
    public byte[] f21130a;

    /* JADX INFO: renamed from: b */
    public int f21131b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return new la9(Arrays.copyOf(this.f21130a, this.f21131b));
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        byte[] bArr = this.f21130a;
        if (bArr.length < i) {
            int length = bArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f21130a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f21131b;
    }
}
