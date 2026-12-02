package p000;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface fb8 extends Closeable, Flushable {
    /* JADX INFO: renamed from: R */
    void mo2418R(long j, s01 s01Var);

    /* JADX INFO: renamed from: c */
    mz8 mo2419c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
