package p000;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.Surface;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hf3 implements ja1, lz0, f42, n11, qg1, mz3, vd4, po1, vo5, fz0, qw7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12701i;

    /* JADX INFO: renamed from: j */
    public static final hf3 f12684j = new hf3((byte) 1);

    /* JADX INFO: renamed from: k */
    public static final hf3 f12685k = new hf3((byte) 2);

    /* JADX INFO: renamed from: l */
    public static final hf3 f12686l = new hf3((byte) 3);

    /* JADX INFO: renamed from: m */
    public static final fr2 f12687m = new fr2((byte) 10);

    /* JADX INFO: renamed from: n */
    public static final hf3 f12688n = new hf3((byte) 5);

    /* JADX INFO: renamed from: o */
    public static final hf3 f12689o = new hf3((byte) 6);

    /* JADX INFO: renamed from: p */
    public static final hf3 f12690p = new hf3((byte) 7);

    /* JADX INFO: renamed from: q */
    public static final hf3 f12691q = new hf3((byte) 8);

    /* JADX INFO: renamed from: r */
    public static final ce4 f12692r = ce4.f4130i;

    /* JADX INFO: renamed from: s */
    public static final h42 f12693s = new h42(1.0f, 1.0f);

    /* JADX INFO: renamed from: t */
    public static final hf3 f12694t = new hf3((byte) 9);

    /* JADX INFO: renamed from: u */
    public static final hf3 f12695u = new hf3((byte) 10);

    /* JADX INFO: renamed from: v */
    public static final uj7 f12696v = new uj7(Float.NaN, Float.NaN, Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ hf3 f12697w = new hf3((byte) 12);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ hf3 f12698x = new hf3((byte) 13);

    /* JADX INFO: renamed from: y */
    public static final hf3 f12699y = new hf3((byte) 14);

    /* JADX INFO: renamed from: z */
    public static final hf3 f12700z = new hf3((byte) 15);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ hf3 f12670A = new hf3((byte) 16);

    /* JADX INFO: renamed from: B */
    public static final hf3 f12671B = new hf3((byte) 17);

    /* JADX INFO: renamed from: C */
    public static final hf3 f12672C = new hf3((byte) 18);

    /* JADX INFO: renamed from: D */
    public static final hf3 f12673D = new hf3((byte) 19);

    /* JADX INFO: renamed from: E */
    public static final hf3 f12674E = new hf3((byte) 20);

    /* JADX INFO: renamed from: F */
    public static final hf3 f12675F = new hf3((byte) 21);

    /* JADX INFO: renamed from: G */
    public static final hf3 f12676G = new hf3((byte) 22);

    /* JADX INFO: renamed from: H */
    public static final hf3 f12677H = new hf3((byte) 23);

    /* JADX INFO: renamed from: I */
    public static final hf3 f12678I = new hf3((byte) 24);

    /* JADX INFO: renamed from: J */
    public static final hf3 f12679J = new hf3((byte) 25);

    /* JADX INFO: renamed from: K */
    public static final hf3 f12680K = new hf3((byte) 26);

    /* JADX INFO: renamed from: L */
    public static final hf3 f12681L = new hf3((byte) 27);

    /* JADX INFO: renamed from: M */
    public static final hf3 f12682M = new hf3((byte) 28);

    /* JADX INFO: renamed from: N */
    public static final xn9 f12683N = new xn9();

    public /* synthetic */ hf3(byte b) {
        this.f12701i = b;
    }

    @Override // p000.lz0
    /* JADX INFO: renamed from: a */
    public final Rect mo3689a(Activity activity) throws Exception {
        kz0 kz0Var = lz0.f20588b;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutoutM8272h = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            kz0Var.getClass();
            Log.w(kz0.f18857b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (AbstractC0560p2.m8287w(obj2)) {
                    displayCutoutM8272h = AbstractC0560p2.m8272h(obj2);
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                kz0Var.getClass();
                Log.w(kz0.f18857b, e2);
            }
            if (displayCutoutM8272h != null) {
                if (rect.left == displayCutoutM8272h.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutoutM8272h.getSafeInsetRight()) {
                    rect.right = displayCutoutM8272h.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutoutM8272h.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutoutM8272h.getSafeInsetBottom()) {
                    rect.bottom = displayCutoutM8272h.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: b */
    public final e42 mo4497b() {
        return f12693s;
    }

    @Override // p000.vo5
    /* JADX INFO: renamed from: d */
    public final String mo798d() {
        return "expected an Int value";
    }

    @Override // p000.f42
    /* JADX INFO: renamed from: e */
    public final float mo3302e(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        Object objMo2309f = dc1Var.mo2309f(new qd7(cy0.class, Executor.class));
        objMo2309f.getClass();
        return kg3.m6300w((Executor) objMo2309f);
    }

    @Override // p000.fz0
    /* JADX INFO: renamed from: g */
    public final long mo3859g(ob1 ob1Var, int i) {
        String str = ((sw8) ob1Var.f25134e).f32982a.f31251a.f32825j;
        return qr4.m8900c(sd5.m9718D(str, i), sd5.m9717C(str, i));
    }

    @Override // p000.n11
    public final ce4 getLayoutDirection() {
        return f12692r;
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: h */
    public final long mo4499h() {
        return 9205357640488583168L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.vd4
    /* JADX INFO: renamed from: j */
    public final Object mo3693j(dd3 dd3Var, nn1 nn1Var) {
        wd4 wd4Var;
        ImageReader imageReader;
        if (nn1Var instanceof wd4) {
            wd4Var = (wd4) nn1Var;
            int i = wd4Var.f38591o;
            if ((i & Integer.MIN_VALUE) != 0) {
                wd4Var.f38591o = i - Integer.MIN_VALUE;
            } else {
                wd4Var = new wd4(this, (pn1) nn1Var);
            }
        } else {
            wd4Var = new wd4(this, (pn1) nn1Var);
        }
        Object objM10086t = wd4Var.f38589m;
        int i2 = wd4Var.f38591o;
        if (i2 == 0) {
            yy4.m12769w(objM10086t);
            long j = dd3Var.f5909u;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance((int) (j >> 32), (int) (j & 4294967295L), 1, 1);
            try {
                wd4Var.f38588l = imageReaderNewInstance;
                wd4Var.f38591o = 1;
                t61 t61Var = new t61(1, iz1.m5335C(wd4Var));
                t61Var.m10088v();
                imageReaderNewInstance.setOnImageAvailableListener(new xd4(t61Var), a25.m56j(looperMyLooper));
                Surface surface = imageReaderNewInstance.getSurface();
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(jo7.m5793P(bc1.f2448b), PorterDuff.Mode.CLEAR);
                    Canvas canvas = AbstractC0762ui.f35681a;
                    C0725ti c0725ti = new C0725ti();
                    c0725ti.f33971a = canvasLockHardwareCanvas;
                    dd3Var.m2336c(c0725ti, null);
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    objM10086t = t61Var.m10086t();
                    ap1 ap1Var = ap1.f1423i;
                    if (objM10086t == ap1Var) {
                        return ap1Var;
                    }
                    imageReader = imageReaderNewInstance;
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                imageReader = imageReaderNewInstance;
                throw th;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            imageReader = wd4Var.f38588l;
            try {
                yy4.m12769w(objM10086t);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kf2.m6232l(imageReader, th);
                    throw th4;
                }
            }
        }
        Bitmap bitmapM9094j0 = r00.m9094j0((Image) objM10086t);
        kf2.m6232l(imageReader, null);
        return bitmapM9094j0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ja1
    /* JADX INFO: renamed from: n */
    public final void mo3697n(km3 km3Var, zo8 zo8Var) {
        switch (this.f12701i) {
            case 1:
                km3Var.f18270o.m99g(bo3.f3007h, new C0383ka((m83) zo8Var, null, (byte) 0));
                break;
            case 21:
                km3Var.f18267l.m99g(bo3.f3011l, new C0420la((n83) zo8Var, null, (byte) 1));
                break;
            case 23:
                C0958zt c0958zt = zo3.f43680b;
                zo3 zo3Var = (zo3) an3.m423a(km3Var);
                zo3Var.f43682a.add(new C0961zw((n83) zo8Var, km3Var, (nn1) null, (byte) 7));
                break;
            default:
                km3Var.f18268m.m99g(bo3.f3015p, new C0383ka((p83) zo8Var, null, (byte) 5));
                break;
        }
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: o */
    public final Object mo2259o(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = list.get(1);
        Object obj4 = list.get(2);
        Object obj5 = list.get(3);
        obj2.getClass();
        obj3.getClass();
        int iIntValue = ((Integer) obj3).intValue();
        obj4.getClass();
        long jM8900c = qr4.m8900c(iIntValue, ((Integer) obj4).intValue());
        obj5.getClass();
        return new vv8((String) obj2, jM8900c, hz0.m4790x0(obj5));
    }

    public final String toString() {
        switch (this.f12701i) {
            case 24:
                return "SingleLineCodepointTransformation";
            default:
                return super.toString();
        }
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: v */
    public final Object mo2266v(gv7 gv7Var, Object obj) {
        vv8 vv8Var = (vv8) obj;
        String string = vv8Var.m11142b().f37527k.toString();
        long j = vv8Var.m11142b().f37528l;
        int i = dx8.f6869c;
        return zl5.m13005E(string, Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) (vv8Var.m11142b().f37528l & 4294967295L)), hz0.m4740A0(gv7Var, vv8Var.f37685a));
    }

    @Override // p000.mz3
    /* JADX INFO: renamed from: c */
    public final void mo4498c(us8 us8Var) {
    }
}
