package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface lo8 extends Closeable {
    /* JADX INFO: renamed from: E */
    m33 mo6924E();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
