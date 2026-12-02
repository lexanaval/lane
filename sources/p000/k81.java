package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k81 extends m37 {

    /* JADX INFO: renamed from: a */
    public char[] f17407a;

    /* JADX INFO: renamed from: b */
    public int f17408b;

    @Override // p000.m37
    /* JADX INFO: renamed from: a */
    public final Object mo3168a() {
        return Arrays.copyOf(this.f17407a, this.f17408b);
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: b */
    public final void mo3169b(int i) {
        char[] cArr = this.f17407a;
        if (cArr.length < i) {
            int length = cArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.f17407a = Arrays.copyOf(cArr, i);
        }
    }

    @Override // p000.m37
    /* JADX INFO: renamed from: d */
    public final int mo3170d() {
        return this.f17408b;
    }
}
