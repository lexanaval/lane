package com.google.android.filament.gltfio;

import com.google.android.filament.Engine;
import p000.ov6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class UbershaderProvider implements MaterialProvider {

    /* JADX INFO: renamed from: a */
    public long f4738a;

    static {
        ov6.m8172C(16);
    }

    public UbershaderProvider(Engine engine) {
        this.f4738a = nCreateUbershaderProvider(engine.getNativeObject());
    }

    private static native long nCreateUbershaderProvider(long j);

    private static native void nDestroyMaterials(long j);

    private static native void nDestroyUbershaderProvider(long j);

    /* JADX INFO: renamed from: a */
    public final void m1926a() {
        nDestroyUbershaderProvider(this.f4738a);
        this.f4738a = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m1927b() {
        nDestroyMaterials(this.f4738a);
    }

    public long getNativeObject() {
        return this.f4738a;
    }
}
