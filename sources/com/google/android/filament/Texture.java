package com.google.android.filament;

import java.nio.Buffer;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import p000.fr2;
import p000.ov6;
import p000.ux8;
import p000.vx8;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Texture {

    /* JADX INFO: renamed from: a */
    public long f4725a;

    static {
        ov6.m8172C(5);
        ov6.m8172C(109);
    }

    public static native long nBuilderBuild(long j, long j2);

    public static native void nBuilderFormat(long j, int i);

    public static native void nBuilderHeight(long j, int i);

    public static native void nBuilderLevels(long j, int i);

    public static native void nBuilderSampler(long j, int i);

    public static native void nBuilderWidth(long j, int i);

    public static native long nCreateBuilder();

    public static native void nDestroyBuilder(long j);

    private static native int nGeneratePrefilterMipmap(long j, long j2, int i, int i2, Buffer buffer, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int[] iArr, Object obj, Runnable runnable, int i10, boolean z);

    private static native int nGetHeight(long j, int i);

    private static native int nGetWidth(long j, int i);

    public long getNativeObject() {
        long j = this.f4725a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed Texture");
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    public final void m1897i(Engine engine, ux8 ux8Var, int[] iArr, vx8 vx8Var) {
        int iNGetWidth = nGetWidth(getNativeObject(), 0);
        int iNGetHeight = nGetHeight(getNativeObject(), 0);
        byte b = vx8Var.f37802i;
        long nativeObject = getNativeObject();
        long nativeObject2 = engine.getNativeObject();
        ByteBuffer byteBuffer = ux8Var.f36263a;
        int iRemaining = byteBuffer.remaining();
        int iM8171B = ov6.m8171B(ux8Var.f36264b);
        boolean z = ux8Var.f36265c;
        if (nGeneratePrefilterMipmap(nativeObject, nativeObject2, iNGetWidth, iNGetHeight, byteBuffer, iRemaining, 0, 0, iM8171B, z ? 1 : 0, 0, ov6.m8171B(ux8Var.f36266d), iArr, null, null, b, true) < 0) {
            throw new BufferOverflowException();
        }
    }
}
