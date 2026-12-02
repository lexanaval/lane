package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class BundledSQLiteStatementKt {
    @FastNative
    private static final native void nativeBindBlob(long j, int i, byte[] bArr);

    @FastNative
    private static final native void nativeBindDouble(long j, int i, double d);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindLong(long j, int i, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindNull(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindText(long j, int i, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClearBindings(long j);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClose(long j);

    @FastNative
    private static final native byte[] nativeGetBlob(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native int nativeGetColumnCount(long j);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native String nativeGetColumnName(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native int nativeGetColumnType(long j, int i);

    @FastNative
    private static final native double nativeGetDouble(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native long nativeGetLong(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native String nativeGetText(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeReset(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean nativeStep(long j);
}
