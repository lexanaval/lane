package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gp5 {

    /* JADX INFO: renamed from: b */
    public final long[] f11599b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f11600c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f11601d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f11598a = new ReentrantLock();

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f11602e = new ReentrantLock();

    public gp5(int i) {
        this.f11599b = new long[i];
        this.f11600c = new boolean[i];
    }
}
