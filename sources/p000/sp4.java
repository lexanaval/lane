package p000;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sp4 implements View.OnTouchListener {

    /* JADX INFO: renamed from: y */
    public static final int f32684y = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: i */
    public final af0 f32685i;

    /* JADX INFO: renamed from: j */
    public final AccelerateInterpolator f32686j;

    /* JADX INFO: renamed from: k */
    public final je2 f32687k;

    /* JADX INFO: renamed from: l */
    public RunnableC0318ij f32688l;

    /* JADX INFO: renamed from: m */
    public final float[] f32689m;

    /* JADX INFO: renamed from: n */
    public final float[] f32690n;

    /* JADX INFO: renamed from: o */
    public final int f32691o;

    /* JADX INFO: renamed from: p */
    public final float[] f32692p;

    /* JADX INFO: renamed from: q */
    public final float[] f32693q;

    /* JADX INFO: renamed from: r */
    public final float[] f32694r;

    /* JADX INFO: renamed from: s */
    public boolean f32695s;

    /* JADX INFO: renamed from: t */
    public boolean f32696t;

    /* JADX INFO: renamed from: u */
    public boolean f32697u;

    /* JADX INFO: renamed from: v */
    public boolean f32698v;

    /* JADX INFO: renamed from: w */
    public boolean f32699w;

    /* JADX INFO: renamed from: x */
    public final je2 f32700x;

    public sp4(je2 je2Var) {
        af0 af0Var = new af0();
        af0Var.f677d = Long.MIN_VALUE;
        af0Var.f679f = -1L;
        af0Var.f678e = 0L;
        this.f32685i = af0Var;
        this.f32686j = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f32689m = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f32690n = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f32692p = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f32693q = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f32694r = fArr5;
        this.f32687k = je2Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f32691o = f32684y;
        af0Var.f674a = (short) 500;
        af0Var.f675b = (short) 500;
        this.f32700x = je2Var;
    }

    /* JADX INFO: renamed from: b */
    public static float m9911b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m9912a(int i, float f, float f2, float f3) {
        float fM9911b;
        float interpolation;
        float fM9911b2 = m9911b(this.f32689m[i] * f2, 0.0f, this.f32690n[i]);
        float fM9913c = m9913c(f2 - f, fM9911b2) - m9913c(f, fM9911b2);
        AccelerateInterpolator accelerateInterpolator = this.f32686j;
        if (fM9913c >= 0.0f) {
            if (fM9913c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM9913c);
            } else {
                fM9911b = 0.0f;
            }
            if (fM9911b == 0.0f) {
                return 0.0f;
            }
            float f4 = this.f32692p[i];
            float f5 = this.f32693q[i];
            float f6 = this.f32694r[i];
            float f7 = f4 * f3;
            return fM9911b > 0.0f ? m9911b(fM9911b * f7, f5, f6) : -m9911b((-fM9911b) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM9913c);
        fM9911b = m9911b(interpolation, -1.0f, 1.0f);
        if (fM9911b == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f32692p[i];
        float f9 = this.f32693q[i];
        float f10 = this.f32694r[i];
        float f11 = f8 * f3;
        if (fM9911b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m9913c(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.f32698v) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m9914d() {
        int i = 0;
        if (this.f32696t) {
            this.f32698v = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        af0 af0Var = this.f32685i;
        int i2 = (int) (jCurrentAnimationTimeMillis - af0Var.f677d);
        short s = af0Var.f675b;
        if (i2 > s) {
            i = s;
        } else if (i2 >= 0) {
            i = i2;
        }
        af0Var.f681h = i;
        af0Var.f680g = af0Var.m273a(jCurrentAnimationTimeMillis);
        af0Var.f679f = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9915e() {
        je2 je2Var;
        int count;
        float f = this.f32685i.f676c;
        int iAbs = (int) (f / Math.abs(f));
        if (iAbs != 0 && (count = (je2Var = this.f32700x).getCount()) != 0) {
            int childCount = je2Var.getChildCount();
            int firstVisiblePosition = je2Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && je2Var.getChildAt(0).getTop() >= 0)) : !(i >= count && je2Var.getChildAt(childCount - 1).getBottom() <= je2Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
    
        if (r0 == 3) goto L11;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f32699w
            r1 = 0
            if (r0 == 0) goto L72
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L18
            if (r0 == r2) goto L14
            r3 = 2
            if (r0 == r3) goto L1c
            r8 = 3
            if (r0 != r8) goto L72
        L14:
            r7.m9914d()
            return r1
        L18:
            r7.f32697u = r2
            r7.f32695s = r1
        L1c:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            je2 r4 = r7.f32687k
            int r5 = r4.getWidth()
            float r5 = (float) r5
            r7.m9912a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r0 = r4.getHeight()
            float r0 = (float) r0
            float r8 = r7.m9912a(r2, r9, r8, r0)
            af0 r9 = r7.f32685i
            r9.f676c = r8
            boolean r8 = r7.f32698v
            if (r8 != 0) goto L72
            boolean r8 = r7.m9915e()
            if (r8 == 0) goto L72
            ij r8 = r7.f32688l
            if (r8 != 0) goto L5a
            ij r8 = new ij
            r8.<init>(r7, r2)
            r7.f32688l = r8
        L5a:
            r7.f32698v = r2
            r7.f32696t = r2
            boolean r9 = r7.f32695s
            if (r9 != 0) goto L6d
            int r9 = r7.f32691o
            if (r9 <= 0) goto L6d
            long r5 = (long) r9
            java.lang.reflect.Field r9 = p000.xj9.f40499a
            r4.postOnAnimationDelayed(r8, r5)
            goto L70
        L6d:
            r8.run()
        L70:
            r7.f32695s = r2
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sp4.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
