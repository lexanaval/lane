package p000;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r22 {

    /* JADX INFO: renamed from: a */
    public static final ru6 f29798a = new ru6(30, true, false);

    /* JADX INFO: renamed from: a */
    public static final void m9139a(is8 is8Var, ur8 ur8Var, k93 k93Var, int i) {
        k93 k93Var2;
        Context context;
        k93Var.m6067d0(1904307118);
        byte b = 16;
        int i2 = (k93Var.m6070f(is8Var) ? 4 : 2) | i | (k93Var.m6074h(ur8Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                k93Var.m6065c0(-1009482584);
                context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1009433480);
                k93Var.m6090p(false);
                context = null;
            }
            boolean zM6074h = k93Var.m6074h(ur8Var) | ((i2 & 14) == 4) | k93Var.m6074h(context);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0643ra(ur8Var, context, is8Var, b);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            mn1.m7247b(null, null, (y73) objM6051Q, k93Var2, 0, 3);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(is8Var, ur8Var, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0230  */
    /* JADX WARN: Code duplicated, block: B:105:0x0249  */
    /* JADX WARN: Code duplicated, block: B:107:0x024c  */
    /* JADX WARN: Code duplicated, block: B:109:0x024f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0251  */
    /* JADX WARN: Code duplicated, block: B:112:0x0255  */
    /* JADX WARN: Code duplicated, block: B:113:0x0258  */
    /* JADX WARN: Code duplicated, block: B:114:0x025d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0260  */
    /* JADX WARN: Code duplicated, block: B:116:0x0263  */
    /* JADX WARN: Code duplicated, block: B:117:0x0266  */
    /* JADX WARN: Code duplicated, block: B:196:0x0431  */
    /* JADX WARN: Code duplicated, block: B:209:0x045f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0564  */
    /* JADX WARN: Code duplicated, block: B:99:0x0225  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:120:0x028c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: b */
    public static final void m9140b(final int r48, final long r49, p000.k93 r51, final int r52) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.r22.m9140b(int, long, k93, int):void");
    }

    /* JADX INFO: renamed from: c */
    public static final void m9141c(is8 is8Var, vr8 vr8Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-2040393164);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(is8Var) : k93Var.m6074h(is8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(vr8Var) : k93Var.m6074h(vr8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        boolean z = false;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && k93Var.m6070f(vr8Var));
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new wz4(new vk1(new ee1(vr8Var, w73Var, b)));
                k93Var.m6083l0(objM6051Q);
            }
            wz4 wz4Var = (wz4) objM6051Q;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(is8Var))) {
                z = true;
            }
            Object objM6051Q2 = k93Var.m6051Q();
            if (z || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0083c6(is8Var, (byte) 25);
                k93Var.m6083l0(objM6051Q2);
            }
            AbstractC0841wn.m11589a(wz4Var, (w73) objM6051Q2, f29798a, e72.m2831y(1315155414, new C0090cd(vr8Var, is8Var, (byte) 14), k93Var), k93Var, 3456, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) is8Var, (Object) vr8Var, w73Var, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9142d(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            mr9.m7296d(ob5Var, gs8.f11757a, bh1Var, k93Var, (i2 & 14) | 432 | ((i2 << 6) & 7168));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0215fq(ob5Var, bh1Var, i, b);
        }
    }
}
