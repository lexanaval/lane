package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.InputStream;
import org.jetbrains.compose.resources.AndroidContextProvider;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zz1 {

    /* JADX INFO: renamed from: a */
    public static final zz1 f44125a = new zz1();

    /* JADX WARN: Code duplicated, block: B:17:0x002f A[Catch: FileNotFoundException -> 0x003b, TryCatch #2 {FileNotFoundException -> 0x003b, blocks: (B:13:0x001c, B:17:0x002f, B:19:0x0035, B:20:0x003a, B:15:0x0025), top: B:36:0x0003, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    public static InputStream m13177a(String str) throws ri0 {
        InputStream resourceAsStream;
        AssetManager assets;
        InputStream inputStreamOpen;
        try {
            try {
                try {
                    Context context = AndroidContextProvider.f26157i;
                    AssetManager assets2 = context != null ? context.getAssets() : null;
                    if (assets2 == null || (inputStreamOpen = assets2.open(str)) == null) {
                        throw new FileNotFoundException("Current AssetManager is null.");
                    }
                    return inputStreamOpen;
                } catch (FileNotFoundException unused) {
                    assets = AbstractC0393kk.m6323b().getAssets();
                    if (assets != null) {
                    }
                    throw new FileNotFoundException("Current AssetManager is null.");
                }
            } catch (NoClassDefFoundError unused2) {
                Log.d("ResourceReader", "Android Instrumentation context is not available.");
                assets = null;
                if (assets != null) {
                }
                throw new FileNotFoundException("Current AssetManager is null.");
            }
            Log.d("ResourceReader", "Android Instrumentation context is not available.");
            assets = null;
            if (assets != null || (resourceAsStream = assets.open(str)) == null) {
                throw new FileNotFoundException("Current AssetManager is null.");
            }
        } catch (FileNotFoundException unused3) {
            ClassLoader classLoader = zz1.class.getClassLoader();
            if (classLoader == null) {
                fr2.m3619r("Cannot find class loader");
                return null;
            }
            resourceAsStream = classLoader.getResourceAsStream(str);
            if (resourceAsStream == null) {
                if (AndroidContextProvider.f26157i == null) {
                    throw new ri0("Missing resource with path: ".concat(str.concat(". Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.")));
                }
                throw new ri0("Missing resource with path: ".concat(str));
            }
        }
        return resourceAsStream;
    }
}
