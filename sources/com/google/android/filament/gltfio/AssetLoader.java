package com.google.android.filament.gltfio;

import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import p000.fr2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AssetLoader {

    /* JADX INFO: renamed from: a */
    public long f4730a;

    public AssetLoader(Engine engine, UbershaderProvider ubershaderProvider, EntityManager entityManager) {
        long jNCreateAssetLoader = nCreateAssetLoader(engine.getNativeObject(), ubershaderProvider, entityManager.getNativeObject());
        this.f4730a = jNCreateAssetLoader;
        if (jNCreateAssetLoader != 0) {
            return;
        }
        fr2.m3619r("Unable to parse glTF asset.");
        throw null;
    }

    private static native long nCreateAsset(long j, Buffer buffer, int i);

    private static native long nCreateAssetLoader(long j, Object obj, long j2);

    private static native void nDestroyAsset(long j, long j2);

    private static native void nDestroyAssetLoader(long j);

    /* JADX INFO: renamed from: a */
    public final FilamentAsset m1910a(ByteBuffer byteBuffer) {
        long jNCreateAsset = nCreateAsset(this.f4730a, byteBuffer, byteBuffer.remaining());
        if (jNCreateAsset == 0) {
            return null;
        }
        FilamentAsset filamentAsset = new FilamentAsset();
        filamentAsset.f4731a = jNCreateAsset;
        return filamentAsset;
    }

    /* JADX INFO: renamed from: b */
    public final void m1911b() {
        nDestroyAssetLoader(this.f4730a);
        this.f4730a = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final void m1912c(FilamentAsset filamentAsset) {
        nDestroyAsset(this.f4730a, filamentAsset.f4731a);
        filamentAsset.f4732b = null;
        filamentAsset.f4731a = 0L;
    }
}
