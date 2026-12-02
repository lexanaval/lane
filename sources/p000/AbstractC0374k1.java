package p000;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: renamed from: k1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0374k1 extends ce7 {
    @Override // p000.ce7
    /* JADX INFO: renamed from: a */
    public final int mo1686a(int i) {
        return (mo1317i().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: b */
    public final float mo1128b() {
        return mo1317i().nextFloat();
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: c */
    public final int mo1687c() {
        return mo1317i().nextInt();
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: d */
    public final int mo1129d(int i) {
        return mo1317i().nextInt(i);
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: f */
    public final long mo1131f() {
        return mo1317i().nextLong();
    }

    /* JADX INFO: renamed from: i */
    public Random mo1317i() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
