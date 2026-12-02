package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class BundledSQLiteConnectionKt {
    @FastNative
    public static final native void nativeClose(long j);

    @FastNative
    public static final native boolean nativeInTransaction(long j);

    public static final native void nativeLoadExtension(long j, String str, String str2);

    public static final native long nativePrepare(long j, String str);
}
