package com.google.android.filament.gltfio;

import com.google.android.filament.Engine;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ResourceLoader {

    /* JADX INFO: renamed from: a */
    public final long f4735a;

    /* JADX INFO: renamed from: b */
    public final long f4736b;

    /* JADX INFO: renamed from: c */
    public final long f4737c;

    public ResourceLoader(Engine engine) {
        long nativeObject = engine.getNativeObject();
        long jNCreateResourceLoader = nCreateResourceLoader(nativeObject, true);
        this.f4735a = jNCreateResourceLoader;
        long jNCreateStbProvider = nCreateStbProvider(nativeObject);
        this.f4736b = jNCreateStbProvider;
        long jNCreateKtx2Provider = nCreateKtx2Provider(nativeObject);
        this.f4737c = jNCreateKtx2Provider;
        nAddTextureProvider(jNCreateResourceLoader, "image/jpeg", jNCreateStbProvider);
        nAddTextureProvider(jNCreateResourceLoader, "image/png", jNCreateStbProvider);
        nAddTextureProvider(jNCreateResourceLoader, "image/ktx2", jNCreateKtx2Provider);
    }

    private static native void nAddTextureProvider(long j, String str, long j2);

    private static native boolean nAsyncBeginLoad(long j, long j2);

    private static native void nAsyncCancelLoad(long j);

    private static native float nAsyncGetLoadProgress(long j);

    private static native void nAsyncUpdateLoad(long j);

    private static native long nCreateKtx2Provider(long j);

    private static native long nCreateResourceLoader(long j, boolean z);

    private static native long nCreateStbProvider(long j);

    private static native void nDestroyResourceLoader(long j);

    private static native void nDestroyTextureProvider(long j);

    private static native void nEvictResourceData(long j);

    /* JADX INFO: renamed from: a */
    public final boolean m1920a(FilamentAsset filamentAsset) {
        return nAsyncBeginLoad(this.f4735a, filamentAsset.f4731a);
    }

    /* JADX INFO: renamed from: b */
    public final void m1921b() {
        nAsyncCancelLoad(this.f4735a);
    }

    /* JADX INFO: renamed from: c */
    public final float m1922c() {
        return nAsyncGetLoadProgress(this.f4735a);
    }

    /* JADX INFO: renamed from: d */
    public final void m1923d() {
        nAsyncUpdateLoad(this.f4735a);
    }

    /* JADX INFO: renamed from: e */
    public final void m1924e() {
        nDestroyResourceLoader(this.f4735a);
        nDestroyTextureProvider(this.f4736b);
        nDestroyTextureProvider(this.f4737c);
    }

    /* JADX INFO: renamed from: f */
    public final void m1925f() {
        nEvictResourceData(this.f4735a);
    }
}
