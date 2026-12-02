package p000;

import android.opengl.Matrix;
import com.google.android.filament.Camera;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.LightManager;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.TransformManager;
import com.google.android.filament.View;
import com.google.android.filament.gltfio.Animator;
import com.google.android.filament.gltfio.AssetLoader;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.ResourceLoader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: mo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0471mo {

    /* JADX INFO: renamed from: a */
    public final s58 f22520a;

    /* JADX INFO: renamed from: b */
    public final ls0 f22521b;

    /* JADX INFO: renamed from: c */
    public final C0170ei f22522c;

    /* JADX INFO: renamed from: d */
    public final C0083c6 f22523d;

    /* JADX INFO: renamed from: e */
    public Renderer f22524e;

    /* JADX INFO: renamed from: f */
    public Scene f22525f;

    /* JADX INFO: renamed from: g */
    public View f22526g;

    /* JADX INFO: renamed from: h */
    public Camera f22527h;

    /* JADX INFO: renamed from: i */
    public FilamentAsset f22528i;

    /* JADX INFO: renamed from: j */
    public final float[] f22529j;

    /* JADX INFO: renamed from: k */
    public final float[] f22530k;

    /* JADX INFO: renamed from: l */
    public double f22531l;

    /* JADX INFO: renamed from: m */
    public int f22532m;

    /* JADX INFO: renamed from: n */
    public Animator f22533n;

    /* JADX INFO: renamed from: o */
    public List f22534o;

    /* JADX INFO: renamed from: p */
    public yi0 f22535p;

    /* JADX INFO: renamed from: q */
    public ResourceLoader f22536q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f22537r;

    /* JADX INFO: renamed from: s */
    public final int[] f22538s;

    /* JADX INFO: renamed from: t */
    public boolean f22539t;

    public C0471mo(s58 s58Var, ls0 ls0Var, C0170ei c0170ei, C0083c6 c0083c6) {
        s58Var.getClass();
        ls0Var.getClass();
        c0170ei.getClass();
        this.f22520a = s58Var;
        this.f22521b = ls0Var;
        this.f22522c = c0170ei;
        this.f22523d = c0083c6;
        this.f22529j = new float[16];
        this.f22530k = new float[4];
        this.f22534o = wn2.f38991i;
        this.f22537r = new ArrayList();
        this.f22538s = new int[128];
    }

    /* JADX INFO: renamed from: a */
    public final void m7256a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        ls0 ls0Var = this.f22521b;
        float f8 = (float) ls0Var.f20307d;
        List list = ls0Var.f20310g.f38858d;
        int iM1858a = up2.f35975a.m1858a();
        this.f22537r.add(Integer.valueOf(iM1858a));
        long jNCreateBuilder = LightManager.nCreateBuilder(ov6.m8171B(4));
        new no2((byte) 2, jNCreateBuilder);
        LightManager.nBuilderColor(jNCreateBuilder, f5, f6, f7);
        LightManager.nBuilderIntensity(jNCreateBuilder, f4 * f8 * f8);
        LightManager.nBuilderPosition(jNCreateBuilder, (f * f8) + ((float) ((Number) list.get(0)).doubleValue()), (f2 * f8) + ((float) ((Number) list.get(1)).doubleValue()), (f3 * f8) + ((float) ((Number) list.get(2)).doubleValue()));
        LightManager.nBuilderDirection(jNCreateBuilder, -f, -f2, -f3);
        LightManager.nBuilderSpotLightCone(jNCreateBuilder, 0.35f, 0.7f);
        LightManager.nBuilderFalloff(jNCreateBuilder, f8 * 7.0f);
        LightManager.nBuilderCastShadows(jNCreateBuilder, false);
        if (!LightManager.nBuilderBuild(jNCreateBuilder, ((Engine) this.f22520a.f31635j).getNativeObject(), iM1858a)) {
            fr2.m3619r(tc5.m10168k(iM1858a, "Couldn't create Light component for entity ", ", see log."));
            return;
        }
        Scene scene = this.f22525f;
        if (scene != null) {
            scene.m1884b(iM1858a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0030, B:36:0x00b2, B:24:0x006d, B:27:0x0081, B:32:0x009c, B:37:0x00b7, B:38:0x00bc, B:39:0x00bd, B:40:0x00c0, B:41:0x00c3), top: B:47:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0030, B:36:0x00b2, B:24:0x006d, B:27:0x0081, B:32:0x009c, B:37:0x00b7, B:38:0x00bc, B:39:0x00bd, B:40:0x00c0, B:41:0x00c3), top: B:47:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0030, B:36:0x00b2, B:24:0x006d, B:27:0x0081, B:32:0x009c, B:37:0x00b7, B:38:0x00bc, B:39:0x00bd, B:40:0x00c0, B:41:0x00c3), top: B:47:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0030, B:36:0x00b2, B:24:0x006d, B:27:0x0081, B:32:0x009c, B:37:0x00b7, B:38:0x00bc, B:39:0x00bd, B:40:0x00c0, B:41:0x00c3), top: B:47:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0030, B:36:0x00b2, B:24:0x006d, B:27:0x0081, B:32:0x009c, B:37:0x00b7, B:38:0x00bc, B:39:0x00bd, B:40:0x00c0, B:41:0x00c3), top: B:47:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b1 -> B:36:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m7257b(p000.y73 r12, p000.pn1 r13) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0471mo.m7257b(y73, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m7258c() {
        C0083c6 c0083c6 = this.f22523d;
        ArrayList arrayList = this.f22537r;
        this.f22522c.m2904a();
        if (this.f22539t) {
            return;
        }
        this.f22539t = true;
        try {
            ResourceLoader resourceLoader = this.f22536q;
            if (resourceLoader != null) {
                resourceLoader.m1921b();
            }
            ResourceLoader resourceLoader2 = this.f22536q;
            if (resourceLoader2 != null) {
                resourceLoader2.m1925f();
            }
            FilamentAsset filamentAsset = this.f22528i;
            s58 s58Var = this.f22520a;
            if (filamentAsset != null) {
                Scene scene = this.f22525f;
                if (scene != null) {
                    scene.m1886d(filamentAsset.m1914b());
                }
                AssetLoader assetLoader = (AssetLoader) s58Var.f31637l;
                if (assetLoader == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                assetLoader.m1912c(filamentAsset);
            }
            this.f22528i = null;
            this.f22533n = null;
            this.f22534o = wn2.f38991i;
            this.f22535p = null;
            ResourceLoader resourceLoader3 = this.f22536q;
            if (resourceLoader3 != null) {
                resourceLoader3.m1924e();
            }
            Scene scene2 = this.f22525f;
            if (scene2 != null) {
                scene2.m1888f(null);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int iIntValue = ((Number) obj).intValue();
                Scene scene3 = this.f22525f;
                if (scene3 != null) {
                    scene3.m1887e(iIntValue);
                }
                ((Engine) s58Var.f31635j).m1848n(iIntValue);
                up2.f35975a.m1859b(iIntValue);
            }
            arrayList.clear();
            Renderer renderer = this.f22524e;
            if (renderer != null) {
                ((Engine) s58Var.f31635j).m1851q(renderer);
            }
            View view = this.f22526g;
            if (view != null) {
                ((Engine) s58Var.f31635j).m1855u(view);
            }
            Scene scene4 = this.f22525f;
            if (scene4 != null) {
                ((Engine) s58Var.f31635j).m1852r(scene4);
            }
            int i2 = this.f22532m;
            if (i2 != 0) {
                ((Engine) s58Var.f31635j).m1847m(i2);
                up2.f35975a.m1859b(this.f22532m);
            }
            c0083c6.mo240b();
        } catch (Throwable th) {
            c0083c6.mo240b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[LOOP:0: B:30:0x0086->B:33:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX WARN: Code duplicated, block: B:69:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bb, code lost:
    
        if (p000.C0860x5.m11865s(16, r2) == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0112, code lost:
    
        if (r1 == r9) goto L54;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00bb -> B:19:0x0044). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7259d(p000.C0557p r18, p000.pn1 r19) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0471mo.m7259d(p, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public final void m7260e(byte[] bArr) {
        float f;
        float f2;
        float f3;
        C0471mo c0471mo;
        Float fValueOf;
        float f4;
        bArr.getClass();
        this.f22522c.m2904a();
        s58 s58Var = this.f22520a;
        Renderer rendererM1841g = ((Engine) s58Var.f31635j).m1841g();
        xa1 xa1Var = new xa1((byte) 5);
        xa1Var.f40003j = true;
        xa1Var.f40004k = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        rendererM1841g.m1881e(xa1Var);
        this.f22524e = rendererM1841g;
        Engine engine = (Engine) s58Var.f31635j;
        Scene sceneM1842h = engine.m1842h();
        ls0 ls0Var = this.f22521b;
        boolean z = ls0Var.f20317n;
        List list = ls0Var.f20308e;
        sceneM1842h.m1888f(s58Var.m9607P(z));
        this.f22525f = sceneM1842h;
        EntityManager entityManager = up2.f35975a;
        int iM1858a = entityManager.m1858a();
        this.f22532m = iM1858a;
        Camera cameraM1839e = engine.m1839e(iM1858a);
        cameraM1839e.m1833c((float) (ls0Var.f20312i * 100.0d));
        wk0 wk0Var = ls0Var.f20310g;
        List list2 = wk0Var.f38858d;
        int i = 0;
        cameraM1839e.m1832b(((Number) list2.get(0)).doubleValue(), ((Number) list2.get(1)).doubleValue(), ((Number) list2.get(2)).doubleValue() + wk0Var.f38857c, ((Number) list2.get(0)).doubleValue(), ((Number) list2.get(1)).doubleValue(), ((Number) list2.get(2)).doubleValue());
        cameraM1839e.m1834d(wk0Var.f38856b, 1.0d, 0.01d, 2000.0d);
        this.f22527h = cameraM1839e;
        View viewM1845k = engine.m1845k();
        viewM1845k.m1903d(this.f22525f);
        viewM1845k.m1902c(this.f22527h);
        viewM1845k.m1901b();
        this.f22526g = viewM1845k;
        boolean z2 = ls0Var.f20317n;
        int iM1858a2 = entityManager.m1858a();
        this.f22537r.add(Integer.valueOf(iM1858a2));
        long jNCreateBuilder = LightManager.nCreateBuilder(1);
        new no2((byte) 2, jNCreateBuilder);
        if (z2) {
            f3 = 0.953f;
            f = 0.953f;
            f2 = 0.953f;
        } else {
            f = 0.95f;
            f2 = 0.98f;
            f3 = 0.9f;
        }
        LightManager.nBuilderColor(jNCreateBuilder, f2, f, f3);
        LightManager.nBuilderIntensity(jNCreateBuilder, 25000.0f);
        LightManager.nBuilderDirection(jNCreateBuilder, 0.55f, -0.7f, -1.0f);
        LightManager.nBuilderCastShadows(jNCreateBuilder, false);
        if (!LightManager.nBuilderBuild(jNCreateBuilder, engine.getNativeObject(), iM1858a2)) {
            fr2.m3619r(tc5.m10168k(iM1858a2, "Couldn't create Light component for entity ", ", see log."));
            return;
        }
        Scene scene = this.f22525f;
        if (scene != null) {
            scene.m1884b(iM1858a2);
        }
        if (z2) {
            m7256a(2.2f, 0.5f, 2.5f, 50000.0f, 0.89f, 0.89f, 0.89f);
            c0471mo = this;
            c0471mo.m7256a(1.7f, 1.5f, -2.0f, 80000.0f, 0.966f, 0.966f, 0.966f);
        } else {
            c0471mo = this;
            c0471mo.m7256a(2.2f, 0.5f, 2.5f, 50000.0f, 0.82f, 0.9f, 1.0f);
            c0471mo.m7256a(1.7f, 1.5f, -2.0f, 80000.0f, 0.94f, 0.97f, 1.0f);
        }
        c0471mo.f22536q = new ResourceLoader(engine);
        AssetLoader assetLoader = (AssetLoader) s58Var.f31637l;
        if (assetLoader == null) {
            fr2.m3619r("Required value was null.");
            return;
        }
        FilamentAsset filamentAssetM1910a = assetLoader.m1910a(ByteBuffer.wrap(bArr));
        if (filamentAssetM1910a == null) {
            fr2.m3619r("Required value was null.");
            return;
        }
        c0471mo.f22528i = filamentAssetM1910a;
        ResourceLoader resourceLoader = c0471mo.f22536q;
        if (resourceLoader == null) {
            fr2.m3619r("Required value was null.");
            return;
        }
        if (!resourceLoader.m1920a(filamentAssetM1910a)) {
            fr2.m3619r("Check failed.");
            return;
        }
        Animator animatorM1919a = filamentAssetM1910a.m1915c().m1919a();
        int iM1906b = animatorM1919a.m1906b();
        ArrayList arrayList = new ArrayList(iM1906b);
        int i2 = i;
        while (i2 < iM1906b) {
            arrayList.add(Double.valueOf(animatorM1919a.m1907c(i2)));
            i2++;
            i = i;
        }
        int i3 = i;
        c0471mo.f22534o = arrayList;
        c0471mo.f22535p = z14.m12799M(arrayList);
        c0471mo.f22533n = animatorM1919a;
        filamentAssetM1910a.m1918f();
        d65 d65VarM1913a = filamentAssetM1910a.m1913a();
        float[] fArr = (float[]) d65VarM1913a.f5580j;
        float[] fArr2 = (float[]) d65VarM1913a.f5581k;
        float f5 = (float) ls0Var.f20307d;
        if (fArr2.length == 0) {
            fValueOf = null;
        } else {
            float fMax = fArr2[i3];
            int length = fArr2.length - 1;
            if (1 <= length) {
                int i4 = 1;
                while (true) {
                    fMax = Math.max(fMax, fArr2[i4]);
                    if (i4 == length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            fValueOf = Float.valueOf(fMax);
        }
        fValueOf.getClass();
        float f6 = 2.0f;
        float fFloatValue = f5 / (fValueOf.floatValue() * 2.0f);
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            fr2.m3619r("Check failed.");
            return;
        }
        int length2 = fArr2.length;
        int i5 = i3;
        double d = 0.0d;
        while (true) {
            f4 = f6;
            if (i5 >= length2) {
                break;
            }
            double d2 = fArr2[i5];
            d = (d2 * d2) + d;
            i5++;
            f6 = f4;
        }
        c0471mo.f22531l = Math.sqrt(d) * ((double) fFloatValue);
        List list3 = ls0Var.f20309f;
        Iterator it = list3.iterator();
        double d3 = 0.0d;
        while (it.hasNext()) {
            double dDoubleValue = ((Number) it.next()).doubleValue();
            d3 += dDoubleValue * dDoubleValue;
        }
        double dSqrt = Math.sqrt(d3);
        float fDoubleValue = (float) (((Number) list3.get(i3)).doubleValue() / dSqrt);
        float fDoubleValue2 = (float) (((Number) list3.get(1)).doubleValue() / dSqrt);
        float fDoubleValue3 = (float) (((Number) list3.get(2)).doubleValue() / dSqrt);
        float fDoubleValue4 = (float) (((Number) list3.get(3)).doubleValue() / dSqrt);
        float[] fArr3 = c0471mo.f22529j;
        Matrix.setIdentityM(fArr3, 0);
        float f7 = fDoubleValue2 * fDoubleValue2;
        float f8 = fDoubleValue3 * fDoubleValue3;
        fArr3[0] = 1.0f - ((f7 + f8) * f4);
        float f9 = fDoubleValue * fDoubleValue2;
        float f10 = fDoubleValue3 * fDoubleValue4;
        fArr3[1] = (f9 + f10) * f4;
        float f11 = fDoubleValue * fDoubleValue3;
        float f12 = fDoubleValue2 * fDoubleValue4;
        fArr3[2] = (f11 - f12) * f4;
        fArr3[4] = (f9 - f10) * f4;
        float f13 = fDoubleValue * fDoubleValue;
        fArr3[5] = 1.0f - ((f13 + f8) * f4);
        float f14 = fDoubleValue2 * fDoubleValue3;
        float f15 = fDoubleValue * fDoubleValue4;
        fArr3[6] = (f14 + f15) * f4;
        fArr3[8] = (f11 + f12) * f4;
        fArr3[9] = (f14 - f15) * f4;
        fArr3[10] = 1.0f - ((f13 + f7) * f4);
        Matrix.translateM(fArr3, 0, -((float) ((Number) list.get(0)).doubleValue()), -((float) ((Number) list.get(1)).doubleValue()), -((float) ((Number) list.get(2)).doubleValue()));
        Matrix.scaleM(fArr3, 0, fFloatValue, fFloatValue, fFloatValue);
        Matrix.translateM(fArr3, 0, -fArr[0], -fArr[1], -fArr[2]);
        Matrix.multiplyMV(c0471mo.f22530k, 0, fArr3, 0, new float[]{fArr[0], fArr[1], fArr[2], 1.0f}, 0);
        TransformManager transformManager = engine.f4714b;
        transformManager.m1899b(transformManager.m1898a(filamentAssetM1910a.m1916d()), fArr3);
    }
}
