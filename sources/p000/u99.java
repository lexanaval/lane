package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class u99 extends ka5 {

    /* JADX INFO: renamed from: k */
    public static Class f35312k = null;

    /* JADX INFO: renamed from: l */
    public static Constructor f35313l = null;

    /* JADX INFO: renamed from: m */
    public static Method f35314m = null;

    /* JADX INFO: renamed from: n */
    public static Method f35315n = null;

    /* JADX INFO: renamed from: o */
    public static boolean f35316o = false;

    /* JADX INFO: renamed from: d */
    public final Class f35317d;

    /* JADX INFO: renamed from: e */
    public final Constructor f35318e;

    /* JADX INFO: renamed from: f */
    public final Method f35319f;

    /* JADX INFO: renamed from: g */
    public final Method f35320g;

    /* JADX INFO: renamed from: h */
    public final Method f35321h;

    /* JADX INFO: renamed from: i */
    public final Method f35322i;

    /* JADX INFO: renamed from: j */
    public final Method f35323j;

    public u99() throws NoSuchMethodException {
        Method methodMo10668Z;
        Constructor<?> constructor;
        Method methodM10664Y;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM10664Y = m10664Y(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo10668Z = mo10668Z(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodMo10668Z = null;
            constructor = null;
            methodM10664Y = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f35317d = cls;
        this.f35318e = constructor;
        this.f35319f = methodM10664Y;
        this.f35320g = method;
        this.f35321h = method2;
        this.f35322i = method3;
        this.f35323j = methodMo10668Z;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m10662U(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        m10663X();
        try {
            return ((Boolean) f35314m.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: X */
    public static void m10663X() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f35316o) {
            return;
        }
        f35316o = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f35313l = constructor;
        f35312k = cls;
        f35314m = method2;
        f35315n = method;
    }

    /* JADX INFO: renamed from: Y */
    public static Method m10664Y(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m10665T(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f35319f.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: V */
    public Typeface mo10666V(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f35317d, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f35323j.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m10667W(Object obj) {
        try {
            return ((Boolean) this.f35321h.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Z */
    public Method mo10668Z(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: i */
    public final Typeface mo6153i(Context context, d13 d13Var, Resources resources, int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        e13[] e13VarArr = d13Var.f5342a;
        int i2 = 0;
        if (this.f35319f == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            m10663X();
            try {
                Object objNewInstance2 = f35313l.newInstance(null);
                for (e13 e13Var : e13VarArr) {
                    File fileM12282q = xo4.m12282q(context);
                    if (fileM12282q != null) {
                        try {
                            try {
                                inputStreamOpenRawResource = resources.openRawResource(e13Var.f7014f);
                                try {
                                    boolean zM12270e = xo4.m12270e(fileM12282q, inputStreamOpenRawResource);
                                    if (inputStreamOpenRawResource != null) {
                                        try {
                                            inputStreamOpenRawResource.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    if (!zM12270e || !m10662U(objNewInstance2, fileM12282q.getPath(), e13Var.f7010b, e13Var.f7011c)) {
                                        fileM12282q.delete();
                                        return null;
                                    }
                                    fileM12282q.delete();
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (inputStreamOpenRawResource == null) {
                                        throw th2;
                                    }
                                    try {
                                        inputStreamOpenRawResource.close();
                                        throw th2;
                                    } catch (IOException unused2) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStreamOpenRawResource = null;
                            }
                        } catch (RuntimeException unused3) {
                        } catch (Throwable th4) {
                            fileM12282q.delete();
                            throw th4;
                        }
                    }
                }
                m10663X();
                try {
                    Object objNewInstance3 = Array.newInstance((Class<?>) f35312k, 1);
                    Array.set(objNewInstance3, 0, objNewInstance2);
                    return (Typeface) f35315n.invoke(null, objNewInstance3);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        }
        try {
            objNewInstance = this.f35318e.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused4) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int length = e13VarArr.length;
            while (i2 < length) {
                e13 e13Var2 = e13VarArr[i2];
                u99 u99Var = this;
                Context context2 = context;
                if (u99Var.m10665T(context2, objNewInstance, e13Var2.f7009a, e13Var2.f7013e, e13Var2.f7010b, e13Var2.f7011c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(e13Var2.f7012d))) {
                    i2++;
                    this = u99Var;
                    context = context2;
                } else {
                    try {
                        u99Var.f35322i.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused5) {
                    }
                }
            }
            u99 u99Var2 = this;
            if (u99Var2.m10667W(objNewInstance)) {
                return u99Var2.mo10666V(objNewInstance);
            }
        }
        return null;
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: j */
    public final Typeface mo6154j(Context context, r13[] r13VarArr, int i) throws IllegalAccessException, InvocationTargetException {
        Object objNewInstance;
        Typeface typefaceMo10666V;
        boolean zBooleanValue;
        if (r13VarArr.length >= 1) {
            if (this.f35319f != null) {
                HashMap map = new HashMap();
                for (r13 r13Var : r13VarArr) {
                    if (r13Var.f29728f == 0) {
                        Uri uri = r13Var.f29723a;
                        if (!map.containsKey(uri)) {
                            map.put(uri, xo4.m12289x(context, uri));
                        }
                    }
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                try {
                    objNewInstance = this.f35318e.newInstance(null);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                    objNewInstance = null;
                }
                if (objNewInstance != null) {
                    int length = r13VarArr.length;
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        Method method = this.f35322i;
                        if (i2 >= length) {
                            if (!z) {
                                method.invoke(objNewInstance, null);
                                break;
                            }
                            if (!m10667W(objNewInstance) || (typefaceMo10666V = mo10666V(objNewInstance)) == null) {
                                break;
                                break;
                            }
                            return Typeface.create(typefaceMo10666V, i);
                        }
                        r13 r13Var2 = r13VarArr[i2];
                        ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(r13Var2.f29723a);
                        if (byteBuffer != null) {
                            try {
                                zBooleanValue = ((Boolean) this.f35320g.invoke(objNewInstance, byteBuffer, Integer.valueOf(r13Var2.f29724b), null, Integer.valueOf(r13Var2.f29725c), Integer.valueOf(r13Var2.f29726d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                                zBooleanValue = false;
                            }
                            if (!zBooleanValue) {
                                method.invoke(objNewInstance, null);
                                break;
                            }
                            z = true;
                        }
                        i2++;
                        z = z;
                    }
                }
            } else {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
                int i3 = (i & 1) == 0 ? 400 : 700;
                boolean z2 = (i & 2) != 0;
                int i4 = Integer.MAX_VALUE;
                r13 r13Var3 = null;
                for (r13 r13Var4 : r13VarArr) {
                    int iAbs = (Math.abs(r13Var4.f29725c - i3) << 1) + (r13Var4.f29726d == z2 ? 0 : 1);
                    if (r13Var3 == null || i4 > iAbs) {
                        r13Var3 = r13Var4;
                        i4 = iAbs;
                    }
                }
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(r13Var3.f29723a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(r13Var3.f29725c).setItalic(r13Var3.f29726d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
                }
            }
        }
        return null;
    }

    @Override // p000.ka5
    /* JADX INFO: renamed from: l */
    public final Typeface mo6156l(Context context, Resources resources, int i, String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        if (this.f35319f == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            File fileM12282q = xo4.m12282q(context);
            try {
                if (fileM12282q != null) {
                    try {
                        inputStreamOpenRawResource = resources.openRawResource(i);
                        try {
                            boolean zM12270e = xo4.m12270e(fileM12282q, inputStreamOpenRawResource);
                            if (inputStreamOpenRawResource != null) {
                                try {
                                    inputStreamOpenRawResource.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (zM12270e) {
                                Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM12282q.getPath());
                                fileM12282q.delete();
                                return typefaceCreateFromFile;
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            if (inputStreamOpenRawResource == null) {
                                throw th2;
                            }
                            try {
                                inputStreamOpenRawResource.close();
                                throw th2;
                            } catch (IOException unused2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamOpenRawResource = null;
                    }
                }
            } catch (RuntimeException unused3) {
            } finally {
                fileM12282q.delete();
            }
        } else {
            try {
                objNewInstance = this.f35318e.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused4) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                if (!m10665T(context, objNewInstance, str, 0, -1, -1, null)) {
                    try {
                        this.f35322i.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused5) {
                    }
                } else if (m10667W(objNewInstance)) {
                    return mo10666V(objNewInstance);
                }
            }
        }
        return null;
    }
}
