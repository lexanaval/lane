package p000;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k56 extends AbstractC0374k1 {
    @Override // p000.ce7
    /* JADX INFO: renamed from: e */
    public final int mo1130e(int i) {
        return ThreadLocalRandom.current().nextInt(0, i);
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: g */
    public final long mo1132g(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: h */
    public final long mo1133h() {
        return ThreadLocalRandom.current().nextLong(1000L);
    }
}
